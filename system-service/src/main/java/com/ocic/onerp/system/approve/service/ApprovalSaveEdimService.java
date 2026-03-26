/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SaveEdimService.java (system-service)
 * 설명        : 전자결재(EDIM) 문서 저장 - appr-service ERP import 연동
 * 변경이력    :
 * - 2025.02.03 : saveEdim API용 추가
 */
package com.ocic.onerp.system.approve.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.ocic.onerp.common.dto.integration.AppErpLinkDto;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.service.integration.ApprIntegrationService;
import com.ocic.onerp.system.approve.dto.ApprovalSaveEdimRequest;
import com.ocic.onerp.system.approve.dto.ApprovalSaveEdimResponse;

@Service
public class ApprovalSaveEdimService {

  private final ApprIntegrationService apprIntegrationService;
  private final SecurityContextUtils securityContextUtils;
  private final ApprovalUpdateService approvalUpdateService;

  public ApprovalSaveEdimService(
      ApprIntegrationService apprIntegrationService,
      SecurityContextUtils securityContextUtils,
      ApprovalUpdateService approvalUpdateService) {
    this.apprIntegrationService = apprIntegrationService;
    this.securityContextUtils = securityContextUtils;
    this.approvalUpdateService = approvalUpdateService;
  }

  /**
   * 전자결재 문서 저장 - appr-service ERP import 호출 후 NO_IDX 반환
   */
  public ApprovalSaveEdimResponse saveEdim(ApprovalSaveEdimRequest request) {
    if (request == null || !StringUtils.hasText(request.getAsHtml())) {
      throw new OnerpBizException("AS_HTML은 필수입니다.");
    }

    String writerName = securityContextUtils.getCurrentUserName().orElse(request.getAsUserId());
    String officeId = StringUtils.hasText(request.getAsOfficeId()) ? request.getAsOfficeId() : "OSE";

    AppErpLinkDto linkDto = AppErpLinkDto.builder()
        .formId(Long.valueOf(request.getAsNoForm()))
        .eatKey(request.getAsTableKeyValue())
        .erpTitle(StringUtils.hasText(request.getAsDocTitle()) ? request.getAsDocTitle() : "결재문서")
        .erpHtml(request.getAsHtml())
        .erpHtmlM(request.getAsMHtml())
        .fileKey(request.getAsEatKey())
        .isUrgent("N")
        .createdBy(request.getAsUserId())
        .writerName(writerName)
        .officeId(officeId)
        .docId(request.getAsOldDocId())
        .build();

    String docId = apprIntegrationService.requestApproval(linkDto);

    // saveEdim 완료 후 업무 테이블(AS_TABLE)에 DOC_ID 반영 (공통 처리). 실패 시 FCM에서 예외 전파 → 여기서 그대로 throw
    approvalUpdateService.requestUpdate(request, docId);

    return new ApprovalSaveEdimResponse(docId);
  }
}

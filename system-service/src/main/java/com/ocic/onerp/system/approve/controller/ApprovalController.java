/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApproveController.java (system-service)
 * 설명        : 전자결재(EDIM) HTML 조립 등 결재 관련 API (공통)
 * 변경이력    :
 * - 2025.02.03 : 전자결재 HTML 조립 API 추가 (auth-service에서 이전)
 * - 2025.02.03 : 결재 상신/승인 취소 API 추가 (fcm-service에서 공통으로 이전)
 */
package com.ocic.onerp.system.approve.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.approve.dto.ApprovalBuildHtmlRequest;
import com.ocic.onerp.system.approve.dto.ApprovalBuildHtmlResponse;
import com.ocic.onerp.system.approve.dto.ApprovalCancelRequest;
import com.ocic.onerp.system.approve.dto.ApprovalSaveEdimRequestWrapper;
import com.ocic.onerp.system.approve.dto.ApprovalSaveEdimResponse;
import com.ocic.onerp.system.approve.service.ApprovalCancelService;
import com.ocic.onerp.system.approve.service.ApprovalEdimHtmlService;
import com.ocic.onerp.system.approve.service.ApprovalSaveEdimService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(name = "전자결재 API", description = "전자결재(EDIM) 문서 HTML 조립, 결재 상신/승인 취소 등 (공통)")
@RestController
@RequestMapping("/system/approve")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ApprovalController {

  private final ApprovalEdimHtmlService approveEdimHtmlService;
  private final ApprovalCancelService approvalProxyService;
  private final ApprovalSaveEdimService saveEdimService;

  /**
   * 전자결재 문서용 HTML을 조립하여 반환합니다.
   * 서비스에서 asMcfCode1, asMcfCode2로 레이아웃을 조회한 뒤 치환 데이터로 HTML을 조립합니다.
   *
   * @param request 레이아웃 코드(asMcfCode1, asMcfCode2) 및 치환 데이터 (jsonDetailData, jsonTitleData 등)
   * @return 조립된 HTML을 담은 BuildApprovalHtmlResponse
   */
  @Operation(summary = "전자결재 HTML 조립",
      description = "레이아웃 코드로 레이아웃을 조회한 뒤 데이터로 전자결재 문서 HTML을 조립하여 반환합니다.")
  @PostMapping("/build-html")
  public ResponseEntity<ApiResponse<ApprovalBuildHtmlResponse>> buildApprovalHtml(
      @Valid @RequestBody ApprovalBuildHtmlRequest request) {
    ApprovalBuildHtmlResponse response = approveEdimHtmlService.buildHtml(request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 전자결재 문서 저장 (EDIM) - appr-service ERP import 연동
   *
   * @param wrapper dma_param 래퍼 (AS_HTML, AS_USER_ID 등)
   * @return NO_IDX (결재 팝업 URL에 사용)
   */
  @Operation(summary = "전자결재 문서 저장",
      description = "HTML을 저장하고 NO_IDX를 반환합니다. (결재 팝업 URL에 사용)")
  @PostMapping("/saveEdim")
  public ResponseEntity<ApiResponse<ApprovalSaveEdimResponse>> saveEdim(
      @Valid @RequestBody ApprovalSaveEdimRequestWrapper wrapper) {
    ApprovalSaveEdimResponse response = saveEdimService.saveEdim(wrapper.getDmaParam());
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 승인 취소 (전표 GL) - fcm-service로 프록시
   *
   * @param request 전표 승인 취소 요청
   */
  @Operation(summary = "승인 취소",
      description = "전표(GL) 승인을 취소합니다. (공통 API)")
  @PostMapping("/cancel")
  public ResponseEntity<ApiResponse<Void>> cancelApproval(
      @Valid @RequestBody ApprovalCancelRequest request) {
    approvalProxyService.cancelSlipApproval(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistService.java (fcm-service)
 * 설명        : 전표 등록 서비스
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.dto.integration.AppErpLinkDto;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.service.integration.ApprIntegrationService;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistConfmRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistDetailRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistHderRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistManageItemNmRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistSaveRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistSrchRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistConfmResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistDetailResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistHderResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistListResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistManageItemNmResponse;
import com.ocic.onerp.fcm.gl.slip.mapper.SlipRegistMapper;
import com.ocic.onerp.fcm.gl.slip.util.SlipHtmlGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class SlipRegistService {

  private final SecurityContextUtils securityContextUtils;
  private final SlipHtmlGenerator slipHtmlGenerator;
  private final ApprIntegrationService apprIntegrationService;
  private final SlipRegistMapper slipRegistMapper;

  /**
   * 전표 등록 목록 조회
   */
  @Transactional(readOnly = true)
  public List<SlipRegistListResponse> selectSlipRegistList(SlipRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asRpsnOffice 설정
    if (request.getAsRpsnOffice() == null || request.getAsRpsnOffice().isEmpty()) {
      request.setAsRpsnOffice(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return slipRegistMapper.selectSlipRegistList(request);
  }

  /**
   * 전표 일련번호 조회
   */
  @Transactional(readOnly = true)
  public SlipRegistHderResponse selectSlipSerialNumber(SlipRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    if (request.getAsBltDate() == null || request.getAsBltDate().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return slipRegistMapper.selectSlipSerialNumber(request);
  }

  /**
   * 전표 헤더 ID 생성
   */
  public SlipRegistHderResponse createSlipHderId(SlipRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return slipRegistMapper.createSlipHderId(request);
  }

  /**
   * 전표 헤더 ID 조회
   */
  @Transactional(readOnly = true)
  public SlipRegistHderResponse selectSlipHderId(SlipRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asRpsnOffice 설정
    if (request.getAsRpsnOffice() == null || request.getAsRpsnOffice().isEmpty()) {
      request.setAsRpsnOffice(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return slipRegistMapper.selectSlipHderId(request);
  }

  /**
   * 전표 헤더 목록 조회
   */
  @Transactional(readOnly = true)
  public SlipRegistHderResponse selectSlipHderList(SlipRegistSrchRequest request) {
    if (request == null || request.getSlpHeaderId() == null || request.getSlpHeaderId().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asRpsnOffice 설정
    if (request.getAsRpsnOffice() == null || request.getAsRpsnOffice().isEmpty()) {
      request.setAsRpsnOffice(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return slipRegistMapper.selectSlipHderList(request);
  }

  /**
   * 전표 상세 목록 조회
   */
  @Transactional(readOnly = true)
  public List<SlipRegistDetailResponse> selectSlipDetailList(SlipRegistSrchRequest request) {
    if (request == null || request.getSlpHeaderId() == null || request.getSlpHeaderId().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asRpsnOffice 설정
    if (request.getAsRpsnOffice() == null || request.getAsRpsnOffice().isEmpty()) {
      request.setAsRpsnOffice(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return slipRegistMapper.selectSlipDetailList(request);
  }

  /**
   * 전표 헤더/상세 저장
   */
  @Transactional
  public void saveSlipHderDetail(SlipRegistSaveRequest request) {
    if (request == null || request.getHeader() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 유효성 검증 수행
    validateSlipData(request);

    String currentUser = getCurrentUser();
    SlipRegistHderRequest header = request.getHeader();

    // 헤더 처리
    if (header.getRowStatus() == null) {
      header.setRowStatus("U");
    }

    header.setLastUpdatedBy(currentUser);
    header.setProgramId("FCM-SERVICE");
    header.setTerminalId("LOCAL");

    if ("C".equals(header.getRowStatus())) {
      header.setCreatedBy(currentUser);
      slipRegistMapper.insertHeader(header);
    } else if ("U".equals(header.getRowStatus())) {
      slipRegistMapper.updateHeader(header);
    } else if ("D".equals(header.getRowStatus())) {
      slipRegistMapper.deleteHeader(header);
      // 헤더 삭제 시 상세도 모두 삭제
      if (request.getDetailList() != null) {
        for (SlipRegistDetailRequest detail : request.getDetailList()) {
          slipRegistMapper.deleteDetail(detail);
        }
      }
      return;
    }

    // 상세 처리
    if (request.getDetailList() != null) {
      for (SlipRegistDetailRequest detail : request.getDetailList()) {
        if (detail.getRowStatus() == null) {
          detail.setRowStatus("U");
        }

        detail.setSlpHeaderId(header.getSlpHeaderId());
        detail.setLastUpdatedBy(currentUser);
        detail.setProgramId("FCM-SERVICE");
        detail.setTerminalId("LOCAL");

        if ("C".equals(detail.getRowStatus())) {
          detail.setCreatedBy(currentUser);
          slipRegistMapper.insertDetail(detail);
        } else if ("U".equals(detail.getRowStatus())) {
          slipRegistMapper.updateDetail(detail);
        } else if ("D".equals(detail.getRowStatus())) {
          slipRegistMapper.deleteDetail(detail);
        }
      }
    }
  }

  /**
   * 전표 복사 저장
   */
  @Transactional
  public void saveSlipCopyHderDetail(SlipRegistSaveRequest request) {
    // 전표 복사는 기존 전표를 복사하여 새로운 전표를 생성
    // 기본적으로 saveHderDetail과 동일한 로직 사용
    saveSlipHderDetail(request);
  }

  /**
   * 전표 헤더/상세 삭제
   */
  @Transactional
  public void deleteSlipHderDetail(SlipRegistSaveRequest request) {
    if (request == null || request.getHeader() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    SlipRegistHderRequest header = request.getHeader();

    // 상세 먼저 삭제
    if (request.getDetailList() != null) {
      for (SlipRegistDetailRequest detail : request.getDetailList()) {
        slipRegistMapper.deleteDetail(detail);
      }
    }

    // 헤더 삭제
    slipRegistMapper.deleteHeader(header);
  }

  /**
   * 승인 목록 조회
   */
  @Transactional(readOnly = true)
  public List<SlipRegistConfmResponse> selectConfmList(SlipRegistConfmRequest request) {
    if (request == null || request.getSlpHeaderId() == null || request.getSlpHeaderId().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asRpsnOffice 설정
    if (request.getAsRpsnOffice() == null || request.getAsRpsnOffice().isEmpty()) {
      request.setAsRpsnOffice(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return slipRegistMapper.selectConfmList(request);
  }

  /**
   * 승인 취소
   */
  @Transactional
  public void cancelConfm(SlipRegistConfmRequest request) {
    if (request == null || request.getSlpHeaderId() == null || request.getSlpHeaderId().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 1. 헤더 정보 조회하여 DOC_ID 확인
    SlipRegistSrchRequest srchRequest = new SlipRegistSrchRequest();
    srchRequest.setSlpHeaderId(request.getSlpHeaderId());
    srchRequest.setAsRpsnOffice(request.getAsRpsnOffice());
    SlipRegistHderResponse hder = slipRegistMapper.selectSlipHderList(srchRequest);

    if (hder != null && StringUtils.hasText(hder.getDocId())) {
      // 2. 결재 진행 내역 확인 (승인된 건수)
      int approvedCount = slipRegistMapper.countApprovedApprovers(hder.getDocId());
      if (approvedCount > 0) {
        throw new OnerpBizException("이미 결재 승인 처리된 내역이 있어 취소할 수 없습니다.");
      }

      // 3. [TO-BE] appr-service API 호출 (문서 취소)
      apprIntegrationService.cancelApproval(hder.getDocId(), request.getAsRpsnOffice());
    }

    // 4. 로컬 전표 DOC_ID 초기화
    slipRegistMapper.resetSlipDocId(request);
  }

  /**
   * 결재 상신
   */
  // ADDED: Appr Integration
  @Transactional
  public String approveConfm(SlipRegistConfmRequest request) {
    if (request == null || request.getSlpHeaderId() == null || request.getSlpHeaderId().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 1. 전표 헤더 정보 조회 (상태 체크 용)
    SlipRegistSrchRequest srchRequest = new SlipRegistSrchRequest();
    srchRequest.setSlpHeaderId(request.getSlpHeaderId());
    SlipRegistHderResponse hder = slipRegistMapper.selectSlipHderList(srchRequest);

    if (hder == null) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }

    // 2. 결재 상태 체크 (이미 진행 중이거나 완료된 경우 예외 처리)
    // 2: 진행중, 3: 완료 (레거시 코드 기준)
    if ("2".equals(hder.getEdimStatus()) || "3".equals(hder.getEdimStatus()) || "30".equals(hder.getEdimStatus())) {
      throw new OnerpBizException("이미 결재 진행 중이거나 완료된 전표입니다.");
    }

    // --------------------------------------------------------
    // [TO-BE] 전자결재 연동 로직
    // --------------------------------------------------------

    // 3. HTML 생성
    // 상세 내역 조회 (HTML 생성용)
    SlipRegistSrchRequest detailReq = new SlipRegistSrchRequest();
    detailReq.setSlpHeaderId(hder.getSlpHeaderId());
    detailReq.setAsRpsnOffice(hder.getBltOfficeId()); // Use BLT_OFFICE_ID
    List<SlipRegistDetailResponse> details = slipRegistMapper.selectSlipDetailList(detailReq);

    String htmlContent = slipHtmlGenerator.generateSlipHtml(hder, details);

    // 4. ERP Link DTO 생성
    // FORM_ID = 1001 (전표 양식 고정)
    // Key1 = SLP_HEADER_ID
    AppErpLinkDto linkDto = AppErpLinkDto.builder()
        .formId(1001L)
        .eatKey(hder.getSlpHeaderId()) // Unique ERP Key (String to Long)
        .erpTitle(hder.getDescription())
        .erpHtml(htmlContent)
        .fileKey(hder.getEatKey()) // ACACKSLPH EAT_KEY -> FILE_KEY
        .isUrgent("N")
        .createdBy(getCurrentUser())
        .writerName(securityContextUtils.getCurrentUserName().orElse(""))
        .officeId(hder.getBltOfficeId()) // Set OfficeId
        .build();

    // 5. Appr Service 호출 (REST)
    String docId = apprIntegrationService.requestApproval(linkDto);

    // 6. 상태 업데이트 (DOC_ID 저장)
    if (StringUtils.hasText(docId)) {
      request.setDocId(docId);
      slipRegistMapper.approveConfm(request);
    }

    return docId;
  }

  /**
   * 결재 상태 업데이트 (Callback)
   */
  @Transactional
  public void updateApprovalStatus(String slpHeaderId, String status) {
    if (!StringUtils.hasText(slpHeaderId) || !StringUtils.hasText(status)) {
      return;
    }

    SlipRegistConfmRequest req = new SlipRegistConfmRequest();
    req.setSlpHeaderId(slpHeaderId);

    // Appr status '3'(Done) maps to ERP status '3'
    // Appr status '4'(Reject) maps to ERP status '4' (or '1' Draft??)
    // Appr status '3'(Done) -> EXPTN_TGT = 'Y'
    if ("3".equals(status)) {
      req.setEdimStatus("3");
      slipRegistMapper.updateSlipStatus(req);
    } else if ("4".equals(status)) {
      // 반려 시 로직 (필요시)
      req.setEdimStatus("4");
      slipRegistMapper.updateSlipStatus(req);
    }
    // else: Do nothing for now (e.g. '2' Pending is handled by viewing
    // ONERP_APP_DOCUMENT)

    // slipRegistMapper.updateEdimStatus(req); // Removed
  }

  /* REMOVED LEGACY LOGIC PARTIALLY */

  /**
   * 전표 데이터 유효성 검증
   */
  private void validateSlipData(SlipRegistSaveRequest request) {
    validateHeader(request.getHeader());
    validateDetailList(request.getDetailList());
    validateAmountTotal(request.getDetailList());
  }

  /**
   * 헤더 유효성 검증
   */
  private void validateHeader(SlipRegistHderRequest header) {
    if (header == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 대표적요 필수 입력 체크
    if (!StringUtils.hasText(header.getDescription())) {
      throw OnerpBizException.withCombinedMessages("MSG_CM_0862");

    }
  }

  /**
   * 상세 목록 유효성 검증
   */
  private void validateDetailList(List<SlipRegistDetailRequest> detailList) {
    if (detailList == null || detailList.isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    for (int i = 0; i < detailList.size(); i++) {
      SlipRegistDetailRequest detail = detailList.get(i);

      // 삭제된 행은 유효성 체크 제외
      if ("D".equals(detail.getRowStatus())) {
        continue;
      }

      int rowNum = i + 1; // 행번호는 1부터 시작

      // 계정코드 필수 입력 체크
      if (!StringUtils.hasText(detail.getAccCode())) {
        throw OnerpBizException.withCombinedMessages("MSG_CM_PFX_0001", "MSG_CM_0088", new Object[] { rowNum }, null);
      }

      // 관리항목1 체크
      if ("1".equals(detail.getAccMgmtNbr1Opt())
          && detail.getAccMgmtNbr1Type() != null
          && !"00".equals(detail.getAccMgmtNbr1Type())
          && !StringUtils.hasText(detail.getAccMgmtNbr1())) {
        throw OnerpBizException.withCombinedMessages("MSG_CM_PFX_0002", "MSG_CM_0126", new Object[] { rowNum }, null);
      }

      // 관리항목2 체크
      if ("1".equals(detail.getAccMgmtNbr2Opt())
          && detail.getAccMgmtNbr2Type() != null
          && !"00".equals(detail.getAccMgmtNbr2Type())
          && !StringUtils.hasText(detail.getAccMgmtNbr2())) {
        throw OnerpBizException.withCombinedMessages("MSG_CM_PFX_0002", "MSG_CM_0129", new Object[] { rowNum }, null);
      }

      // 차변/대변 금액 체크 (drCrType과 occurAmt로 계산)
      BigDecimal occurAmt = parseBigDecimal(detail.getOccurAmt());
      if (occurAmt == null || occurAmt.compareTo(BigDecimal.ZERO) == 0) {
        throw OnerpBizException.withCombinedMessages("MSG_CM_PFX_0001", "MSG_CM_0091", new Object[] { rowNum }, null);
      }

      // 화폐단위 필수 입력 체크
      if (!StringUtils.hasText(detail.getCurr())) {
        throw OnerpBizException.withCombinedMessages("MSG_CM_PFX_0001", "MSG_CM_1173", new Object[] { rowNum }, null);
      }

      // 환율 검증
      String curr = detail.getCurr();
      BigDecimal exchgRate = parseBigDecimal(detail.getExchgRate());
      if (exchgRate == null) {
        exchgRate = BigDecimal.ONE;
      }

      if ("KRW".equals(curr)) {
        // 원화인 경우 환율은 반드시 1
        if (exchgRate.compareTo(BigDecimal.ONE) != 0) {
          throw OnerpBizException.withCombinedMessages("MSG_CM_1578");
        }

        // 원화인 경우 입력금액과 환산금액이 동일해야 함
        BigDecimal occurAmtKr = parseBigDecimal(detail.getOccurAmt());
        BigDecimal occurAmtFr = parseBigDecimal(detail.getOccurAmtFr());
        if (occurAmtKr != null && occurAmtFr != null
            && occurAmtKr.compareTo(occurAmtFr) != 0) {
          throw OnerpBizException.withCombinedMessages("MSG_CM_1579");
        }
      }

      // 부서 필수 입력 체크
      if (!StringUtils.hasText(detail.getPssnDept())) {
        throw OnerpBizException.withCombinedMessages("MSG_CM_PFX_0001", "MSG_AC_0006", new Object[] { rowNum }, null);
      }

      // 거래처 체크 (거래처코드 필수)
      if (!StringUtils.hasText(detail.getAccMgmtNbr3())) {
        throw OnerpBizException.withCombinedMessages("MSG_CM_PFX_0001", "MSG_CM_0033", new Object[] { rowNum }, null);
      }

      // 공정코드 체크 (옵션이 있는 경우에만 검증 - 현재 Request에는 옵션 필드 없음)
      // 실제로는 계정 정보 조회 시 옵션을 확인해야 함

      // 발생일자/만기일자 체크 (옵션이 있는 경우에만 검증 - 현재 Request에는 옵션 필드 없음)
      // 실제로는 계정 정보 조회 시 옵션을 확인해야 함

      // 품목군 코드 체크 (옵션이 있는 경우에만 검증 - 현재 Request에는 옵션 필드 없음)
      // 실제로는 계정 정보 조회 시 옵션을 확인해야 함

      // 부가세 세부내역 체크 (vatYn 필드 없음 - 현재 Request에는 없음)
      // 실제로는 계정 정보 조회 시 확인해야 함
    }
  }

  /**
   * 차변/대변 합계 검증
   */
  private void validateAmountTotal(List<SlipRegistDetailRequest> detailList) {
    if (detailList == null || detailList.isEmpty()) {
      return;
    }

    BigDecimal totalDrAmt = BigDecimal.ZERO;
    BigDecimal totalCrAmt = BigDecimal.ZERO;

    for (SlipRegistDetailRequest detail : detailList) {
      // 삭제된 행은 유효성 체크 제외
      if ("D".equals(detail.getRowStatus())) {
        continue;
      }

      BigDecimal occurAmt = parseBigDecimal(detail.getOccurAmt());
      if (occurAmt == null || occurAmt.compareTo(BigDecimal.ZERO) == 0) {
        continue; // 금액이 0인 행은 제외
      }

      String drCrType = detail.getDrCrType();
      if ("D".equals(drCrType)) {
        // 차변
        totalDrAmt = totalDrAmt.add(occurAmt);
      } else if ("C".equals(drCrType)) {
        // 대변
        totalCrAmt = totalCrAmt.add(occurAmt);
      }
    }

    if (totalDrAmt.compareTo(totalCrAmt) != 0) {
      throw OnerpBizException.withCombinedMessages("MSG_CM_1014");
    }
  }

  /**
   * String을 BigDecimal로 변환
   */
  private BigDecimal parseBigDecimal(String value) {
    if (!StringUtils.hasText(value)) {
      return null;
    }
    try {
      return new BigDecimal(value);
    } catch (NumberFormatException e) {
      return null;
    }
  }

  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }

  /**
   * 관리항목명 조회
   */
  @Transactional(readOnly = true)
  public SlipRegistManageItemNmResponse selectManageItemNm(SlipRegistManageItemNmRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asRpsnOffice 설정
    if (request.getAsRpsnOffice() == null || request.getAsRpsnOffice().isEmpty()) {
      request.setAsRpsnOffice(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return slipRegistMapper.selectManageItemNm(request);
  }
}

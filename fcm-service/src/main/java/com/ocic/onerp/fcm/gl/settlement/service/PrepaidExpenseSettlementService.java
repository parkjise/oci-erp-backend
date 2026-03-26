/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementService.java (fcm-service)
 * 설명        : 선급비용 정산 처리 서비스
 * 변경이력    :
 * - 2025.12.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.util.StringUtils;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.gl.intrfc.mapper.GlInterfaceMapper;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseSettlementDetailData;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseSettlementProcRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseSettlementSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseSettlementDetailResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseSettlementProcResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluResultResponse;
import com.ocic.onerp.fcm.gl.settlement.mapper.PrepaidExpenseSettlementMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrepaidExpenseSettlementService {

  private final PrepaidExpenseSettlementMapper PrepaidExpenseSettlementMapper;
  private final GlInterfaceMapper glInterfaceMapper;
  private final GlInterfaceService glInterfaceService;

  /**
   * 선급비용 정산 처리 상세 목록 조회
   */
  @Transactional(readOnly = true)
  public List<PrepaidExpenseSettlementDetailResponse> selectPrepaidExpenseSettlementDetailList(
      PrepaidExpenseSettlementSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return PrepaidExpenseSettlementMapper.selectPrepaidExpenseSettlementDetailList(request);
  }

  /**
   * 선급비용 정산 처리 GL 수기처리 여부 업데이트
   */
  @Transactional
  public void updatePrepaidExpenseSettlementGlgu(List<PrepaidExpenseSettlementDetailResponse> detailRows) {
    if (detailRows == null || detailRows.isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    PrepaidExpenseSettlementMapper.updatePrepaidExpenseSettlementGlgu(detailRows);
  }

  /**
   * 선급비용 정산 처리 전표 생성
   * P_PREPAID_EXPENSE_PKG.EXP_SLIP_CREATE 프로시저를 Java로 변환
   * GL_INTERFACE 임포트 방식 사용
   */
  @Transactional
  public PrepaidExpenseSettlementProcResponse createPrepaidExpenseSettlementSlip(PrepaidExpenseSettlementProcRequest request) {
    PrepaidExpenseSettlementProcResponse response = new PrepaidExpenseSettlementProcResponse();

    if (request == null) {
      response.setResult("E");
      response.setErrbuff("Request is null");
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    try {
      log.info("선급비용 정산 처리 전표 생성 시작: {}", request);

      // PREPAID_EXP_DTL 상세 데이터 조회
      List<PrepaidExpenseSettlementDetailData> advpayCtList = PrepaidExpenseSettlementMapper
          .selectPrepaidExpenseSettlementDetailData(request);
      if (advpayCtList == null || advpayCtList.isEmpty()) {
        response.setResult("E");
        response.setErrbuff("선급비용 정산 데이터가 없습니다.");
        return response;
      }

      // GL_INTERFACE JOB_ID 생성
      String jobId = glInterfaceMapper.getNextGlJobId();
      if (!StringUtils.hasText(jobId)) {
        jobId = "GL000000001";
      }

      String userId = request.getUserId();
      String keyValue = request.getOfficeId() + "," + request.getOrgId() + "," +
          request.getDept() + "," + request.getDate() + "," + request.getSerPayCertf() + "," +
          request.getSeqPayCertf() + "," + request.getApplyYm();

      // GL_INTERFACE 헤더 데이터 준비
      Map<String, Object> glIfHeader = new HashMap<>();
      glIfHeader.put("jobId", jobId);
      glIfHeader.put("hBltOfficeId", request.getOfficeId());
      glIfHeader.put("hBltDeptAckSlp", request.getDept());
      glIfHeader.put("hBltDateAckSlp", request.getGlDate());
      glIfHeader.put("hMakeDept", request.getDept());
      glIfHeader.put("hSlipType", "P"); // EXPENSE
      glIfHeader.put("hSlipSrc", "P03"); // 선급 비용
      glIfHeader.put("hOrgId", request.getOrgId());
      glIfHeader.put("hSourceTable", "ACCT.PREPAID_EXP_DTL");
      glIfHeader.put("hKeyFieldNames",
          "OFFICE_ID,ORG_ID,MK_DEPT_PAY_CERTF,MK_DATE_PAY_CERTF,SER_PAY_CERTF,SEQ_PAY_CERTF,APPLY_YM");
      glIfHeader.put("hKeyDataType", "VARCHAR,VARCHAR,VARCHAR,VARCHAR,VARCHAR,VARCHAR,VARCHAR");
      glIfHeader.put("hKeyValue", keyValue);
      glIfHeader.put("hReference1", null);
      glIfHeader.put("hReference2", null);
      glIfHeader.put("hReference3", null);
      glIfHeader.put("hReference4", null);
      glIfHeader.put("hReference5", null);
      glIfHeader.put("hReference6", null);
      glIfHeader.put("hReference7", null);
      glIfHeader.put("hReference8", null);
      glIfHeader.put("hReference9", null);
      glIfHeader.put("hReference10", null);
      glIfHeader.put("hCurrUnit", request.getCurrency());
      glIfHeader.put("hDescription", "선급비용 정산 처리");
      // STATUS 코드 설정 (GL_INTERFACE_PKG.V_STATUS_LOOKUP 변환)
      // V_STATUS_LOOKUP('N') := 'NEW';
      // V_STATUS_LOOKUP('G') := 'PROCESSING';
      // V_STATUS_LOOKUP('D') := 'PROCESSED';
      // V_STATUS_LOOKUP('E') := 'ERROR';
      // 초기 상태는 'N' (NEW)로 설정
      glIfHeader.put("status", "N");
      glIfHeader.put("userId", userId);
      glIfHeader.put("programId", "PrepaidExpenseSettlement");
      glIfHeader.put("terminalId", "SYSTEM");

      // GL_INTERFACE 상세 데이터 삽입
      int lineNumber = 0;
      for (PrepaidExpenseSettlementDetailData advpayCt : advpayCtList) {
        String fromAccount = advpayCt.getFromAccount();
        String toAccount = advpayCt.getToAccount();
        BigDecimal monthAmt = advpayCt.getMonthAmt();
        BigDecimal monthForeAmt = advpayCt.getMonthForeAmt();

        if (monthAmt == null || monthAmt.compareTo(BigDecimal.ZERO) == 0) {
          continue; // 금액이 0이면 건너뛰기
        }

        // 계정코드 정보 조회
        Map<String, Object> fromAccInfo = glInterfaceMapper.selectAccountCode(
            request.getOfficeId(), fromAccount);
        Map<String, Object> toAccInfo = glInterfaceMapper.selectAccountCode(
            request.getOfficeId(), toAccount);

        // 차변 라인 (FROM_ACCOUNT)
        lineNumber++;
        Map<String, Object> glIfDetailDr = new HashMap<>(glIfHeader);
        glIfDetailDr.put("dLineNumber", lineNumber);
        glIfDetailDr.put("dGlDate", request.getGlDate());
        glIfDetailDr.put("dDrCrType", "D");
        glIfDetailDr.put("dAccountCode", fromAccount);
        glIfDetailDr.put("dBudgetCode", null);
        glIfDetailDr.put("dAmount", monthAmt);
        glIfDetailDr.put("dDescription", advpayCt.getAttribute1());
        glIfDetailDr.put("dDvs", request.getOrgId());
        glIfDetailDr.put("dPssnDept", advpayCt.getFromDept());
        glIfDetailDr.put("dOrgId", request.getOrgId());
        glIfDetailDr.put("dOccurDate", advpayCt.getOccurDate());
        glIfDetailDr.put("dMaturDate", advpayCt.getMaturDate());
        glIfDetailDr.put("dUnit", advpayCt.getCurrency());
        glIfDetailDr.put("dExchgRate", null);
        glIfDetailDr.put("dAccRelAmt", BigDecimal.ZERO);
        glIfDetailDr.put("dVatWthTaxType", null);
        glIfDetailDr.put("dCstCde", null);
        glIfDetailDr.put("dCurr", advpayCt.getCurrency());
        glIfDetailDr.put("dAmountFr", monthForeAmt != null ? monthForeAmt : BigDecimal.ZERO);
        glIfDetailDr.put("dExRateType", null);
        glIfDetailDr.put("dFromSource", "ACCT.PREPAID_EXP_DTL");
        glIfDetailDr.put("dSourceId", null);

        if (fromAccInfo != null) {
          String accMgmtNbr1Opt = (String) fromAccInfo.get("ACC_MGMT_NBR1_OPT");
          if (accMgmtNbr1Opt != null && !"2".equals(accMgmtNbr1Opt)) {
            glIfDetailDr.put("dAccMgmtNbr1Type", fromAccInfo.get("ACC_MGMT_NBR1_TYPE"));
            glIfDetailDr.put("dAccMgmtNbr1", null);
          }

          String accMgmtNbr2Opt = (String) fromAccInfo.get("ACC_MGMT_NBR2_OPT");
          if (accMgmtNbr2Opt != null && !"2".equals(accMgmtNbr2Opt)) {
            glIfDetailDr.put("dAccMgmtNbr2Type", fromAccInfo.get("ACC_MGMT_NBR2_TYPE"));
            glIfDetailDr.put("dAccMgmtNbr2", null);
          }
        }

        glIfDetailDr.put("dAccMgmtNbr3", advpayCt.getSupplier());

        glInterfaceMapper.insertGlInterface(glIfDetailDr);

        // 대변 라인 (TO_ACCOUNT)
        lineNumber++;
        Map<String, Object> glIfDetailCr = new HashMap<>(glIfHeader);
        glIfDetailCr.put("dLineNumber", lineNumber);
        glIfDetailCr.put("dGlDate", request.getGlDate());
        glIfDetailCr.put("dDrCrType", "C");
        glIfDetailCr.put("dAccountCode", toAccount);
        glIfDetailCr.put("dBudgetCode", null);
        glIfDetailCr.put("dAmount", monthAmt);
        glIfDetailCr.put("dDescription", advpayCt.getAttribute1());
        glIfDetailCr.put("dDvs", request.getOrgId());
        glIfDetailCr.put("dPssnDept", advpayCt.getToDept());
        glIfDetailCr.put("dOrgId", request.getOrgId());
        glIfDetailCr.put("dOccurDate", advpayCt.getOccurDate());
        glIfDetailCr.put("dMaturDate", advpayCt.getMaturDate());
        glIfDetailCr.put("dUnit", advpayCt.getCurrency());
        glIfDetailCr.put("dExchgRate", null);
        glIfDetailCr.put("dAccRelAmt", BigDecimal.ZERO);
        glIfDetailCr.put("dVatWthTaxType", null);
        glIfDetailCr.put("dCstCde", advpayCt.getCostCenter());
        glIfDetailCr.put("dCurr", advpayCt.getCurrency());
        glIfDetailCr.put("dAmountFr", monthForeAmt != null ? monthForeAmt : BigDecimal.ZERO);
        glIfDetailCr.put("dExRateType", null);
        glIfDetailCr.put("dFromSource", "ACCT.PREPAID_EXP_DTL");
        glIfDetailCr.put("dSourceId", null);

        if (toAccInfo != null) {
          String accMgmtNbr1Opt = (String) toAccInfo.get("ACC_MGMT_NBR1_OPT");
          if (accMgmtNbr1Opt != null && !"2".equals(accMgmtNbr1Opt)) {
            glIfDetailCr.put("dAccMgmtNbr1Type", toAccInfo.get("ACC_MGMT_NBR1_TYPE"));
            glIfDetailCr.put("dAccMgmtNbr1", null);
          }

          String accMgmtNbr2Opt = (String) toAccInfo.get("ACC_MGMT_NBR2_OPT");
          if (accMgmtNbr2Opt != null && !"2".equals(accMgmtNbr2Opt)) {
            glIfDetailCr.put("dAccMgmtNbr2Type", toAccInfo.get("ACC_MGMT_NBR2_TYPE"));
            glIfDetailCr.put("dAccMgmtNbr2", null);
          }
        }

        glIfDetailCr.put("dAccMgmtNbr3", advpayCt.getSupplier());

        glInterfaceMapper.insertGlInterface(glIfDetailCr);
      }

      // GL_INTERFACE 임포트
      GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
          GlInterfaceImportRequest.builder()
              .jobId(jobId)
              .delIfTable("N")
              .commit("N")
              .build());

      if (!"S".equals(importResult.getPResult())) {
        response.setResult("E");
        response.setErrbuff(importResult.getPErrbuff());
        return response;
      }

      // 전표헤더ID 추출 및 PREPAID_EXP_DTL 업데이트
      Long slpHeaderId = importResult.getSlpHeaderId();
      if (slpHeaderId != null) {
        PrepaidExpenseSettlementMapper.updatePrepaidExpDtlSlipId(
            request.getOfficeId(),
            request.getOrgId(),
            request.getDept(),
            request.getDate(),
            request.getSerPayCertf(),
            request.getSeqPayCertf(),
            request.getApplyYm(),
            slpHeaderId);
        log.info("PREPAID_EXP_DTL 전표ID 업데이트: slpHeaderId={}", slpHeaderId);
      }

      response.setResult("S");
      response.setErrbuff(null);
      log.info("선급비용 정산 처리 전표 생성 완료: jobId={}, slpHeaderId={}", jobId, slpHeaderId);

    } catch (Exception e) {
      log.error("선급비용 정산 처리 전표 생성 실패", e);
      response.setResult("E");
      response.setErrbuff(e.getMessage());
    }

    return response;
  }

  /**
   * 선급비용 정산 처리 전표 취소
   * P_PREPAID_EXPENSE_PKG.EXP_SLIP_DELETE 프로시저를 Java로 변환
   */
  @Transactional
  public PrepaidExpenseSettlementProcResponse cancelPrepaidExpenseSettlementSlip(PrepaidExpenseSettlementProcRequest request) {
    PrepaidExpenseSettlementProcResponse response = new PrepaidExpenseSettlementProcResponse();

    if (request == null || request.getAccSlpId() == null || request.getAccSlpId().isEmpty()) {
      response.setResult("E");
      response.setErrbuff("Request or Slip ID is null");
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    try {
      log.info("선급비용 정산 처리 전표 취소 시작: slpHeaderId={}", request.getAccSlpId());

      Long slpHeaderId = Long.parseLong(request.getAccSlpId());

      // 전표 헤더 존재 여부 확인
      int chkCnt = glInterfaceMapper.countSlipHeader(slpHeaderId);
      if (chkCnt == 0) {
        response.setResult("E");
        response.setErrbuff("전표 헤더를 찾을 수 없습니다. SLP_HEADER_ID = " + slpHeaderId);
        return response;
      }

      // 전기 여부 확인
      int postedCnt = glInterfaceMapper.countPostedSlip(slpHeaderId);
      if (postedCnt > 0) {
        response.setResult("E");
        response.setErrbuff("이미 전기된 전표입니다.");
        return response;
      }

      // SlipId로 PREPAID_EXP_DTL 상세 데이터 확인
      List<PrepaidExpenseSettlementDetailData> advpayCtList = PrepaidExpenseSettlementMapper
          .selectPrepaidExpenseSettlementDetailBySlipId(slpHeaderId);
      if (advpayCtList == null || advpayCtList.isEmpty()) {
        response.setResult("E");
        response.setErrbuff("선급비용 정산 데이터를 찾을 수 없습니다. SLP_HEADER_ID = " + slpHeaderId);
        return response;
      }

      // GL_INTERFACE를 사용한 전표 삭제
      GlInterfaceResultResponse deleteResult = glInterfaceService.deleteGlJournal(
          GlInterfaceDeleteRequest.builder()
              .slpHeaderId(slpHeaderId)
              .commit("N")
              .build());

      if (!"S".equals(deleteResult.getPResult())) {
        response.setResult("E");
        response.setErrbuff(deleteResult.getPErrbuff());
        return response;
      }

      // PREPAID_EXP_DTL 업데이트
      PrepaidExpenseSettlementMapper.updatePrepaidExpDtlSlipCancel(slpHeaderId);

      response.setResult("S");
      response.setErrbuff(null);
      log.info("선급비용 정산 처리 전표 취소 완료: slpHeaderId={}", slpHeaderId);

    } catch (NumberFormatException e) {
      log.error("전표 ID 형식 오류", e);
      response.setResult("E");
      response.setErrbuff("전표 ID 형식이 올바르지 않습니다: " + request.getAccSlpId());
    } catch (Exception e) {
      log.error("선급비용 정산 처리 전표 취소 실패", e);
      response.setResult("E");
      response.setErrbuff(e.getMessage());
    }

    return response;
  }

}

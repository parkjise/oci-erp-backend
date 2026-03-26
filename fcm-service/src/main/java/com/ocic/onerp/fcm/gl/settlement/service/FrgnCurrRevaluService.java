/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluService.java (fcm-service)
 * 설명        : 외화평가 서비스
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.gl.settlement.dto.FrgnCurrRevaluEvaluationData;
import com.ocic.onerp.fcm.gl.settlement.dto.FrgnCurrRevaluEvaluationHeader;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluCreatRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluDeleteRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluReverseRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluDetailListResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluHderListResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluResultResponse;
import com.ocic.onerp.fcm.gl.settlement.mapper.FrgnCurrRevaluMapper;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import com.ocic.onerp.fcm.gl.intrfc.mapper.GlInterfaceMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FrgnCurrRevaluService {

  private final FrgnCurrRevaluMapper frgnCurrRevaluMapper;
  private final GlInterfaceService glInterfaceService;
  private final GlInterfaceMapper glInterfaceMapper;

  /**
   * 외화평가 헤더 목록 조회
   * 
   * @param request 조회 요청
   * @return 외화평가 헤더 목록
   */
  @Transactional(readOnly = true)
  public List<FrgnCurrRevaluHderListResponse> selectFrgnCurrRevaluHderList(FrgnCurrRevaluSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return frgnCurrRevaluMapper.selectFrgnCurrRevaluHderList(request);
  }

  /**
   * 외화평가 상세 목록 조회
   * 
   * @param request 조회 요청
   * @return 외화평가 상세 목록
   */
  @Transactional(readOnly = true)
  public List<FrgnCurrRevaluDetailListResponse> selectFrgnCurrRevaluDetailList(FrgnCurrRevaluSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return frgnCurrRevaluMapper.selectFrgnCurrRevaluDetailList(request);
  }

  /**
   * 외화평가 생성
   * P_GL_ERV_PKG.CRT_ERV 프로시저를 Java로 변환
   * 
   * @param request 생성 요청
   * @return 처리 결과
   */
  @Transactional
  public FrgnCurrRevaluResultResponse createFrgnCurrRevalu(FrgnCurrRevaluCreatRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    FrgnCurrRevaluResultResponse response = new FrgnCurrRevaluResultResponse();

    try {
      log.info("외화평가 생성 시작: officeId={}, glDate={}, category={}",
          request.getPOfficeId(), request.getPGlDate(), request.getPCategory());

      // 전년말일자 계산
      String lastEndDate = calculateLastEndDate(request.getPGlDate());

      // 기본 정보 조회
      String pssnDept = frgnCurrRevaluMapper.getCmetcName(request.getPOfficeId(), "BASICD", "ACC_DEPT");
      String orgId = frgnCurrRevaluMapper.getOrgCode(request.getPOfficeId(), pssnDept);
      String dvs = frgnCurrRevaluMapper.getDvsCode(request.getPOfficeId(), pssnDept);

      // 평가자료 조회 (AR, AP, GL)
      List<FrgnCurrRevaluEvaluationData> evaluationDataList = frgnCurrRevaluMapper.selectFrgnCurrRevaluEvaluationData(
          request.getPOfficeId(),
          request.getPGlDate(),
          request.getPCategory(),
          request.getPGCurr(),
          pssnDept,
          orgId,
          dvs,
          lastEndDate);

      if (evaluationDataList == null || evaluationDataList.isEmpty()) {
        response.setPResult("S");
        response.setPErrbuff("평가할 데이터가 없습니다.");
        return response;
      }

      // 평가구분별 설명 접두사 설정
      String cateInvNme = getCategoryInvName(request.getPCategory());

      // 기준통화 정밀도 조회
      Integer gCurrPre = frgnCurrRevaluMapper.getCurrPrecision(request.getPOfficeId(), request.getPGCurr());
      if (gCurrPre == null) {
        gCurrPre = 0;
      }

      // 평가헤더 ID 생성
      Long exEvaluId = frgnCurrRevaluMapper.getNextFrgnCurrRevaluId();
      String descH = request.getPGlDate() + " FX Evaluations";

      // 평가헤더 삽입
      FrgnCurrRevaluEvaluationHeader header = new FrgnCurrRevaluEvaluationHeader();
      header.setFrExEvalId(exEvaluId);
      header.setOfficeId(evaluationDataList.get(0).getOfficeId());
      header.setEvaluationType(request.getPCategory());
      header.setStdDate(request.getPGlDate());
      header.setDescription(descH);
      header.setCreatedBy(request.getPUserId());
      header.setProgramId(request.getPProgramId());
      header.setTerminalId(request.getPTerminalId());
      frgnCurrRevaluMapper.insertFrgnCurrRevaluHeader(header);

      // 평가라인 생성
      int cnt = 0;
      for (FrgnCurrRevaluEvaluationData data : evaluationDataList) {
        cnt++;
        String desc = request.getPGlDate() + " " + request.getPCategory() + cateInvNme + data.getInvNo()
            + " FX Evaluation";

        // 평가년도와 매출년도 비교
        int evalYear = Integer.parseInt(request.getPGlDate().substring(0, 4));
        int glYear = getYearFromDate(data.getGlDate());

        BigDecimal occurAmt = data.getAmtKr();
        BigDecimal ervAmtKr;
        BigDecimal gainLoss;

        if (evalYear != glYear) {
          // 매출년도 < 평가년도
          ervAmtKr = data.getAmtFr()
              .multiply(data.getStdExRate())
              .divide(new BigDecimal(data.getECurrConv()), 0, RoundingMode.HALF_UP);
          gainLoss = ervAmtKr.subtract(occurAmt);
        } else {
          // 매출년도 = 평가년도
          ervAmtKr = data.getAmtFr()
              .multiply(data.getStdExRate())
              .divide(new BigDecimal(data.getECurrConv()), 0, RoundingMode.HALF_UP);
          gainLoss = ervAmtKr.subtract(occurAmt);
        }

        // AP인 경우 손익 반전
        if ("AP".equals(request.getPCategory())) {
          gainLoss = gainLoss.multiply(new BigDecimal(-1));
        }

        // 평가 상세 삽입
        Map<String, Object> detailMap = new HashMap<>();
        detailMap.put("frExEvalId", exEvaluId);
        detailMap.put("invoiceId", data.getInvId());
        detailMap.put("invoiceNumber", data.getInvNo());
        detailMap.put("accMgmtNbr1", data.getCustno());
        detailMap.put("accMgmtNbr2", data.getMgmt2());
        detailMap.put("accCode", data.getAccCde());
        detailMap.put("currency", data.getCurr());
        detailMap.put("exchangeRate", data.getExRate());
        detailMap.put("occurAmtFr", data.getAmtFr());
        detailMap.put("occurAmt", occurAmt);
        detailMap.put("evaluExRate", data.getStdExRate());
        detailMap.put("exchangeAmt", ervAmtKr);
        detailMap.put("gainLossAmt", gainLoss);
        detailMap.put("pssnDept", data.getPssnDept());
        detailMap.put("orgId", data.getOrgId());
        detailMap.put("dvs", data.getDvs());
        detailMap.put("attribute01", null);
        detailMap.put("attribute02", null);
        detailMap.put("attribute03", null);
        detailMap.put("attribute04", null);
        detailMap.put("attribute05", null);
        detailMap.put("attribute06", null);
        detailMap.put("attribute07", null);
        detailMap.put("attribute08", null);
        detailMap.put("attribute09", null);
        detailMap.put("attribute10", desc);
        detailMap.put("createdBy", request.getPUserId());
        detailMap.put("programId", request.getPProgramId());
        detailMap.put("terminalId", request.getPTerminalId());

        frgnCurrRevaluMapper.insertFrgnCurrRevaluDetail(detailMap);
      }

      // 전표 생성
      if (cnt > 0) {
        FrgnCurrRevaluResultResponse slipResult = createFrgnCurrRevaluSlip(
            exEvaluId,
            request.getPGCurr(),
            request.getPProgramId(),
            request.getPTerminalId());

        if (!"S".equals(slipResult.getPResult())) {
          response.setPResult("E");
          response.setPErrbuff(slipResult.getPErrbuff());
          throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, slipResult.getPErrbuff());
        }
      }

      response.setPResult("S");
      response.setPErrbuff(null);
      log.info("외화평가 생성 완료: exEvaluId={}, cnt={}", exEvaluId, cnt);

    } catch (OnerpBizException e) {
      throw e;
    } catch (Exception e) {
      log.error("외화평가 생성 실패", e);
      response.setPResult("E");
      response.setPErrbuff(e.getMessage());
      throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, e.getMessage());
    }

    return response;
  }

  /**
   * 외화평가 삭제
   * P_GL_ERV_PKG.DEL_ERV 프로시저를 Java로 변환
   * 
   * @param request 삭제 요청
   * @return 처리 결과
   */
  @Transactional
  public FrgnCurrRevaluResultResponse deleteFrgnCurrRevalu(FrgnCurrRevaluDeleteRequest request) {
    if (request == null || !StringUtils.hasText(request.getPExEvaluId())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    FrgnCurrRevaluResultResponse response = new FrgnCurrRevaluResultResponse();

    try {
      log.info("외화평가 삭제 시작: exEvaluId={}", request.getPExEvaluId());

      Long exEvaluId = Long.parseLong(request.getPExEvaluId());

      // 평가자료 헤더 조회
      FrgnCurrRevaluEvaluationHeader header = frgnCurrRevaluMapper.selectFrgnCurrRevaluEvaluationHeader(exEvaluId);
      if (header == null) {
        response.setPResult("E");
        response.setPErrbuff("평가자료를 찾을 수 없습니다. FR_EX_EVAL_ID = " + exEvaluId);
        throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, response.getPErrbuff());
      }

      // 원전표 삭제 (Reverse 전표보다 먼저 삭제)
      if (header.getSlpHeaderId() != null && header.getSlpHeaderId() > 0) {
        GlInterfaceResultResponse delResult = deleteFrgnCurrRevaluSlip(header.getSlpHeaderId());
        if (!"S".equals(delResult.getPResult())) {
          response.setPResult("E");
          response.setPErrbuff(delResult.getPErrbuff());
          throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, delResult.getPErrbuff());
        }
        frgnCurrRevaluMapper.updateFrgnCurrRevaluHeaderSlpIdNull(exEvaluId);
      }

      // Reverse 전표 삭제 (원전표 삭제 후)
      if (header.getRevSlpHeaderId() != null && header.getRevSlpHeaderId() > 0) {
        GlInterfaceResultResponse delResult = deleteFrgnCurrRevaluSlip(header.getRevSlpHeaderId());
        if (!"S".equals(delResult.getPResult())) {
          response.setPResult("E");
          response.setPErrbuff(delResult.getPErrbuff());
          throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, delResult.getPErrbuff());
        }
        frgnCurrRevaluMapper.updateFrgnCurrRevaluHeaderRevSlpIdNull(exEvaluId);
      }

      // 평가라인 삭제
      frgnCurrRevaluMapper.deleteFrgnCurrRevaluDetail(exEvaluId);

      // 평가헤더 삭제
      frgnCurrRevaluMapper.deleteFrgnCurrRevaluHeader(exEvaluId);

      response.setPResult("S");
      response.setPErrbuff(null);
      log.info("외화평가 삭제 완료: exEvaluId={}", exEvaluId);

    } catch (OnerpBizException e) {
      throw e;
    } catch (Exception e) {
      log.error("외화평가 삭제 실패", e);
      response.setPResult("E");
      response.setPErrbuff(e.getMessage());
      throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, e.getMessage());
    }

    return response;
  }

  /**
   * 외화평가 Reverse
   * P_GL_ERV_PKG.CRT_REV 프로시저를 Java로 변환
   * 
   * @param request Reverse 요청
   * @return 처리 결과
   */
  @Transactional
  public FrgnCurrRevaluResultResponse reverseFrgnCurrRevalu(FrgnCurrRevaluReverseRequest request) {
    if (request == null || !StringUtils.hasText(request.getPSlipId())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    FrgnCurrRevaluResultResponse response = new FrgnCurrRevaluResultResponse();

    try {
      log.info("외화평가 Reverse 시작: slipId={}, revGlDate={}",
          request.getPSlipId(), request.getPRevGlDate());

      Long slipId = Long.parseLong(request.getPSlipId());

      // 원전표 헤더 조회
      Map<String, Object> originalHeader = frgnCurrRevaluMapper.selectSlipHeader(slipId);
      if (originalHeader == null) {
        response.setPResult("E");
        response.setPErrbuff("전표 헤더를 찾을 수 없습니다. SLP_HEADER_ID = " + slipId);
        throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, response.getPErrbuff());
      }

      // 원전표가 외화평가 전표인지 확인
      FrgnCurrRevaluEvaluationHeader evalHeader = frgnCurrRevaluMapper
          .selectFrgnCurrRevaluEvaluationHeaderBySlipId(slipId);
      if (evalHeader == null) {
        response.setPResult("E");
        response.setPErrbuff("해당 전표는 외화평가 전표가 아닙니다. SLP_HEADER_ID = " + slipId);
        throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, response.getPErrbuff());
      }

      // Reverse 전표가 이미 존재하는지 확인
      if (evalHeader.getRevSlpHeaderId() != null && evalHeader.getRevSlpHeaderId() > 0) {
        response.setPResult("E");
        response.setPErrbuff("Reverse 전표가 이미 존재합니다. REV_SLP_HEADER_ID = " + evalHeader.getRevSlpHeaderId());
        throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, response.getPErrbuff());
      }

      // Reverse 전표 헤더 ID 생성
      Long revSlpHeaderId = frgnCurrRevaluMapper.getNextSlipHeaderId();

      // Reverse 전표 일련번호 조회
      Integer maxSer = frgnCurrRevaluMapper.getMaxSlipSerial(
          (String) originalHeader.get("BLT_OFFICE_ID"),
          request.getPRevGlDate());
      if (maxSer == null) {
        maxSer = 1;
      }

      // Reverse 전표 헤더 생성
      Map<String, Object> revHeader = new HashMap<>();
      revHeader.put("slpHeaderId", revSlpHeaderId);
      revHeader.put("bltOfficeId", originalHeader.get("BLT_OFFICE_ID"));
      revHeader.put("bltDeptAckSlp", originalHeader.get("BLT_DEPT_ACK_SLP"));
      revHeader.put("bltDateAckSlp", request.getPRevGlDate());
      revHeader.put("serAckSlp", maxSer);
      revHeader.put("makeDept", originalHeader.get("MAKE_DEPT"));
      revHeader.put("slipType", originalHeader.get("SLIP_TYPE"));
      revHeader.put("exptnTgt", "N");
      revHeader.put("slipExptnSrc", originalHeader.get("SLIP_EXPTN_SRC"));
      revHeader.put("orgId", originalHeader.get("ORG_ID"));
      revHeader.put("sourceTable", originalHeader.get("SOURCE_TABLE"));
      revHeader.put("keyFieldNames", originalHeader.get("KEY_FIELD_NAMES"));
      revHeader.put("keyDataType", originalHeader.get("KEY_DATA_TYPE"));
      revHeader.put("keyValue", originalHeader.get("KEY_VALUE"));
      revHeader.put("reference1", originalHeader.get("REFERENCE1"));
      revHeader.put("reference2", originalHeader.get("REFERENCE2"));
      revHeader.put("reference3", originalHeader.get("REFERENCE3"));
      revHeader.put("reference4", originalHeader.get("REFERENCE4"));
      revHeader.put("reference5", originalHeader.get("REFERENCE5"));
      revHeader.put("reference6", originalHeader.get("REFERENCE6"));
      revHeader.put("reference7", originalHeader.get("REFERENCE7"));
      revHeader.put("reference8", originalHeader.get("REFERENCE8"));
      revHeader.put("reference9", originalHeader.get("REFERENCE9"));
      revHeader.put("reference10", originalHeader.get("REFERENCE10"));
      revHeader.put("curUnit", originalHeader.get("CUR_UNIT"));
      revHeader.put("dvs", originalHeader.get("DVS"));
      revHeader.put("description", "Reverse_" + originalHeader.get("DESCRIPTION"));
      revHeader.put("sumTotAmt", negateBigDecimal((BigDecimal) originalHeader.get("SUM_TOT_AMT")));
      revHeader.put("crDbCnt", originalHeader.get("CR_DB_CNT"));
      revHeader.put("userId", request.getPUserId());
      revHeader.put("createdBy", request.getPUserId());
      revHeader.put("lastUpdatedBy", request.getPUserId());
      revHeader.put("programId", request.getPProgramId());
      revHeader.put("terminalId", request.getPTerminalId());

      frgnCurrRevaluMapper.insertSlipHeader(revHeader);

      // Reverse 전표 상세 생성 (원전표 상세 조회 후 금액 반전하여 삽입)
      List<Map<String, Object>> originalDetailList = frgnCurrRevaluMapper.selectSlipDetailList(slipId);

      int seqAckSlp = 0;
      for (Map<String, Object> originalDetail : originalDetailList) {
        seqAckSlp++;
        Map<String, Object> revDetail = new HashMap<>(originalDetail);
        revDetail.put("slpHeaderId", revSlpHeaderId);
        revDetail.put("bltOfficeId", revHeader.get("bltOfficeId"));
        revDetail.put("bltDeptAckSlp", revHeader.get("bltDeptAckSlp"));
        revDetail.put("bltDateAckSlp", request.getPRevGlDate());
        revDetail.put("serAckSlp", maxSer);
        revDetail.put("seqAckSlp", seqAckSlp);
        revDetail.put("occurAmt", negateBigDecimal((BigDecimal) originalDetail.get("OCCUR_AMT")));
        revDetail.put("occurAmtFr", negateBigDecimal((BigDecimal) originalDetail.get("OCCUR_AMT_FR")));
        revDetail.put("exptnTgt", "N");
        revDetail.put("userId", request.getPUserId());
        revDetail.put("orgId", revHeader.get("orgId"));
        revDetail.put("createdBy", request.getPUserId());
        revDetail.put("lastUpdatedBy", request.getPUserId());
        revDetail.put("programId", request.getPProgramId());
        revDetail.put("terminalId", request.getPTerminalId());

        frgnCurrRevaluMapper.insertSlipDetail(revDetail);
      }

      // 외화평가 헤더에 Reverse 전표 ID 업데이트
      frgnCurrRevaluMapper.updateFrgnCurrRevaluHeaderRevSlpId(evalHeader.getFrExEvalId(), revSlpHeaderId);

      response.setPResult("S");
      response.setPErrbuff(null);
      log.info("외화평가 Reverse 완료: slipId={}, revSlpHeaderId={}", slipId, revSlpHeaderId);

    } catch (OnerpBizException e) {
      throw e;
    } catch (Exception e) {
      log.error("외화평가 Reverse 실패", e);
      response.setPResult("E");
      response.setPErrbuff(e.getMessage());
      throw new OnerpBizException(ErrorCode.SYSTEM_ERROR, e.getMessage());
    }

    return response;
  }

  /**
   * 외화평가 전표 생성
   * P_GL_ERV_PKG.ERV_CRT_SLP 프로시저를 Java로 변환
   * 내부 메서드
   * 
   * @param frExEvalId 외화평가ID
   * @param gCurr      기준통화
   * @param programId  프로그램ID
   * @param terminalId 터미널ID
   * @return 처리 결과
   */
  private FrgnCurrRevaluResultResponse createFrgnCurrRevaluSlip(Long frExEvalId, String gCurr,
      String programId, String terminalId) {
    FrgnCurrRevaluResultResponse response = new FrgnCurrRevaluResultResponse();

    try {
      log.info("외화평가 전표 생성 시작: frExEvalId={}", frExEvalId);

      // 평가헤더 조회
      FrgnCurrRevaluEvaluationHeader header = frgnCurrRevaluMapper.selectFrgnCurrRevaluEvaluationHeader(frExEvalId);
      if (header == null) {
        response.setPResult("E");
        response.setPErrbuff("평가헤더를 찾을 수 없습니다. FR_EX_EVAL_ID = " + frExEvalId);
        return response;
      }

      // 외화손익 계정코드 조회
      String fxGain = frgnCurrRevaluMapper.getAutoAccCode(
          header.getOfficeId(), header.getEvaluationType(), "JOURNAL", "FXG", "EVALUATE");
      String fxLoss = frgnCurrRevaluMapper.getAutoAccCode(
          header.getOfficeId(), header.getEvaluationType(), "JOURNAL", "FXL", "EVALUATE");

      // 기본 정보 조회
      String pssnDept = frgnCurrRevaluMapper.getCmetcName(header.getOfficeId(), "BASICD", "ACC_DEPT");
      String orgId = frgnCurrRevaluMapper.getOrgCode(header.getOfficeId(), pssnDept);
      String dvs = frgnCurrRevaluMapper.getDvsCode(header.getOfficeId(), pssnDept);

      // 직원 부서 조회
      String makeDept = frgnCurrRevaluMapper.getEmployeeDept(header.getCreatedBy());
      if (!StringUtils.hasText(makeDept)) {
        makeDept = pssnDept;
      }

      // GL_INTERFACE JOB_ID 생성
      String jobId = glInterfaceMapper.getNextGlJobId();
      if (!StringUtils.hasText(jobId)) {
        jobId = "GL000000001";
      }

      // GL_INTERFACE 헤더 데이터 준비
      Map<String, Object> glIfHeader = new HashMap<>();
      glIfHeader.put("jobId", jobId);
      glIfHeader.put("hBltOfficeId", header.getOfficeId());
      glIfHeader.put("hBltDeptAckSlp", "MSD");
      glIfHeader.put("hBltDateAckSlp", header.getStdDate());
      glIfHeader.put("hMakeDept", makeDept);
      glIfHeader.put("hSlipType", "G");
      glIfHeader.put("hSlipSrc", "G01");
      glIfHeader.put("hOrgId", dvs);
      glIfHeader.put("hSourceTable", "ACCT.CGL_EXCHANGE_EVALUATION_H");
      glIfHeader.put("hKeyFieldNames", "FR_EX_EVAL_ID");
      glIfHeader.put("hKeyDataType", "NUMBER");
      glIfHeader.put("hKeyValue", String.valueOf(frExEvalId));
      glIfHeader.put("hReference1", String.valueOf(frExEvalId));
      glIfHeader.put("hCurrUnit", gCurr);
      glIfHeader.put("hDescription", header.getDescription());
      // STATUS 코드 설정 (GL_INTERFACE_PKG.V_STATUS_LOOKUP 변환)
      // V_STATUS_LOOKUP('N') := 'NEW';
      // V_STATUS_LOOKUP('G') := 'PROCESSING';
      // V_STATUS_LOOKUP('D') := 'PROCESSED';
      // V_STATUS_LOOKUP('E') := 'ERROR';
      // 초기 상태는 'N' (NEW)로 설정
      glIfHeader.put("status", "N");
      glIfHeader.put("userId", header.getCreatedBy());
      glIfHeader.put("programId", programId);
      glIfHeader.put("terminalId", terminalId);

      // 평가 상세 목록 조회 (전표생성용)
      List<Map<String, Object>> detailList = frgnCurrRevaluMapper.selectFrgnCurrRevaluDetailForSlip(frExEvalId);

      int lineNumber = 0;

      // 평가라인 처리
      for (Map<String, Object> detail : detailList) {
        lineNumber++;

        // invoice_seq 업데이트
        frgnCurrRevaluMapper.updateFrgnCurrRevaluDetailInvoiceSeq(
            frExEvalId,
            ((Number) detail.get("INVOICE_ID")).longValue(),
            lineNumber);

        // GL_INTERFACE 상세 데이터 준비
        Map<String, Object> glIfDetail = new HashMap<>(glIfHeader);
        glIfDetail.put("dLineNumber", lineNumber);
        glIfDetail.put("dGlDate", header.getStdDate());
        glIfDetail.put("dPssnDept", detail.get("PSSN_DEPT"));
        glIfDetail.put("dDvs", detail.get("DVS"));
        glIfDetail.put("dOrgId", detail.get("ORG_ID"));
        glIfDetail.put("dAccMgmtNbr3", detail.get("ACC_MGMT_NBR1"));
        glIfDetail.put("dDescription", detail.get("L_REM"));
        glIfDetail.put("dFromSource", "ACCT.CGL_EXCHANGE_EVALUATION_H");
        glIfDetail.put("dSourceId", frExEvalId);
        glIfDetail.put("dCurr", detail.get("CURRENCY"));

        String currency = (String) detail.get("CURRENCY");
        if (gCurr.equals(currency)) {
          glIfDetail.put("dExchgRate", BigDecimal.ONE);
          glIfDetail.put("dExRateType", "User");
        } else {
          glIfDetail.put("dExchgRate", detail.get("EVALU_EX_RATE"));
          glIfDetail.put("dExRateType", "Daily Rate");
        }

        // 차대변 타입 결정
        BigDecimal gainLossAmt = (BigDecimal) detail.get("GAIN_LOSS_AMT");
        if (gainLossAmt.compareTo(BigDecimal.ZERO) > 0) {
          glIfDetail.put("dDrCrType", "D");
        } else {
          glIfDetail.put("dDrCrType", "C");
        }

        glIfDetail.put("dAmount", gainLossAmt.abs());
        glIfDetail.put("dAmountFr", BigDecimal.ZERO);
        glIfDetail.put("dAccRelAmt", BigDecimal.ZERO);
        glIfDetail.put("dAccountCode", detail.get("ACC_CODE"));

        // 계정코드 정보 조회
        Map<String, Object> accInfo = frgnCurrRevaluMapper.selectAccountCode(
            (String) detail.get("OFFICE_ID"),
            (String) detail.get("ACC_CODE"));

        if (accInfo != null) {
          String accMgmtNbr1Opt = (String) accInfo.get("ACC_MGMT_NBR1_OPT");
          if (accMgmtNbr1Opt != null && !"2".equals(accMgmtNbr1Opt)) {
            glIfDetail.put("dAccMgmtNbr1Type", accInfo.get("ACC_MGMT_NBR1_TYPE"));
            glIfDetail.put("dAccMgmtNbr1", detail.get("ACC_MGMT_NBR1"));
          }

          String accMgmtNbr2Opt = (String) accInfo.get("ACC_MGMT_NBR2_OPT");
          if (accMgmtNbr2Opt != null && !"2".equals(accMgmtNbr2Opt)) {
            glIfDetail.put("dAccMgmtNbr2Type", accInfo.get("ACC_MGMT_NBR2_TYPE"));
            glIfDetail.put("dAccMgmtNbr2", detail.get("ACC_MGMT_NBR2"));
          }
        }

        glIfDetail.put("dOccurDate", header.getStdDate());
        glIfDetail.put("dMaturDate", null);
        glIfDetail.put("dUnit", currency);
        glIfDetail.put("dCstCde", null);
        glIfDetail.put("dBudgetCode", null);
        glIfDetail.put("dVatWthTaxType", null);

        glInterfaceMapper.insertGlInterface(glIfDetail);
      }

      // 환산평가라인 처리 (손익 합계)
      List<Map<String, Object>> gainLossList = frgnCurrRevaluMapper.selectFrgnCurrRevaluGainLossSum(frExEvalId);

      for (Map<String, Object> gainLoss : gainLossList) {
        lineNumber++;

        Map<String, Object> glIfDetail = new HashMap<>(glIfHeader);
        glIfDetail.put("dLineNumber", lineNumber);
        glIfDetail.put("dGlDate", header.getStdDate());
        glIfDetail.put("dPssnDept", pssnDept);
        glIfDetail.put("dDvs", dvs);
        glIfDetail.put("dOrgId", orgId);
        glIfDetail.put("dAccMgmtNbr3", null);
        glIfDetail.put("dDescription", header.getDescription());
        glIfDetail.put("dFromSource", "ACCT.CGL_EXCHANGE_EVALUATION_H");
        glIfDetail.put("dSourceId", frExEvalId);
        glIfDetail.put("dCurr", gCurr);
        glIfDetail.put("dExchgRate", BigDecimal.ONE);
        glIfDetail.put("dExRateType", "User");

        BigDecimal gainLossAmt = (BigDecimal) gainLoss.get("GAIN_LOSS_AMT");
        if (gainLossAmt.compareTo(BigDecimal.ZERO) > 0) {
          glIfDetail.put("dDrCrType", "C");
          glIfDetail.put("dAccountCode", fxGain);
        } else {
          glIfDetail.put("dDrCrType", "D");
          glIfDetail.put("dAccountCode", fxLoss);
        }

        glIfDetail.put("dAmount", gainLossAmt.abs());
        glIfDetail.put("dAmountFr", gainLossAmt.abs());
        glIfDetail.put("dAccRelAmt", BigDecimal.ZERO);

        // 계정코드 정보 조회
        Map<String, Object> accInfo = frgnCurrRevaluMapper.selectAccountCode(
            (String) gainLoss.get("OFFICE_ID"),
            (String) glIfDetail.get("dAccountCode"));

        if (accInfo != null) {
          String accMgmtNbr1Opt = (String) accInfo.get("ACC_MGMT_NBR1_OPT");
          if (accMgmtNbr1Opt != null && !"2".equals(accMgmtNbr1Opt)) {
            glIfDetail.put("dAccMgmtNbr1Type", accInfo.get("ACC_MGMT_NBR1_TYPE"));
            glIfDetail.put("dAccMgmtNbr1", null);
          }

          String accMgmtNbr2Opt = (String) accInfo.get("ACC_MGMT_NBR2_OPT");
          if (accMgmtNbr2Opt != null && !"2".equals(accMgmtNbr2Opt)) {
            glIfDetail.put("dAccMgmtNbr2Type", accInfo.get("ACC_MGMT_NBR2_TYPE"));
            glIfDetail.put("dAccMgmtNbr2", null);
          }
        }

        glIfDetail.put("dOccurDate", header.getStdDate());
        glIfDetail.put("dMaturDate", null);
        glIfDetail.put("dUnit", gCurr);
        glIfDetail.put("dCstCde", null);
        glIfDetail.put("dBudgetCode", null);
        glIfDetail.put("dVatWthTaxType", null);

        glInterfaceMapper.insertGlInterface(glIfDetail);
      }

      // GL_INTERFACE 임포트
      GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
          GlInterfaceImportRequest.builder()
              .jobId(jobId)
              .delIfTable("N")
              .commit("N")
              .build());

      if (!"S".equals(importResult.getPResult())) {
        response.setPResult("E");
        response.setPErrbuff(importResult.getPErrbuff());
        return response;
      }

      // 전표헤더ID 추출 및 외화평가 헤더 업데이트
      Long slpHeaderId = importResult.getSlpHeaderId();
      if (slpHeaderId != null) {
        frgnCurrRevaluMapper.updateFrgnCurrRevaluHeaderSlpId(frExEvalId, slpHeaderId);
        log.info("외화평가 헤더 전표ID 업데이트: frExEvalId={}, slpHeaderId={}", frExEvalId, slpHeaderId);
      }

      response.setPResult("S");
      response.setPErrbuff(null);
      log.info("외화평가 전표 생성 완료: frExEvalId={}, jobId={}, slpHeaderId={}", frExEvalId, jobId, slpHeaderId);

    } catch (Exception e) {
      log.error("외화평가 전표 생성 실패", e);
      response.setPResult("E");
      response.setPErrbuff(e.getMessage());
    }

    return response;
  }

  /**
   * 외화평가 전표 삭제
   * P_GL_ERV_PKG.ERV_DEL_SLP 프로시저를 Java로 변환
   * 내부 메서드
   * 
   * @param slipId 전표ID
   * @return 처리 결과
   */
  private GlInterfaceResultResponse deleteFrgnCurrRevaluSlip(Long slipId) {
    return glInterfaceService.deleteGlJournal(
        GlInterfaceDeleteRequest.builder()
            .slpHeaderId(slipId)
            .commit("N")
            .build());
  }

  /**
   * 전년말일자 계산
   */
  private String calculateLastEndDate(String glDate) {
    int year = Integer.parseInt(glDate.substring(0, 4));
    return String.valueOf(year - 1) + "1231";
  }

  /**
   * 평가구분별 설명 접두사
   */
  private String getCategoryInvName(String category) {
    if ("AR".equals(category)) {
      return " Sales No.( ";
    } else if ("AP".equals(category)) {
      return " Invoice No.( ";
    } else {
      return " ";
    }
  }

  /**
   * YYYYMMDD String에서 연도 추출
   */
  private int getYearFromDate(String dateStr) {
    if (dateStr == null || dateStr.length() < 4) {
      return 0;
    }
    return Integer.parseInt(dateStr.substring(0, 4));
  }

  /**
   * BigDecimal 부호 반전
   */
  private BigDecimal negateBigDecimal(BigDecimal value) {
    if (value == null) {
      return BigDecimal.ZERO;
    }
    return value.multiply(new BigDecimal(-1));
  }

}
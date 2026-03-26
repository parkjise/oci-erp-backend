/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtClosPopupService.java (fcm-service)
 * 설명        : 월마감 팝업 서비스
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.gl.closing.popup.dto.request.MtClosPopupCreatRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.request.MtClosPopupSrchRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.MtClosPopupMTListResponse;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.MtClosPopupProcResponse;
import com.ocic.onerp.fcm.gl.closing.popup.mapper.MtClosPopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MtClosPopupService {

  private final MtClosPopupMapper mtClosPopupMapper;
  private final ClosingPopupCommonService closingPopupCommonService;

  /**
   * 월마감 팝업 월 목록 조회
   */
  @Transactional(readOnly = true)
  public List<MtClosPopupMTListResponse> selectMtClosPopupMTList(MtClosPopupSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return mtClosPopupMapper.selectMtClosPopupMTList(request);
  }

  /**
   * 월마감 팝업 TAG 생성
   * P_ACCT_MTH_CLOSE_NEW 프로시저를 Java로 변환
   * 
   * 프로시저 로직:
   * 1. acmthglg, acmthslg 테이블에서 기존 데이터 삭제
   * 2. 실제 회계연월 시작부터 종료까지 반복
   * - p_acct_mth_slg_glg_new 호출
   * - p_acct_sum_high_slg_new 호출
   * - p_acct_sum_high_glg_new 호출
   * 3. p_acct_mth_slg2 호출
   */
  @Transactional
  public MtClosPopupProcResponse createMtClosPopupTagCreat(MtClosPopupCreatRequest request) {
    MtClosPopupProcResponse response = new MtClosPopupProcResponse();

    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Request is null");
    }

    log.info("월마감 서비스 시작: officeId={}, realYmF={}, realYmT={}, dvs={}", request.getOfficeId(),
        request.getRealYmF(), request.getRealYmT(), request.getDvs());

    String rspnOfficeId = request.getRspnOfficeId();
    String officeId = request.getOfficeId();
    String realYmF = request.getRealYmF();
    String realYmT = request.getRealYmT();
    String dvs = request.getDvs();
    String userId = request.getUserId();
    String programId = request.getProgramId();
    String terminalId = request.getTerminalId();

    // 1. 기존 데이터 삭제
    mtClosPopupMapper.deleteAcmthglg(officeId, realYmF, realYmT, dvs);
    mtClosPopupMapper.deleteAcmthslg(officeId, realYmF, realYmT, dvs);

    // 2. 실제 회계연월 시작부터 종료까지 반복
    int vRealYmF = Integer.parseInt(realYmF);
    int vRealYmT = Integer.parseInt(realYmT);

    while (vRealYmF <= vRealYmT) {
      String year = String.valueOf(vRealYmF).substring(0, 4);
      String mth = String.valueOf(vRealYmF).substring(4, 6);

      log.info("처리 중: year={}, mth={}", year, mth);

      // p_acct_mth_slg_glg_new 호출
      processAcctMthSlgGlgNew(rspnOfficeId, officeId, year, mth, dvs, userId,
          programId, terminalId);

      // p_acct_sum_high_slg_new 호출
      processAcctSumHighSlgNew(rspnOfficeId, officeId, year, mth, dvs, userId, programId,
          terminalId);

      // p_acct_sum_high_glg_new 호출
      processAcctSumHighGlgNew(rspnOfficeId, officeId, year, mth, dvs, userId, programId,
          terminalId);

      // 다음 월 계산
      if ("12".equals(mth)) {
        year = String.valueOf(Integer.parseInt(year) + 1);
        mth = "01";
      } else {
        mth = String.format("%02d", Integer.parseInt(mth) + 1);
      }
      vRealYmF = Integer.parseInt(year + mth);
    }

    // 3. p_acct_mth_slg2 호출 (공통 메서드 사용)
    String result = closingPopupCommonService.processAcctMthSlg2(rspnOfficeId, officeId, realYmF,
        realYmT, dvs, userId, programId, terminalId);
    if (!"OK".equals(result)) {
      throw new OnerpBizException(result);
    }

    response.setResult("OK");
    log.info("월마감 서비스 완료: officeId={}", officeId);

    return response;
  }

  /**
   * P_ACCT_MTH_SLG_GLG_NEW 프로시저를 Java로 변환
   */
  /**
   * P_ACCT_MTH_SLG_GLG_NEW 프로시저를 Java로 변환
   */
  private void processAcctMthSlgGlgNew(String rspnOfficeId, String officeId, String year,
      String mth, String dvs, String userId, String programId, String terminalId) {
    // CURSOR 데이터 조회
    List<Map<String, Object>> cursorData = mtClosPopupMapper.selectAcmthSlgGlgData(officeId, year,
        mth, dvs);

    for (Map<String, Object> row : cursorData) {
      String lsDvs = (String) row.get("dvs");
      String accCode = (String) row.get("accCode");
      String mgmt1 = (String) row.get("mgmt1");
      String mgmt2 = (String) row.get("mgmt2");
      BigDecimal drQty = (BigDecimal) row.get("drQty");
      BigDecimal drAmt = (BigDecimal) row.get("drAmt");
      BigDecimal crQty = (BigDecimal) row.get("crQty");
      BigDecimal crAmt = (BigDecimal) row.get("crAmt");
      String unit = (String) row.get("unit");
      String orgId = (String) row.get("orgId");

      // acmthslg 처리
      int icnt = mtClosPopupMapper.countAcmthslg(officeId, year, mth, lsDvs, accCode, mgmt1,
          mgmt2);
      Map<String, Object> slgData = new HashMap<>();
      slgData.put("officeId", officeId);
      slgData.put("year", year);
      slgData.put("mth", mth);
      slgData.put("dvs", lsDvs);
      slgData.put("accCode", accCode);
      slgData.put("accMgmtNbr1", mgmt1);
      slgData.put("accMgmtNbr2", mgmt2);
      slgData.put("unit", unit != null ? unit : " ");
      slgData.put("drQty", drQty != null ? drQty : BigDecimal.ZERO);
      slgData.put("drAmt", drAmt != null ? drAmt : BigDecimal.ZERO);
      slgData.put("crQty", crQty != null ? crQty : BigDecimal.ZERO);
      slgData.put("crAmt", crAmt != null ? crAmt : BigDecimal.ZERO);
      slgData.put("orgId", orgId != null ? orgId : " ");
      slgData.put("userId", userId);
      slgData.put("programId", programId);
      slgData.put("terminalId", terminalId);

      if (icnt == 0) {
        mtClosPopupMapper.insertAcmthslg(slgData);
      } else {
        mtClosPopupMapper.updateAcmthslg(slgData);
      }

      // acmthglg 처리
      icnt = mtClosPopupMapper.countAcmthglg(officeId, year, mth, lsDvs, accCode);
      Map<String, Object> glgData = new HashMap<>();
      glgData.put("officeId", officeId);
      glgData.put("year", year);
      glgData.put("mth", mth);
      glgData.put("dvs", lsDvs);
      glgData.put("accCode", accCode);
      glgData.put("drAmt", drAmt != null ? drAmt : BigDecimal.ZERO);
      glgData.put("crAmt", crAmt != null ? crAmt : BigDecimal.ZERO);
      glgData.put("drAmtCash", BigDecimal.ZERO);
      glgData.put("crAmtCash", BigDecimal.ZERO);
      glgData.put("drAmtOther", drQty != null ? drQty : BigDecimal.ZERO);
      glgData.put("crAmtOther", crQty != null ? crQty : BigDecimal.ZERO);
      glgData.put("orgId", orgId != null ? orgId : " ");
      glgData.put("userId", userId);
      glgData.put("programId", programId);
      glgData.put("terminalId", terminalId);

      if (icnt == 0) {
        mtClosPopupMapper.insertAcmthglg(glgData);
      } else {
        mtClosPopupMapper.updateAcmthglg(glgData);
      }
    }
  }

  /**
   * P_ACCT_SUM_HIGH_SLG_NEW 프로시저를 Java로 변환
   */
  /**
   * P_ACCT_SUM_HIGH_SLG_NEW 프로시저를 Java로 변환
   */
  private void processAcctSumHighSlgNew(String rspnOfficeId, String officeId, String year,
      String mth, String dvs, String userId, String programId, String terminalId) {
    List<Map<String, Object>> cursorData = mtClosPopupMapper.selectAcmthslgForHigh(officeId, year,
        mth, dvs);

    for (Map<String, Object> row : cursorData) {
      String accCode = (String) row.get("accCode");
      Map<String, Object> highAccCodeMap = mtClosPopupMapper.selectHighAccCode(rspnOfficeId,
          accCode);

      if (highAccCodeMap == null) {
        continue;
      }

      String[] highAccCodes = new String[5];
      highAccCodes[0] = (String) highAccCodeMap.get("highAccCode1");
      highAccCodes[1] = (String) highAccCodeMap.get("highAccCode2");
      highAccCodes[2] = (String) highAccCodeMap.get("highAccCode3");
      highAccCodes[3] = (String) highAccCodeMap.get("highAccCode4");
      highAccCodes[4] = (String) highAccCodeMap.get("highAccCode5");

      for (int i = 0; i < 5; i++) {
        String vAccCodeHigh = highAccCodes[i];
        if (vAccCodeHigh == null || vAccCodeHigh.trim().length() <= 1
            || vAccCodeHigh.equals(accCode)) {
          continue;
        }

        String accMgmtNbr1 = (String) row.get("accMgmtNbr1");
        String accMgmtNbr2 = (String) row.get("accMgmtNbr2");
        BigDecimal drQty = (BigDecimal) row.get("drQty");
        BigDecimal drAmt = (BigDecimal) row.get("drAmt");
        BigDecimal crQty = (BigDecimal) row.get("crQty");
        BigDecimal crAmt = (BigDecimal) row.get("crAmt");
        String orgId = (String) row.get("orgId");
        String lsDvs = (String) row.get("dvs");

        int icnt = mtClosPopupMapper.countAcmthslg(officeId, year, mth, lsDvs, vAccCodeHigh,
            accMgmtNbr1, accMgmtNbr2);

        Map<String, Object> slgData = new HashMap<>();
        slgData.put("officeId", officeId);
        slgData.put("year", year);
        slgData.put("mth", mth);
        slgData.put("dvs", lsDvs);
        slgData.put("accCode", vAccCodeHigh);
        slgData.put("accMgmtNbr1", accMgmtNbr1);
        slgData.put("accMgmtNbr2", accMgmtNbr2);
        slgData.put("unit", " ");
        slgData.put("drQty", drQty != null ? drQty : BigDecimal.ZERO);
        slgData.put("drAmt", drAmt != null ? drAmt : BigDecimal.ZERO);
        slgData.put("crQty", crQty != null ? crQty : BigDecimal.ZERO);
        slgData.put("crAmt", crAmt != null ? crAmt : BigDecimal.ZERO);
        slgData.put("orgId", orgId != null ? orgId : " ");
        slgData.put("userId", userId);
        slgData.put("programId", programId);
        slgData.put("terminalId", terminalId);

        if (icnt == 0) {
          mtClosPopupMapper.insertAcmthslg(slgData);
        } else {
          mtClosPopupMapper.updateAcmthslg(slgData);
        }
      }
    }
  }

  /**
   * P_ACCT_SUM_HIGH_GLG_NEW 프로시저를 Java로 변환
   */
  /**
   * P_ACCT_SUM_HIGH_GLG_NEW 프로시저를 Java로 변환
   */
  private void processAcctSumHighGlgNew(String rspnOfficeId, String officeId, String year,
      String mth, String dvs, String userId, String programId, String terminalId) {
    List<Map<String, Object>> cursorData = mtClosPopupMapper.selectAcmthglgForHigh(officeId, year,
        mth, dvs);

    for (Map<String, Object> row : cursorData) {
      String accCode = (String) row.get("accCode");
      Map<String, Object> highAccCodeMap = mtClosPopupMapper.selectHighAccCode(rspnOfficeId,
          accCode);

      if (highAccCodeMap == null) {
        continue;
      }

      String[] highAccCodes = new String[5];
      highAccCodes[0] = (String) highAccCodeMap.get("highAccCode1");
      highAccCodes[1] = (String) highAccCodeMap.get("highAccCode2");
      highAccCodes[2] = (String) highAccCodeMap.get("highAccCode3");
      highAccCodes[3] = (String) highAccCodeMap.get("highAccCode4");
      highAccCodes[4] = (String) highAccCodeMap.get("highAccCode5");

      for (int i = 0; i < 5; i++) {
        String vAccCodeHigh = highAccCodes[i];
        if (vAccCodeHigh == null || vAccCodeHigh.trim().length() <= 1
            || vAccCodeHigh.equals(accCode)) {
          continue;
        }

        BigDecimal drAmt = (BigDecimal) row.get("drAmt");
        BigDecimal crAmt = (BigDecimal) row.get("crAmt");
        BigDecimal drAmtCash = (BigDecimal) row.get("drAmtCash");
        BigDecimal crAmtCash = (BigDecimal) row.get("crAmtCash");
        BigDecimal drAmtOther = (BigDecimal) row.get("drAmtOther");
        BigDecimal crAmtOther = (BigDecimal) row.get("crAmtOther");
        String orgId = (String) row.get("orgId");
        String lsDvs = (String) row.get("dvs");

        int icnt = mtClosPopupMapper.countAcmthglg(officeId, year, mth, lsDvs, vAccCodeHigh);

        Map<String, Object> glgData = new HashMap<>();
        glgData.put("officeId", officeId);
        glgData.put("year", year);
        glgData.put("mth", mth);
        glgData.put("dvs", lsDvs);
        glgData.put("accCode", vAccCodeHigh);
        glgData.put("drAmt", drAmt != null ? drAmt : BigDecimal.ZERO);
        glgData.put("crAmt", crAmt != null ? crAmt : BigDecimal.ZERO);
        glgData.put("drAmtCash", drAmtCash != null ? drAmtCash : BigDecimal.ZERO);
        glgData.put("crAmtCash", crAmtCash != null ? crAmtCash : BigDecimal.ZERO);
        glgData.put("drAmtOther", drAmtOther != null ? drAmtOther : BigDecimal.ZERO);
        glgData.put("crAmtOther", crAmtOther != null ? crAmtOther : BigDecimal.ZERO);
        glgData.put("orgId", orgId != null ? orgId : " ");
        glgData.put("userId", userId);
        glgData.put("programId", programId);
        glgData.put("terminalId", terminalId);

        if (icnt == 0) {
          mtClosPopupMapper.insertAcmthglg(glgData);
        } else {
          mtClosPopupMapper.updateAcmthglg(glgData);
        }
      }
    }
  }

}

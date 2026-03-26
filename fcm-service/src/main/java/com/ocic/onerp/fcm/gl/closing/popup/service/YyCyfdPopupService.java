/*
 * 프로젝트 명  : ONERP
 * 파일 명     : YyCyfdPopupService.java (fcm-service)
 * 설명        : 연이월 팝업 서비스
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
import com.ocic.onerp.fcm.gl.closing.popup.dto.request.YyCyfdPopupSrchRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.YyCyfdPopupProcResponse;
import com.ocic.onerp.fcm.gl.closing.popup.mapper.YyCyfdPopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class YyCyfdPopupService {

  private final YyCyfdPopupMapper yyCyfdPopupMapper;
  private final ClosingPopupCommonService closingPopupCommonService;

  /**
   * 연이월 처리
   * 프로시저 P_ACCT_YEAR_MOVE_NEW를 Java로 변환하여 연이월 처리를 수행합니다.
   * 
   * @param request 연이월 처리 요청 파라미터
   * @return 처리 결과
   */
  @Transactional
  public YyCyfdPopupProcResponse processYyCyfd(YyCyfdPopupSrchRequest request) {
    YyCyfdPopupProcResponse response = new YyCyfdPopupProcResponse();

    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Request is null");
    }

    String rspnOfficeId = request.getAsRpsnOfficeId();
    String officeId = request.getAsOfficeId();
    String yearFr = request.getAsYearFr();
    String yearTo = request.getAsYearTo();
    String userId = request.getAsUserId();
    String programId = request.getAsProgramId();
    String terminalId = request.getAsTerminalId();

    log.info("연이월 서비스 시작: rspnOfficeId={}, officeId={}, yearFr={}, yearTo={}",
        rspnOfficeId, officeId, yearFr, yearTo);

    // 기간 선정
    Map<String, String> periodRange = yyCyfdPopupMapper.selectYearPeriodRange(officeId, yearFr);
    String yearFrF = periodRange != null ? periodRange.get("YEAR_FR_F") : null;
    String yearFrT = periodRange != null ? periodRange.get("YEAR_FR_T") : null;

    // 당기순이익(손실), 전기이월미처분이익잉여금 계정 코드 조회
    Map<String, String> autoAccCodes = yyCyfdPopupMapper.selectAutoAccCode(rspnOfficeId, "NETPROFIT", "UNDIVPROFIT");
    String jabonCde = autoAccCodes != null ? autoAccCodes.get("CODE1") : "3150605";
    String jabonCdeMi = autoAccCodes != null ? autoAccCodes.get("CODE2") : "3150601";
    String profitAccCode = "4810101"; // 당기순손익계정

    // 기존 데이터 삭제 (yearTo년도 00월도)
    yyCyfdPopupMapper.deleteAcmthslgByYearMove(officeId, yearTo);

    // 계정 개수 조회
    List<Map<String, Object>> accountList = yyCyfdPopupMapper.selectAccountCodeList(rspnOfficeId);
    int liAccCnt = accountList != null ? accountList.size() : 0;

    // DVS 목록 조회 및 루프
    List<String> dvsList = yyCyfdPopupMapper.selectDvsList(officeId);

    for (String dvs : dvsList) {
      int liCurCnt = 0;

      // 계정별 루프
      for (Map<String, Object> cc1 : accountList) {
        liCurCnt++;
        int liFind = 0;

        String accCode = (String) cc1.get("accCode");
        String accName = (String) cc1.get("accName");
        String accMgmtLvl = (String) cc1.get("accMgmtLvl");
        String tbBlncOutVndr = (String) cc1.get("tbBlncOutVndr");

        // acmthglg 존재 여부 확인
        liFind = yyCyfdPopupMapper.countAcmthglgByYear(officeId, yearFr, dvs, accCode);

        // tbBlncOutVndr 처리
        if (tbBlncOutVndr == null || (!"1".equals(tbBlncOutVndr) && !"2".equals(tbBlncOutVndr))) {
          tbBlncOutVndr = "1";
        }

        if (liFind > 0) {
          // 계정별 INSERT (관리레벨별 분기)
          if ("0".equals(accMgmtLvl) || " ".equals(accMgmtLvl)) {
            processYearMoveSlgLevel0(officeId, yearFr, yearTo, dvs, accCode, tbBlncOutVndr,
                userId, programId, terminalId);
          } else if ("1".equals(accMgmtLvl)) {
            processYearMoveSlgLevel1(officeId, yearFr, yearTo, dvs, accCode, tbBlncOutVndr,
                userId, programId, terminalId);
          } else if ("2".equals(accMgmtLvl)) {
            processYearMoveSlgLevel2(officeId, yearFr, yearTo, dvs, accCode, tbBlncOutVndr,
                userId, programId, terminalId);
          } else if ("3".equals(accMgmtLvl)) {
            processYearMoveSlgLevel3(officeId, yearFr, yearTo, dvs, accCode, tbBlncOutVndr,
                userId, programId, terminalId);
          }
        }
      }

      // 차기이월미처분이익잉여금 생성
      processUndivProfitRetainedEarnings(rspnOfficeId, officeId, yearFr, yearTo,
          dvs, jabonCde, jabonCdeMi, userId, programId, terminalId);

      // 차변=대변=0인 자료 삭제
      yyCyfdPopupMapper.deleteAcmthslgZeroAmount(officeId, yearTo, dvs);

      // 상위계정 SUM
      processAcctYearMoveGlg(officeId, rspnOfficeId, yearTo, dvs, userId, programId, terminalId);

      // p_acct_mth_slg2 호출 (공통 메서드 사용)
      String result = closingPopupCommonService.processAcctMthSlg2(rspnOfficeId, officeId, yearTo + "00", yearTo + "00",
          dvs,
          userId, programId, terminalId);
      if (!"OK".equals(result)) {
        throw new OnerpBizException(result);
      }
    }

    response.setPResult("OK");
    log.info("연이월 서비스 완료: officeId={}", officeId);

    return response;
  }

  /**
   * 계정 관리 레벨 0 처리
   */
  private void processYearMoveSlgLevel0(String officeId, String yearFr, String yearTo, String dvs,
      String accCode, String tbBlncOutVndr, String userId, String programId, String terminalId) {
    List<Map<String, Object>> dataList = yyCyfdPopupMapper.selectAcmthslgForYearMove(
        officeId, yearFr, yearTo, dvs, accCode, "0");

    for (Map<String, Object> row : dataList) {
      Map<String, Object> slgData = new HashMap<>();
      slgData.put("officeId", officeId);
      slgData.put("year", yearTo);
      slgData.put("mth", "00");
      slgData.put("dvs", dvs);
      slgData.put("accCode", accCode);
      slgData.put("accMgmtNbr1", " ");
      slgData.put("accMgmtNbr2", " ");
      slgData.put("unit", " ");
      slgData.put("drQty", row.get("drQty") != null ? row.get("drQty") : BigDecimal.ZERO);
      slgData.put("drAmt", row.get("drAmt") != null ? row.get("drAmt") : BigDecimal.ZERO);
      slgData.put("crQty", row.get("crQty") != null ? row.get("crQty") : BigDecimal.ZERO);
      slgData.put("crAmt", row.get("crAmt") != null ? row.get("crAmt") : BigDecimal.ZERO);
      slgData.put("orgId", dvs);
      slgData.put("userId", userId);
      slgData.put("programId", programId);
      slgData.put("terminalId", terminalId);
      yyCyfdPopupMapper.insertAcmthslgForYearMove(slgData);
    }
  }

  /**
   * 계정 관리 레벨 1 처리
   */
  private void processYearMoveSlgLevel1(String officeId, String yearFr, String yearTo, String dvs,
      String accCode, String tbBlncOutVndr, String userId, String programId, String terminalId) {
    List<Map<String, Object>> dataList = yyCyfdPopupMapper.selectAcmthslgForYearMove(
        officeId, yearFr, yearTo, dvs, accCode, "1");

    for (Map<String, Object> row : dataList) {
      Map<String, Object> slgData = new HashMap<>();
      slgData.put("officeId", officeId);
      slgData.put("year", yearTo);
      slgData.put("mth", "00");
      slgData.put("dvs", dvs);
      slgData.put("accCode", accCode);
      slgData.put("accMgmtNbr1", row.get("accMgmtNbr1"));
      slgData.put("accMgmtNbr2", " ");
      slgData.put("unit", " ");
      slgData.put("drQty", row.get("drQty") != null ? row.get("drQty") : BigDecimal.ZERO);
      slgData.put("drAmt", row.get("drAmt") != null ? row.get("drAmt") : BigDecimal.ZERO);
      slgData.put("crQty", row.get("crQty") != null ? row.get("crQty") : BigDecimal.ZERO);
      slgData.put("crAmt", row.get("crAmt") != null ? row.get("crAmt") : BigDecimal.ZERO);
      slgData.put("orgId", dvs);
      slgData.put("userId", userId);
      slgData.put("programId", programId);
      slgData.put("terminalId", terminalId);
      yyCyfdPopupMapper.insertAcmthslgForYearMove(slgData);
    }
  }

  /**
   * 계정 관리 레벨 2 처리
   */
  private void processYearMoveSlgLevel2(String officeId, String yearFr, String yearTo, String dvs,
      String accCode, String tbBlncOutVndr, String userId, String programId, String terminalId) {
    List<Map<String, Object>> dataList = yyCyfdPopupMapper.selectAcmthslgForYearMove(
        officeId, yearFr, yearTo, dvs, accCode, "2");

    for (Map<String, Object> row : dataList) {
      Map<String, Object> slgData = new HashMap<>();
      slgData.put("officeId", officeId);
      slgData.put("year", yearTo);
      slgData.put("mth", "00");
      slgData.put("dvs", dvs);
      slgData.put("accCode", accCode);
      slgData.put("accMgmtNbr1", row.get("accMgmtNbr1"));
      slgData.put("accMgmtNbr2", row.get("accMgmtNbr2"));
      slgData.put("unit", " ");
      slgData.put("drQty", row.get("drQty") != null ? row.get("drQty") : BigDecimal.ZERO);
      slgData.put("drAmt", row.get("drAmt") != null ? row.get("drAmt") : BigDecimal.ZERO);
      slgData.put("crQty", row.get("crQty") != null ? row.get("crQty") : BigDecimal.ZERO);
      slgData.put("crAmt", row.get("crAmt") != null ? row.get("crAmt") : BigDecimal.ZERO);
      slgData.put("orgId", dvs);
      slgData.put("userId", userId);
      slgData.put("programId", programId);
      slgData.put("terminalId", terminalId);
      yyCyfdPopupMapper.insertAcmthslgForYearMove(slgData);
    }
  }

  /**
   * 계정 관리 레벨 3 처리
   */
  private void processYearMoveSlgLevel3(String officeId, String yearFr, String yearTo, String dvs,
      String accCode, String tbBlncOutVndr, String userId, String programId, String terminalId) {
    List<Map<String, Object>> dataList = yyCyfdPopupMapper.selectAcmthslgForYearMove(
        officeId, yearFr, yearTo, dvs, accCode, "3");

    for (Map<String, Object> row : dataList) {
      Map<String, Object> slgData = new HashMap<>();
      slgData.put("officeId", officeId);
      slgData.put("year", yearTo);
      slgData.put("mth", "00");
      slgData.put("dvs", dvs);
      slgData.put("accCode", accCode);
      slgData.put("accMgmtNbr1", " ");
      slgData.put("accMgmtNbr2", row.get("accMgmtNbr2"));
      slgData.put("unit", " ");
      slgData.put("drQty", row.get("drQty") != null ? row.get("drQty") : BigDecimal.ZERO);
      slgData.put("drAmt", row.get("drAmt") != null ? row.get("drAmt") : BigDecimal.ZERO);
      slgData.put("crQty", row.get("crQty") != null ? row.get("crQty") : BigDecimal.ZERO);
      slgData.put("crAmt", row.get("crAmt") != null ? row.get("crAmt") : BigDecimal.ZERO);
      slgData.put("orgId", dvs);
      slgData.put("userId", userId);
      slgData.put("programId", programId);
      slgData.put("terminalId", terminalId);
      yyCyfdPopupMapper.insertAcmthslgForYearMove(slgData);
    }
  }

  /**
   * 전기이월미처분이익잉여금 처리
   */
  /**
   * 전기이월미처분이익잉여금 처리
   */
  private void processUndivProfitRetainedEarnings(String rspnOfficeId, String officeId,
      String yearFr, String yearTo, String dvs, String jabonCde, String jabonCdeMi,
      String userId, String programId, String terminalId) {
    // 전기이월미처분이익잉여금 존재 여부 확인
    int vExists = yyCyfdPopupMapper.countUndivProfitRetainedEarnings(officeId, yearTo, dvs, jabonCdeMi);

    if (vExists == 0) {
      Map<String, Object> data = new HashMap<>();
      data.put("officeId", officeId);
      data.put("year", yearTo);
      data.put("mth", "00");
      data.put("dvs", dvs);
      data.put("accCode", jabonCdeMi);
      data.put("accMgmtNbr1", " ");
      data.put("accMgmtNbr2", " ");
      data.put("unit", " ");
      data.put("drQty", BigDecimal.ZERO);
      data.put("drAmt", BigDecimal.ZERO);
      data.put("crQty", BigDecimal.ZERO);
      data.put("crAmt", BigDecimal.ZERO);
      data.put("orgId", dvs);
      data.put("userId", userId);
      data.put("programId", programId);
      data.put("terminalId", terminalId);
      yyCyfdPopupMapper.insertUndivProfitRetainedEarnings(data);
    }

    // 기본일자 조회
    String basicDate = yyCyfdPopupMapper.selectBasicDate(rspnOfficeId, officeId);
    String basicMth = basicDate != null && basicDate.length() >= 6 ? basicDate.substring(4, 6) : "00";

    BigDecimal vDrAmtPre = BigDecimal.ZERO;
    BigDecimal vCrAmtPre = BigDecimal.ZERO;

    // 전년도 기초월도의 전기이월금액 가져오기
    if (yearFr.equals(basicDate != null && basicDate.length() >= 4 ? basicDate.substring(0, 4) : "")) {
      Map<String, Object> prevAmount = yyCyfdPopupMapper.selectPrevYearCarryAmount(
          officeId, yearFr, basicMth, dvs, jabonCdeMi);
      if (prevAmount != null) {
        vDrAmtPre = (BigDecimal) prevAmount.getOrDefault("drAmtPre", BigDecimal.ZERO);
        vCrAmtPre = (BigDecimal) prevAmount.getOrDefault("crAmtPre", BigDecimal.ZERO);
      }
    } else {
      Map<String, Object> prevAmount = yyCyfdPopupMapper.selectPrevYearCarryAmount(
          officeId, yearFr, "00", dvs, jabonCdeMi);
      if (prevAmount != null) {
        vDrAmtPre = (BigDecimal) prevAmount.getOrDefault("drAmtPre", BigDecimal.ZERO);
        vCrAmtPre = (BigDecimal) prevAmount.getOrDefault("crAmtPre", BigDecimal.ZERO);
      }
    }

    // 당기순이익(손실) 조회
    BigDecimal profitLoss = yyCyfdPopupMapper.selectGainLoss(rspnOfficeId, officeId, dvs,
        yearFr + "00", yearFr + "12", "KRW");
    if (profitLoss == null) {
      profitLoss = BigDecimal.ZERO;
    }

    // UPDATE
    Map<String, Object> updateData = new HashMap<>();
    updateData.put("officeId", officeId);
    updateData.put("year", yearTo);
    updateData.put("mth", "00");
    updateData.put("dvs", dvs);
    updateData.put("accCode", jabonCdeMi);
    updateData.put("drAmtPre", vDrAmtPre);
    updateData.put("profitLoss", profitLoss);
    updateData.put("userId", userId);
    yyCyfdPopupMapper.updateUndivProfitRetainedEarnings(updateData);
  }

  /**
   * P_ACCT_YEAR_MOVE_GLG 프로시저를 Java로 변환
   */
  /**
   * P_ACCT_YEAR_MOVE_GLG 프로시저를 Java로 변환
   */
  private void processAcctYearMoveGlg(String officeId, String rspnOfficeId, String year,
      String dvs, String userId, String programId, String terminalId) {
    // acmthslg UPDATE (활성계정이 아닌 계정의 금액을 0으로 설정)
    yyCyfdPopupMapper.updateAcmthslgZeroForInactiveAcc(officeId, year, dvs, rspnOfficeId, year);

    // acmthglg DELETE
    yyCyfdPopupMapper.deleteAcmthglgByYearMove(officeId, year, dvs);

    // acmthglg INSERT (집계 데이터)
    yyCyfdPopupMapper.insertAcmthglgFromSlg(officeId, year, dvs, rspnOfficeId, userId, programId, terminalId);

    // acmthslg에서 계정별 데이터 조회
    List<Map<String, Object>> cursorData = yyCyfdPopupMapper.selectAcmthslgForGlg(officeId, year, dvs, rspnOfficeId);

    for (Map<String, Object> cc1 : cursorData) {
      String accCode = (String) cc1.get("accCode");

      // 상위 계정 코드 조회
      Map<String, String> highCodes = yyCyfdPopupMapper.selectHighAccCodes(rspnOfficeId, accCode);
      if (highCodes == null) {
        continue;
      }

      String[] highAccCodes = new String[5];
      highAccCodes[0] = highCodes.get("highAccCode1");
      highAccCodes[1] = highCodes.get("highAccCode2");
      highAccCodes[2] = highCodes.get("highAccCode3");
      highAccCodes[3] = highCodes.get("highAccCode4");
      highAccCodes[4] = highCodes.get("highAccCode5");

      // 5단계 상위 계정 처리
      for (int i = 0; i < 5; i++) {
        String lsHigh = highAccCodes[i];
        if (lsHigh == null || lsHigh.trim().length() <= 1 || lsHigh.equals(accCode)) {
          continue;
        }

        String mgmtNbr1 = (String) cc1.get("mgmtNbr1");
        String mgmtNbr2 = (String) cc1.get("mgmtNbr2");
        String unit = (String) cc1.get("unit");
        BigDecimal drAmt = (BigDecimal) cc1.get("drAmt");
        BigDecimal crAmt = (BigDecimal) cc1.get("crAmt");
        BigDecimal drQty = (BigDecimal) cc1.get("drQty");
        BigDecimal crQty = (BigDecimal) cc1.get("crQty");

        // acmthslg 처리
        int llCount = yyCyfdPopupMapper.countAcmthslgForHigh(officeId, year, "00", dvs, lsHigh,
            mgmtNbr1, mgmtNbr2, unit);

        Map<String, Object> slgData = new HashMap<>();
        slgData.put("officeId", officeId);
        slgData.put("year", year);
        slgData.put("mth", "00");
        slgData.put("dvs", dvs);
        slgData.put("accCode", lsHigh);
        slgData.put("accMgmtNbr1", mgmtNbr1);
        slgData.put("accMgmtNbr2", mgmtNbr2);
        slgData.put("unit", unit);
        slgData.put("drQty", drQty != null ? drQty : BigDecimal.ZERO);
        slgData.put("drAmt", drAmt != null ? drAmt : BigDecimal.ZERO);
        slgData.put("crQty", crQty != null ? crQty : BigDecimal.ZERO);
        slgData.put("crAmt", crAmt != null ? crAmt : BigDecimal.ZERO);
        slgData.put("orgId", dvs);
        slgData.put("userId", userId);
        slgData.put("programId", programId);
        slgData.put("terminalId", terminalId);

        if (llCount == 0) {
          yyCyfdPopupMapper.insertAcmthslgForHigh(slgData);
        } else {
          yyCyfdPopupMapper.updateAcmthslgForHigh(slgData);
        }

        // acmthglg 처리
        llCount = yyCyfdPopupMapper.countAcmthglgForHigh(officeId, year, "00", dvs, lsHigh);

        Map<String, Object> glgData = new HashMap<>();
        glgData.put("officeId", officeId);
        glgData.put("year", year);
        glgData.put("mth", "00");
        glgData.put("dvs", dvs);
        glgData.put("accCode", lsHigh);
        glgData.put("drAmt", drAmt != null ? drAmt : BigDecimal.ZERO);
        glgData.put("crAmt", crAmt != null ? crAmt : BigDecimal.ZERO);
        glgData.put("drAmtCash", BigDecimal.ZERO);
        glgData.put("crAmtCash", BigDecimal.ZERO);
        glgData.put("drAmtOther", drAmt != null ? drAmt : BigDecimal.ZERO);
        glgData.put("crAmtOther", crAmt != null ? crAmt : BigDecimal.ZERO);
        glgData.put("orgId", dvs);
        glgData.put("userId", userId);
        glgData.put("programId", programId);
        glgData.put("terminalId", terminalId);

        if (llCount == 0) {
          yyCyfdPopupMapper.insertAcmthglgForHigh(glgData);
        } else {
          yyCyfdPopupMapper.updateAcmthglgForHigh(glgData);
        }
      }
    }
  }

}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : YyCyfdPopupMapper.java (fcm-service)
 * 설명        : 연이월 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.fcm.gl.closing.popup.dto.request.YyCyfdPopupSrchRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.YyCyfdPopupProcResponse;

@Mapper
public interface YyCyfdPopupMapper {

  /**
   * 연이월 처리 (프로시저 호출용 - 호환성 유지)
   * 프로시저 P_ACCT_YEAR_MOVE_NEW를 호출하는 쿼리
   * 
   * @param request 연이월 처리 요청 파라미터
   * @return 처리 결과
   */
  YyCyfdPopupProcResponse processYyCyfd(@Param("request") YyCyfdPopupSrchRequest request);

  // ==================== P_ACCT_YEAR_MOVE_NEW 관련 메서드 ====================
  
  /**
   * 기간 선정 (최소/최대 실제연월 조회)
   */
  Map<String, String> selectYearPeriodRange(@Param("officeId") String officeId, 
      @Param("yearFr") String yearFr);

  /**
   * 자동계정코드 조회 (당기순이익/미처분이익잉여금)
   */
  Map<String, String> selectAutoAccCode(@Param("rspnOfficeId") String rspnOfficeId, 
      @Param("codeType1") String codeType1, @Param("codeType2") String codeType2);

  /**
   * DVS 목록 조회
   */
  List<String> selectDvsList(@Param("officeId") String officeId);

  /**
   * 계정 코드 목록 조회 (cur1 커서)
   */
  List<Map<String, Object>> selectAccountCodeList(@Param("rspnOfficeId") String rspnOfficeId);

  /**
   * acmthglg 존재 여부 확인
   */
  int countAcmthglgByYear(@Param("officeId") String officeId, @Param("year") String year, 
      @Param("dvs") String dvs, @Param("accCode") String accCode);

  /**
   * acmthslg 삭제 (연이월 대상년도 00월도 데이터 삭제)
   */
  void deleteAcmthslgByYearMove(@Param("officeId") String officeId, @Param("year") String year);

  /**
   * acmthslg 데이터 조회 (연이월용 - 관리레벨별)
   */
  List<Map<String, Object>> selectAcmthslgForYearMove(@Param("officeId") String officeId, 
      @Param("yearFr") String yearFr, @Param("yearTo") String yearTo, @Param("dvs") String dvs,
      @Param("accCode") String accCode, @Param("accMgmtLvl") String accMgmtLvl);

  /**
   * acmthslg INSERT (연이월용)
   */
  void insertAcmthslgForYearMove(@Param("data") Map<String, Object> data);

  /**
   * 전기이월미처분이익잉여금 존재 여부 확인
   */
  int countUndivProfitRetainedEarnings(@Param("officeId") String officeId, 
      @Param("year") String year, @Param("dvs") String dvs, @Param("accCode") String accCode);

  /**
   * 전기이월미처분이익잉여금 INSERT
   */
  void insertUndivProfitRetainedEarnings(@Param("data") Map<String, Object> data);

  /**
   * 기본일자 조회
   */
  String selectBasicDate(@Param("rspnOfficeId") String rspnOfficeId, @Param("officeId") String officeId);

  /**
   * 전기이월금액 조회
   */
  Map<String, Object> selectPrevYearCarryAmount(@Param("officeId") String officeId, 
      @Param("yearFr") String yearFr, @Param("basicMth") String basicMth, 
      @Param("dvs") String dvs, @Param("accCode") String accCode);

  /**
   * 당기순이익(손실) 조회
   */
  BigDecimal selectGainLoss(@Param("rspnOfficeId") String rspnOfficeId, @Param("officeId") String officeId,
      @Param("dvs") String dvs, @Param("yearFrStart") String yearFrStart, 
      @Param("yearFrEnd") String yearFrEnd, @Param("currency") String currency);

  /**
   * 전기이월미처분이익잉여금 UPDATE
   */
  void updateUndivProfitRetainedEarnings(@Param("data") Map<String, Object> data);

  /**
   * 차변=대변=0인 자료 삭제
   */
  void deleteAcmthslgZeroAmount(@Param("officeId") String officeId, @Param("year") String year, 
      @Param("dvs") String dvs);

  // ==================== P_ACCT_YEAR_MOVE_GLG 관련 메서드 ====================
  
  /**
   * acmthslg에서 계정별 데이터 조회 (GLG 집계용)
   */
  List<Map<String, Object>> selectAcmthslgForGlg(@Param("officeId") String officeId, 
      @Param("year") String year, @Param("dvs") String dvs, @Param("rspnOfficeId") String rspnOfficeId);

  /**
   * acmthslg UPDATE (활성계정이 아닌 계정의 금액을 0으로 설정)
   */
  void updateAcmthslgZeroForInactiveAcc(@Param("officeId") String officeId, @Param("year") String year, 
      @Param("dvs") String dvs, @Param("rspnOfficeId") String rspnOfficeId, @Param("year") String yearParam);

  /**
   * acmthglg DELETE (연이월용)
   */
  void deleteAcmthglgByYearMove(@Param("officeId") String officeId, @Param("year") String year, 
      @Param("dvs") String dvs);

  /**
   * acmthglg INSERT (집계 데이터)
   */
  void insertAcmthglgFromSlg(@Param("officeId") String officeId, @Param("year") String year, 
      @Param("dvs") String dvs, @Param("rspnOfficeId") String rspnOfficeId, 
      @Param("userId") String userId, @Param("programId") String programId, 
      @Param("terminalId") String terminalId);

  /**
   * 상위 계정 코드 조회 (5단계)
   */
  Map<String, String> selectHighAccCodes(@Param("rspnOfficeId") String rspnOfficeId, 
      @Param("accCode") String accCode);

  /**
   * acmthslg 존재 여부 확인 (상위 계정용)
   */
  int countAcmthslgForHigh(@Param("officeId") String officeId, @Param("year") String year, 
      @Param("mth") String mth, @Param("dvs") String dvs, @Param("accCode") String accCode,
      @Param("accMgmtNbr1") String accMgmtNbr1, @Param("accMgmtNbr2") String accMgmtNbr2, 
      @Param("unit") String unit);

  /**
   * acmthslg INSERT (상위 계정용)
   */
  void insertAcmthslgForHigh(@Param("data") Map<String, Object> data);

  /**
   * acmthslg UPDATE (상위 계정용)
   */
  void updateAcmthslgForHigh(@Param("data") Map<String, Object> data);

  /**
   * acmthglg 존재 여부 확인 (상위 계정용)
   */
  int countAcmthglgForHigh(@Param("officeId") String officeId, @Param("year") String year, 
      @Param("mth") String mth, @Param("dvs") String dvs, @Param("accCode") String accCode);

  /**
   * acmthglg INSERT (상위 계정용)
   */
  void insertAcmthglgForHigh(@Param("data") Map<String, Object> data);

  /**
   * acmthglg UPDATE (상위 계정용)
   */
  void updateAcmthglgForHigh(@Param("data") Map<String, Object> data);
}


/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtClosPopupMapper.java (fcm-service)
 * 설명        : 월마감 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.fcm.gl.closing.popup.dto.request.MtClosPopupSrchRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.MtClosPopupMTListResponse;

@Mapper
public interface MtClosPopupMapper {

  /**
   * 월마감 팝업 월 목록 조회
   * 
   * @param request 검색 조건
   * @return 월 목록
   */
  List<MtClosPopupMTListResponse> selectMtClosPopupMTList(
      @Param("request") MtClosPopupSrchRequest request);

  /**
   * 월마감 GLG 삭제
   */
  void deleteAcmthglg(@Param("officeId") String officeId, @Param("realYmF") String realYmF,
      @Param("realYmT") String realYmT, @Param("dvs") String dvs);

  /**
   * 월마감 SLG 삭제
   */
  void deleteAcmthslg(@Param("officeId") String officeId, @Param("realYmF") String realYmF,
      @Param("realYmT") String realYmT, @Param("dvs") String dvs);

  /**
   * 월마감 SLG/GLG 데이터 조회 (P_ACCT_MTH_SLG_GLG_NEW용)
   */
  List<Map<String, Object>> selectAcmthSlgGlgData(@Param("officeId") String officeId,
      @Param("year") String year, @Param("mth") String mth, @Param("dvs") String dvs);

  /**
   * 월마감 SLG 존재 여부 확인
   */
  int countAcmthslg(@Param("officeId") String officeId, @Param("year") String year,
      @Param("mth") String mth, @Param("dvs") String dvs, @Param("accCode") String accCode,
      @Param("accMgmtNbr1") String accMgmtNbr1, @Param("accMgmtNbr2") String accMgmtNbr2);

  /**
   * 월마감 SLG 삽입
   */
  void insertAcmthslg(@Param("data") Map<String, Object> data);

  /**
   * 월마감 SLG 업데이트
   */
  void updateAcmthslg(@Param("data") Map<String, Object> data);

  /**
   * 월마감 GLG 존재 여부 확인
   */
  int countAcmthglg(@Param("officeId") String officeId, @Param("year") String year,
      @Param("mth") String mth, @Param("dvs") String dvs, @Param("accCode") String accCode);

  /**
   * 월마감 GLG 삽입
   */
  void insertAcmthglg(@Param("data") Map<String, Object> data);

  /**
   * 월마감 GLG 업데이트
   */
  void updateAcmthglg(@Param("data") Map<String, Object> data);

  /**
   * 월마감 SLG 상위 계정 코드 조회 (P_ACCT_SUM_HIGH_SLG_NEW용)
   */
  List<Map<String, Object>> selectAcmthslgForHigh(@Param("officeId") String officeId,
      @Param("year") String year, @Param("mth") String mth, @Param("dvs") String dvs);

  /**
   * 계정 상위 코드 조회
   */
  Map<String, Object> selectHighAccCode(@Param("rspnOfficeId") String rspnOfficeId,
      @Param("accCode") String accCode);

  /**
   * 월마감 GLG 상위 계정 코드 조회 (P_ACCT_SUM_HIGH_GLG_NEW용)
   */
  List<Map<String, Object>> selectAcmthglgForHigh(@Param("officeId") String officeId,
      @Param("year") String year, @Param("mth") String mth, @Param("dvs") String dvs);
}


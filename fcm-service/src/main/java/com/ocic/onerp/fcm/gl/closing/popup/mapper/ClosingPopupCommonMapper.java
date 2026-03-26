/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosingPopupCommonMapper.java (fcm-service)
 * 설명        : 마감 팝업 공통 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ClosingPopupCommonMapper {

  /**
   * 기간번호 조회
   * P_ACCT_MTH_SLG2 프로시저에서 사용하는 period_num 조회
   * 
   * @param rspnOfficeId 대표사업장 ID
   * @param realYmF 실제연월 시작 (YYYYMM 형식)
   * @return 기간번호 (period_num)
   */
  Integer selectPeriodNum(@Param("rspnOfficeId") String rspnOfficeId, @Param("realYmF") String realYmF);

  /**
   * acmthslg2 삭제
   * P_ACCT_MTH_SLG2 프로시저에서 사용하는 기존 데이터 삭제
   * 
   * @param officeId 사업장 ID
   * @param realYmF 실제연월 시작 (YYYYMM 형식)
   * @param realYmT 실제연월 종료 (YYYYMM 형식)
   * @param dvs DVS (부서 구분)
   */
  void deleteAcmthslg2(@Param("officeId") String officeId, @Param("realYmF") String realYmF, 
      @Param("realYmT") String realYmT, @Param("dvs") String dvs);

  /**
   * acmthslg2 삽입 (초기월도 - period_num = 0)
   * P_ACCT_MTH_SLG2 프로시저에서 사용하는 초기월도 데이터 삽입
   * 
   * @param officeId 사업장 ID
   * @param realYmF 실제연월 시작 (YYYYMM 형식)
   * @param dvs DVS (부서 구분)
   * @param userId 사용자 ID
   * @param programId 프로그램 ID
   * @param terminalId 터미널 ID
   */
  void insertAcmthslg2Period0(@Param("officeId") String officeId, @Param("realYmF") String realYmF, 
      @Param("dvs") String dvs, @Param("userId") String userId, @Param("programId") String programId, 
      @Param("terminalId") String terminalId);

  /**
   * acmthslg2 삽입 (일반월도)
   * P_ACCT_MTH_SLG2 프로시저에서 사용하는 일반월도 데이터 삽입
   * 
   * @param officeId 사업장 ID
   * @param realYmF 실제연월 시작 (YYYYMM 형식)
   * @param realYmT 실제연월 종료 (YYYYMM 형식)
   * @param dvs DVS (부서 구분)
   * @param userId 사용자 ID
   * @param programId 프로그램 ID
   * @param terminalId 터미널 ID
   */
  void insertAcmthslg2Normal(@Param("officeId") String officeId, @Param("realYmF") String realYmF, 
      @Param("realYmT") String realYmT, @Param("dvs") String dvs, @Param("userId") String userId, 
      @Param("programId") String programId, @Param("terminalId") String terminalId);
}


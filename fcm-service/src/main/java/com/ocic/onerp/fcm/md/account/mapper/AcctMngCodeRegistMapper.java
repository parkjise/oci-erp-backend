/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeRegistMapper.java (fcm-service)
 * 설명        : 회계관리코드 등록 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.mapper;

import com.ocic.onerp.fcm.md.account.dto.request.AcctMngCodeSaveData;
import com.ocic.onerp.fcm.md.account.dto.request.AcctMngCodeSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeDetailResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeMgmtDivCodeListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AcctMngCodeRegistMapper {
  
  /**
   * 회계관리코드 등록 관리구분 목록 조회
   * 
   * @param request 조회 요청
   * @return 관리구분 목록
   */
  List<AcctMngCodeMgmtDivCodeListResponse> selectMgmtDivCodeList(AcctMngCodeSrchRequest request);
  
  /**
   * 회계관리코드 등록 목록 조회
   * 
   * @param request 조회 요청
   * @return 회계관리코드 등록 목록
   */
  List<AcctMngCodeListResponse> selectAcctMngCodeList(AcctMngCodeSrchRequest request);
  
  /**
   * 회계관리코드 등록 추가
   * 
   * @param data 회계관리코드 등록 데이터
   */
  void createAcctMngCode(AcctMngCodeSaveData data);
  
  /**
   * 회계관리코드 등록 수정
   * 
   * @param data 회계관리코드 등록 데이터
   */
  void updateAcctMngCode(AcctMngCodeSaveData data);
  
  /**
   * 회계관리코드 등록 삭제
   * 
   * @param data 회계관리코드 등록 데이터
   */
  void deleteAcctMngCode(AcctMngCodeSaveData data);

  /**
   * 회계관리코드 단일 조회
   *
   * @param request 조회 요청
   * @return 회계관리코드 단일 항목
   */
  AcctMngCodeDetailResponse selectAcctMngCodeDetail(AcctMngCodeSrchRequest request);

  /**
   * 트리거 APPS.ONERP_CODES_GL_TRG 용 ACCT.CMETC 존재 여부 확인
   *
   * @param acctMngCode 생성/수정된 회계관리코드
   * @return 해당하는 ACCT.CMETC 갯수 (0: 없음 or 1: 존재)
   */
  Integer selectCountAcctCmetc(AcctMngCodeDetailResponse acctMngCode);

  /**
   * 트리거 APPS.ONERP_CODES_GL_TRG 용 ACCT.CMETC INSERT
   *
   * @param acctMngCode 생성/수정된 회계관리코드
   */
  void insertAcctCmetc(AcctMngCodeDetailResponse acctMngCode);

  /**
   * 트리거 APPS.ONERP_CODES_GL_TRG 용 ACCT.CMETC UPDATE
   *
   * @param acctMngCode 생성/수정된 회계관리코드
   */
  void updateAcctCmetc(AcctMngCodeDetailResponse acctMngCode);

  /**
   * 트리거 APPS.ONERP_CODES_GL_TRG 용 ACCT.CMETC DELETE
   *
   * @param acctMngCode 삭제된 회계관리코드
   */
  void deleteAcctCmetc(AcctMngCodeDetailResponse acctMngCode);
}

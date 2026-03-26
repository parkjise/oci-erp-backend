/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCodeRegistMapper.java (fcm-service)
 * 설명        : 계정코드 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
 * - 2026.01.21 : Refactoring (AcntCode -> AcctCodeRegist)
 */
package com.ocic.onerp.fcm.md.account.mapper;

import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSaveData;
import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AcctCodeRegistHighResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctCodeRegistListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface AcctCodeRegistMapper {

  /**
   * <pre>
   * 1. MethodName : selectAcctCodeRegistList
   * 2. Description: 계정코드 등록 메인 목록을 조회합니다.
   * </pre>
   *
   * @param request 검색 요청 DTO
   * @return 계정코드 목록
   */
  List<AcctCodeRegistListResponse> selectAcctCodeRegistList(AcctCodeRegistSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : selectAcctCodeRegistHigh
   * 2. Description: 상위 계정 정보를 조회합니다.
   * </pre>
   *
   * @param request 검색 요청 DTO
   * @return 특정 계정의 속성 중 상위 계정 정보 일부
   */
  AcctCodeRegistHighResponse selectAcctCodeRegistHigh(AcctCodeRegistSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : insertAcctCodeRegist
   * 2. Description: 계정 정보를 생성합니다.
   * </pre>
   *
   * @param header 헤더 정보
   */
  void insertAcctCodeRegist(AcctCodeRegistSaveData header);

  /**
   * <pre>
   * 1. MethodName : updateAcctCodeRegist
   * 2. Description: 계정 정보를 수정합니다.
   * </pre>
   *
   * @param header 헤더 정보
   */
  void updateAcctCodeRegist(AcctCodeRegistSaveData header);

  /**
   * <pre>
   * 1. MethodName : deleteAcctCodeRegist
   * 2. Description: 계정 정보를 삭제합니다.
   * </pre>
   *
   * @param header 헤더 정보
   */
  void deleteAcctCodeRegist(AcctCodeRegistSaveData header);

}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistMapper.java (fcm-service)
 * 설명        : 회계기간 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.AcctPdRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.AcctPdRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistInitResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface AcctPdRegistMapper {
  
  /**
   * <pre>
   * 1. MethodName : selectAcctPdRegistInit
   * 2. Description: 회계기간 등록 초기화 정보를 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 초기화 정보
   */
  AcctPdRegistInitResponse selectAcctPdRegistInit(AcctPdRegistSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : selectAcctPdRegistList
   * 2. Description: 회계기간 등록 메인 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 회계기간 목록
   */
  List<AcctPdRegistListResponse> selectAcctPdRegistList(AcctPdRegistSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : insertAcctPdRegist
   * 2. Description: 회계기간 등록 메인을 등록합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void insertAcctPdRegist(AcctPdRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : updateAcctPdRegist
   * 2. Description: 회계기간 등록 메인을 수정합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void updateAcctPdRegist(AcctPdRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : deleteAcctPdRegist
   * 2. Description: 회계기간 등록 메인을 삭제합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void deleteAcctPdRegist(AcctPdRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : deleteAcctPdRegistNextYear
   * 2. Description: 회계기간 등록 다음연도를 삭제합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   */
  void deleteAcctPdRegistNextYear(AcctPdRegistSrchRequest searchRequest);
}

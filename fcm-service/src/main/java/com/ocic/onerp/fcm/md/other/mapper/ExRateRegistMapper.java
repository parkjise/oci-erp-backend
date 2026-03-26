/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistMapper.java (fcm-service)
 * 설명        : 환율 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.ExRateRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.ExRateRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.ExRateRegistCountResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ExRateRegistListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface ExRateRegistMapper {
  
  /**
   * <pre>
   * 1. MethodName : selectExRateRegistList
   * 2. Description: 환율 등록 메인 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 환율 목록
   */
  List<ExRateRegistListResponse> selectExRateRegistList(ExRateRegistSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : selectExRateRegistCount
   * 2. Description: 환율 등록 중복 건수를 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 중복 건수
   */
  ExRateRegistCountResponse selectExRateRegistCount(ExRateRegistSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : insertExRateRegist
   * 2. Description: 환율을 등록합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void insertExRateRegist(ExRateRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : updateExRateRegist
   * 2. Description: 환율을 수정합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void updateExRateRegist(ExRateRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : deleteExRateRegist
   * 2. Description: 환율을 삭제합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void deleteExRateRegist(ExRateRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : deleteExRateRegistBeforeClone
   * 2. Description: 환율 등록 복사 대상일자 데이터를 삭제합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   */
  void deleteExRateRegistBeforeClone(ExRateRegistSrchRequest searchRequest);
}

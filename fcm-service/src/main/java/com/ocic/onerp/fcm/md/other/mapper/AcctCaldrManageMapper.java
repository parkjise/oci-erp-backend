/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageMapper.java (fcm-service)
 * 설명        : 회계달력 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageCaldrData;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageDateRangeTarget;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageRestdeData;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageStrDateRangeTarget;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageCaldrIdResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageCaldrListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageRestdeListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageSolcDateData;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageSolcDateResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface AcctCaldrManageMapper {
  
  /**
   * <pre>
   * 1. MethodName : selectAcctCaldrManageCaldrList
   * 2. Description: 회계달력 관리 달력 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 달력 목록
   */
  List<AcctCaldrManageCaldrListResponse> selectAcctCaldrManageCaldrList(
      AcctCaldrManageSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : selectAcctCaldrManageRestdeList
   * 2. Description: 회계달력 관리 휴일 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 휴일 목록
   */
  List<AcctCaldrManageRestdeListResponse> selectAcctCaldrManageRestdeList(
      AcctCaldrManageSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : selectAcctCaldrManageCaldrId
   * 2. Description: 회계달력 관리 달력ID를 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 달력ID
   */
  AcctCaldrManageCaldrIdResponse selectAcctCaldrManageCaldrId(
      AcctCaldrManageSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : selectAcctCaldrManageSolcDate
   * 2. Description: 회계달력 관리 음력일자를 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 음력일자
   */
  AcctCaldrManageSolcDateResponse selectAcctCaldrManageSolcDate(
      AcctCaldrManageSrchRequest searchRequest);

  /**
   * <pre>
   * 1. MethodName : selectAcctCaldrManageSolcDateByStrDateRange
   * 2. Description: 회계달력 관리 음력일자를 범위에 따라 목록 조회합니다.
   * </pre>
   *
   * @param dateRangeTarget 날짜 범위 DTO
   * @return 음력일자 목록
   */
  List<AcctCaldrManageSolcDateData> selectAcctCaldrManageSolcDateByStrDateRange(
      AcctCaldrManageStrDateRangeTarget dateRangeTarget);
  
  /**
   * <pre>
   * 1. MethodName : updateAcctCaldrManageCldr
   * 2. Description: 회계달력 관리 달력을 수정합니다.
   * </pre>
   * 
   * @param cldrData 달력 데이터 DTO
   */
  void updateAcctCaldrManageCldr(AcctCaldrManageCaldrData cldrData);
  
  /**
   * <pre>
   * 1. MethodName : insertAcctCaldrManageRestde
   * 2. Description: 회계달력 관리 휴일을 등록합니다.
   * </pre>
   * 
   * @param restdeData 휴일 데이터 DTO
   */
  void insertAcctCaldrManageRestde(AcctCaldrManageRestdeData restdeData);

  /**
   * <pre>
   * 1. MethodName : selectCountAcctCaldrManageRestde
   * 2. Description: 회계달력 관리 휴일을 수정하기 전 겹치는 항목이 있는지 확인합니다.
   * </pre>
   *
   * @param restdeData 휴일 데이터 DTO
   */
  Integer selectCountAcctCaldrManageRestde(AcctCaldrManageRestdeData restdeData);
  
  /**
   * <pre>
   * 1. MethodName : updateAcctCaldrManageRestde
   * 2. Description: 회계달력 관리 휴일을 수정합니다.
   * </pre>
   * 
   * @param restdeData 휴일 데이터 DTO
   */
  void updateAcctCaldrManageRestde(AcctCaldrManageRestdeData restdeData);
  
  /**
   * <pre>
   * 1. MethodName : deleteAcctCaldrManageRestde
   * 2. Description: 회계달력 관리 휴일을 삭제합니다.
   * </pre>
   * 
   * @param restdeData 휴일 데이터 DTO
   */
  void deleteAcctCaldrManageRestde(AcctCaldrManageRestdeData restdeData);
  
  /**
   * <pre>
   * 1. MethodName : deleteAcctCaldrManageCaldrByDateRange
   * 2. Description: 회계달력 관리 달력을 날짜 범위로 삭제합니다.
   * </pre>
   * 
   * @param dateRangeTarget 달력 범위 대상
   */
  void deleteAcctCaldrManageCaldrByDateRange(AcctCaldrManageDateRangeTarget dateRangeTarget);
  
  /**
   * <pre>
   * 1. MethodName : deleteAcctCaldrManageRestdeByDateRange
   * 2. Description: 회계달력 관리 휴일을 연도로 삭제합니다.
   * </pre>
   * 
   * @param dateRangeTarget 달력 범위 대상
   */
  void deleteAcctCaldrManageRestdeByDateRange(AcctCaldrManageDateRangeTarget dateRangeTarget);
  
  /**
   * <pre>
   * 1. MethodName : insertAcctCaldrManageCaldr
   * 2. Description: 회계달력 관리 달력을 등록합니다.
   * </pre>
   * 
   * @param cldrData 달력 데이터 DTO
   */
  void insertAcctCaldrManageCaldr(AcctCaldrManageCaldrData cldrData);
}


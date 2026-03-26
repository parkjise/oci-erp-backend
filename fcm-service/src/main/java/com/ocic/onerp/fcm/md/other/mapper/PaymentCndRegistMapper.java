/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCndRegistMapper.java (fcm-service)
 * 설명        : 지급조건 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.ocic.onerp.fcm.md.other.dto.request.PaymentCndRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.PaymentCndRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.PaymentCndRegistListResponse;

@Mapper
@Repository
public interface PaymentCndRegistMapper {
  
  /**
   * <pre>
   * 1. MethodName : selectPaymentCndRegistList
   * 2. Description: 지급조건 등록 메인 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 지급조건 목록
   */
  List<PaymentCndRegistListResponse> selectPaymentCndRegistList(
      PaymentCndRegistSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : insertPaymentCndRegist
   * 2. Description: 지급조건 등록 메인을 등록합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void insertPaymentCndRegist(PaymentCndRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : updatePaymentCndRegist
   * 2. Description: 지급조건 등록 메인을 수정합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void updatePaymentCndRegist(PaymentCndRegistData data);
  
  /**
   * <pre>
   * 1. MethodName : deletePaymentCndRegist
   * 2. Description: 지급조건 등록 메인을 삭제합니다.
   * </pre>
   * 
   * @param data 메인 데이터 DTO
   */
  void deletePaymentCndRegist(PaymentCndRegistData data);
}

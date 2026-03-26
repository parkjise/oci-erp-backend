/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentExecutionMapper.java (fcm-service)
 * 설명        : 자금집행내역 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentExecutionSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentExecutionListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PaymentExecutionMapper {

  /**
   * 자금집행내역 목록 조회
   *
   * @param request 검색 조건
   * @return 자금집행내역 목록
   */
  List<PaymentExecutionListResponse> selectPaymentExecutionList(PaymentExecutionSrchRequest request);

}

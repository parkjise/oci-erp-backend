/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentApproveInqireMapper.java (fcm-service)
 * 설명        : 자금승인내역 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentApproveInqireSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentApproveInqireListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PaymentApproveInqireMapper {

  /**
   * 자금승인내역 목록 조회
   *
   * @param request 검색 조건
   * @return 자금승인내역 목록
   */
  List<PaymentApproveInqireListResponse> selectPaymentApproveInqireList(
      PaymentApproveInqireSrchRequest request);

}

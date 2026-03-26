/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentExecutionService.java (fcm-service)
 * 설명        : 자금집행내역 서비스
 * 변경이력    :
 * - 2026.02.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentExecutionSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentExecutionListResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.PaymentExecutionMapper;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentExecutionService {

  private final PaymentExecutionMapper paymentExecutionMapper;

  /**
   * 자금집행내역 목록 조회
   *
   * @return 자금집행내역 목록
   */
  @Transactional(readOnly = true)
  public List<PaymentExecutionListResponse> selectPaymentExecutionList(
      PaymentExecutionSrchRequest request) {
    // Pay Group 을 아무 것도 선택하지 않음.
    if (!"Y".equals(request.getAsAllPayGroup()) && request.getAsCstPayMthdList().isEmpty()) {
      return Collections.emptyList();
    }
    return paymentExecutionMapper.selectPaymentExecutionList(request);
  }

}

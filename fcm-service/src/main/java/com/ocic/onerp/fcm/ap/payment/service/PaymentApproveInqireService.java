/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentApproveInqireService.java (fcm-service)
 * 설명        : 자금승인내역 서비스
 * 변경이력    :
 * - 2026.02.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentApproveInqireSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentApproveInqireListResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.PaymentApproveInqireMapper;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentApproveInqireService {

  private final PaymentApproveInqireMapper paymentApproveInqireMapper;

  /**
   * 자금승인내역 목록 조회
   *
   * @return 자금승인내역 목록
   */
  @Transactional(readOnly = true)
  public List<PaymentApproveInqireListResponse> selectPaymentApproveInqireList(
      PaymentApproveInqireSrchRequest request) {
    // Pay Group 을 아무 것도 선택하지 않음.
    if (!"Y".equals(request.getAsAllPayGroup()) && request.getAsCstPayMthdList().isEmpty()) {
      return Collections.emptyList();
    }
    return paymentApproveInqireMapper.selectPaymentApproveInqireList(request);
  }

}

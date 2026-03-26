/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ModifyPaymentScheduleService.java (fcm-service)
 * 설명        : 지급처리일괄결재 서비스
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchApprovalDetailSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchApprovalHeaderSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchApprovalDetailListResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchApprovalHeaderListResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.PaymentBatchApprovalMapper;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentBatchApprovalService {

  private final PaymentBatchApprovalMapper paymentBatchApprovalMapper;

  /**
   * 지급처리일괄결재 헤더 목록 조회
   *
   * @return 지급처리일괄결재 헤더 목록
   */
  @Transactional(readOnly = true)
  public List<PaymentBatchApprovalHeaderListResponse> selectHeaderList(
      PaymentBatchApprovalHeaderSrchRequest request) {
    return paymentBatchApprovalMapper.selectHeaderList(request);
  }

  /**
   * 지급처리일괄결재 상세 목록 조회
   *
   * @return 지급처리일괄결재 상세 목록
   */
  @Transactional(readOnly = true)
  public List<PaymentBatchApprovalDetailListResponse> selectDetailList(
      PaymentBatchApprovalDetailSrchRequest request) {
    return paymentBatchApprovalMapper.selectDetailList(request);
  }

}

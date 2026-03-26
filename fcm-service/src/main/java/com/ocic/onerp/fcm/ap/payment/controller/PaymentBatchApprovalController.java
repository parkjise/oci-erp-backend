/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchApprovalController.java (fcm-service)
 * 설명        : 지급처리일괄결재 API 컨트롤러
 * 변경이력    :
 * - 2026.02.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchApprovalDetailSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchApprovalHeaderSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchApprovalDetailListResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchApprovalHeaderListResponse;
import com.ocic.onerp.fcm.ap.payment.service.PaymentBatchApprovalService;

import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "지급처리일괄결재 API", description = "지급처리일괄결재에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment/batch-approval")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PaymentBatchApprovalController {

  private final PaymentBatchApprovalService paymentBatchApprovalService;

  /**
   * 지급처리일괄결재 - 헤더 목록 조회
   */
  @Operation(summary = "지급처리일괄결재 - 헤더 목록 조회", description = "지급처리일괄결재 헤더 목록을 조회합니다.")
  @GetMapping("/header-list")
  public ResponseEntity<ApiResponse<List<PaymentBatchApprovalHeaderListResponse>>> selectHeaderList(
      @Valid @ModelAttribute PaymentBatchApprovalHeaderSrchRequest request) {
    List<PaymentBatchApprovalHeaderListResponse> result =
        paymentBatchApprovalService.selectHeaderList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 지급처리일괄결재 - 상세 목록 조회
   */
  @Operation(summary = "지급처리일괄결재 - 상세 목록 조회", description = "지급처리일괄결재 상세 목록을 조회합니다.")
  @GetMapping("/detail-list")
  public ResponseEntity<ApiResponse<List<PaymentBatchApprovalDetailListResponse>>> selectDetailList(
      @Valid @ModelAttribute PaymentBatchApprovalDetailSrchRequest request) {
    List<PaymentBatchApprovalDetailListResponse> result =
        paymentBatchApprovalService.selectDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

}

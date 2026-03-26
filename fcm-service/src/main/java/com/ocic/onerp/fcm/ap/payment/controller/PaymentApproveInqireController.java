/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentApproveInqireController.java (fcm-service)
 * 설명        : 자금승인내역 API 컨트롤러
 * 변경이력    :
 * - 2026.02.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentApproveInqireSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentApproveInqireListResponse;
import com.ocic.onerp.fcm.ap.payment.service.PaymentApproveInqireService;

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

@Tag(name = "자금승인내역 API", description = "자금승인내역에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PaymentApproveInqireController {

  private final PaymentApproveInqireService paymentApproveInqireService;

  /**
   * 자금승인내역 - 목록 조회
   */
  @Operation(summary = "자금승인내역 - 목록 조회", description = "자금승인내역 목록을 조회합니다.")
  @GetMapping("/approve-list")
  public ResponseEntity<ApiResponse<List<PaymentApproveInqireListResponse>>> selectPaymentApproveInqireList(
      @Valid @ModelAttribute PaymentApproveInqireSrchRequest request) {
    List<PaymentApproveInqireListResponse> result =
        paymentApproveInqireService.selectPaymentApproveInqireList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

}

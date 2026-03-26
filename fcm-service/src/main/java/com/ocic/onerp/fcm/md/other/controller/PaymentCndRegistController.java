/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCndRegistController.java (fcm-service)
 * 설명        : 지급조건 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.PaymentCndRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PaymentCndRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.PaymentCndRegistListResponse;
import com.ocic.onerp.fcm.md.other.service.PaymentCndRegistService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "지급조건 등록 API", description = "지급조건 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/other/payment-conditions")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PaymentCndRegistController {

  private final PaymentCndRegistService paymentCndRegistService;

  /**
   * 지급조건 등록 메인 목록 조회
   */
  @Operation(summary = "지급조건 등록 - 목록 조회", description = "검색조건에 맞는 지급조건 목록을 조회합니다.")
  @GetMapping("/list")
  public ResponseEntity<ApiResponse<List<PaymentCndRegistListResponse>>> selectPaymentCndRegistList(
      @Valid @ModelAttribute PaymentCndRegistSrchRequest request) {
    List<PaymentCndRegistListResponse> result = paymentCndRegistService.selectPaymentCndRegistList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 지급조건 등록 메인 저장
   */
  @Operation(summary = "지급조건 등록 - 저장", description = "지급조건을 저장합니다.")
  @PostMapping("/save")
  public ResponseEntity<ApiResponse<Void>> savePaymentCndRegist(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody PaymentCndRegistSaveRequest request) {
    paymentCndRegistService.savePaymentCndRegist(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessCanclPopupController.java (fcm-service)
 * 설명        : 지급처리 취소 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.controller;

import java.math.BigDecimal;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.popup.dto.request.PaymentProcessCanclPopupRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.PaymentProcessCanclPopupResponse;
import com.ocic.onerp.fcm.ap.payment.popup.service.PaymentProcessCanclPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "지급처리 취소 팝업 API", description = "지급처리 취소 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment/popup/cancel-payment")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PaymentProcessCanclPopupController {

    private final PaymentProcessCanclPopupService paymentProcessCanclPopupService;

    /**
     * 지급처리 취소
     */
    @Operation(summary = "지급처리 취소", description = "지급처리 취소(역분개)를 수행합니다.")
    @PostMapping("/process")
    public ResponseEntity<ApiResponse<PaymentProcessCanclPopupResponse>> cancelPaymentProcess(
            @RequestBody PaymentProcessCanclPopupRequest request) {
        PaymentProcessCanclPopupResponse result = paymentProcessCanclPopupService.cancelPaymentProcess(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 환율 조회
     */
    @Operation(summary = "환율 조회", description = "환율 정보를 조회합니다.")
    @GetMapping("/exchange-rate")
    public ResponseEntity<ApiResponse<BigDecimal>> selectExchangeRateInqire(
            @RequestParam("date") String date,
            @RequestParam("curr") String curr) {
        BigDecimal result = paymentProcessCanclPopupService.selectExchangeRateInqire(date, curr);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

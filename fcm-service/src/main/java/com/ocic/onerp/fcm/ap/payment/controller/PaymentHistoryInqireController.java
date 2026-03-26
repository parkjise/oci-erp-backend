/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentHistoryInqireController.java (fcm-service)
 * 설명        : 지급내역조회 API 컨트롤러
 * 변경이력    :
 * - 2026.02.09 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentHistoryInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentHistoryInqireResponse;
import com.ocic.onerp.fcm.ap.payment.service.PaymentHistoryInqireService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "지급내역조회 API", description = "지급내역조회에 대한 작업을 수행")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment/PaymentHistoryInqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PaymentHistoryInqireController {
    private final PaymentHistoryInqireService paymentHistoryInqireService;

    /**
     * 지급내역조회 헤더 목록 조회
     */
    @Operation(summary = "지급내역조회 헤더 목록 조회", description = "검색조건에 맞는 지급내역조회 헤더 목록 조회")
    @PostMapping("/selectHeaderList")
    public ResponseEntity<ApiResponse<List<PaymentHistoryInqireResponse>>> selectHeaderList(
            @Valid @RequestBody PaymentHistoryInqireRequest request) {
        List<PaymentHistoryInqireResponse> result = paymentHistoryInqireService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지급내역조회 상세 목록 조회
     */
    @Operation(summary = "지급내역조회 상세 목록 조회", description = "검색조건에 맞는 지급내역조회 상세 목록 조회")
    @PostMapping("/selectDetailList")
    public ResponseEntity<ApiResponse<List<PaymentHistoryInqireResponse>>> selectDetailList(
            @Valid @RequestBody PaymentHistoryInqireRequest request) {
        List<PaymentHistoryInqireResponse> result = paymentHistoryInqireService.selectDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}


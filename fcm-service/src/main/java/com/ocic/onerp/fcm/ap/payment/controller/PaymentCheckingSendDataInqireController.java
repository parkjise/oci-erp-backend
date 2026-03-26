/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCheckingSendDataInqireController.java (fcm-service)
 * 설명        : 당좌송부용자료 조회 API 컨트롤러
 * 변경이력    :
 * - 2026.02.19 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentCheckingSendDataInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentCheckingSendDataInqireResponse;
import com.ocic.onerp.fcm.ap.payment.service.PaymentCheckingSendDataInqireService;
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

@Tag(name = "당좌송부용자료 조회 API", description = "당좌송부용자료 조회에 대한 작업을 수행")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment/paymentcheckingsenddatainqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PaymentCheckingSendDataInqireController {
    private final PaymentCheckingSendDataInqireService paymentCheckingSendDataInqireService;

    /**
     * 당좌송부용자료 목록 조회
     */
    @Operation(summary = "당좌송부용자료 목록 조회", description = "검색조건에 맞는 당좌송부용자료 목록 조회")
    @PostMapping("/selectSEHeaderList")
    public ResponseEntity<ApiResponse<List<PaymentCheckingSendDataInqireResponse>>> selectSEHeaderList(
            @Valid @RequestBody PaymentCheckingSendDataInqireRequest request) {
        List<PaymentCheckingSendDataInqireResponse> result = paymentCheckingSendDataInqireService.selectSEHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}


/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLiabilityBalanceInqireController.java (fcm-service)
 * 설명        : 거래처별 채무잔액 조회 API 컨트롤러
 * 변경이력    :
 * - 2026.02.26 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.VendorLiabilityBalanceInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.VendorLiabilityBalanceInqireResponse;
import com.ocic.onerp.fcm.ap.payment.service.VendorLiabilityBalanceInqireService;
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

@Tag(name = "거래처별 채무잔액 조회 API", description = "거래처별 채무잔액 조회에 대한 작업을 수행")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment/vendor-liability-balance-inqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class VendorLiabilityBalanceInqireController {
    private final VendorLiabilityBalanceInqireService vendorLiabilityBalanceInqireService;

    /**
     * 거래처별 채무잔액 목록 조회
     */
    @Operation(summary = "거래처별 채무잔액 목록 조회", description = "검색조건에 맞는 거래처별 채무잔액 목록 조회")
    @PostMapping("/selectHeaderList")
    public ResponseEntity<ApiResponse<List<VendorLiabilityBalanceInqireResponse>>> selectHeaderList(
            @Valid @RequestBody VendorLiabilityBalanceInqireRequest request) {
        List<VendorLiabilityBalanceInqireResponse> result = vendorLiabilityBalanceInqireService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

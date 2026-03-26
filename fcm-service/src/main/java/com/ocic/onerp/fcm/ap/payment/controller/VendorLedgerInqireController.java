/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLedgerInqireController.java (fcm-service)
 * 설명        : 매입처원장 조회 API 컨트롤러
 * 변경이력    :
 * - 2026.02.24 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.VendorLedgerInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.VendorLedgerInqireResponse;
import com.ocic.onerp.fcm.ap.payment.service.VendorLedgerInqireService;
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

@Tag(name = "매입처원장 조회 API", description = "매입처원장 조회에 대한 작업을 수행")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment/vendor-ledger-inqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class VendorLedgerInqireController {
    private final VendorLedgerInqireService vendorLedgerInqireService;

    /**
     * 매입처원장 목록 조회
     */
    @Operation(summary = "매입처원장 목록 조회", description = "검색조건에 맞는 매입처원장 목록 조회")
    @PostMapping("/selectHeaderList")
    public ResponseEntity<ApiResponse<List<VendorLedgerInqireResponse>>> selectHeaderList(
            @Valid @RequestBody VendorLedgerInqireRequest request) {
        List<VendorLedgerInqireResponse> result = vendorLedgerInqireService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

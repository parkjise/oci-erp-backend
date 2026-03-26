package com.ocic.onerp.fcm.ap.expense.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.AdvancePaymentSettlementRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.AdvancePaymentSettlementResponse;
import com.ocic.onerp.fcm.ap.expense.service.AdvancePaymentSettlementService;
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

@Tag(name = "선급정산내역 조회 API", description = "선급정산내역 조회에 대한 작업을 수행")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/AdvancePaymentSettlement")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AdvancePaymentSettlementController {
    private final AdvancePaymentSettlementService advancePaymentSettlementService;

    /**
     * 선급정산 헤더 목록 조회
     */
    @Operation(summary = "선급정산 헤더 목록 조회", description = "검색조건에 맞는 선급정산 헤더 목록 조회")
    @PostMapping("/selectHeaderList")
    public ResponseEntity<ApiResponse<List<AdvancePaymentSettlementResponse>>> selectHeaderList(
            @Valid @RequestBody AdvancePaymentSettlementRequest request) {
        List<AdvancePaymentSettlementResponse> result = advancePaymentSettlementService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 선급정산 상세 목록 조회
     */
    @Operation(summary = "선급정산 상세 목록 조회", description = "검색조건에 맞는 선급정산 상세 목록 조회")
    @PostMapping("/selectDetailList")
    public ResponseEntity<ApiResponse<List<AdvancePaymentSettlementResponse>>> selectDetailList(
            @Valid @RequestBody AdvancePaymentSettlementRequest request) {
        List<AdvancePaymentSettlementResponse> result = advancePaymentSettlementService.selectDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}


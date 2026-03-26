package com.ocic.onerp.fcm.ap.expense.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseReportRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseReportResponse;
import com.ocic.onerp.fcm.ap.expense.service.ExpenseReportService;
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

@Tag(name = "비용내역 조회 API", description = "비용내역 조회에 대한 작업을 수행")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/report")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ExpenseReportController {
    private final ExpenseReportService expenseReportService;

    /**
     * 비용내역 마스터 조회
     */
    @Operation(summary = "비용내역 마스터 조회", description = "검색조건에 맞는 비용내역 마스터 목록 조회")
    @PostMapping("/selectCostMasterList")
    public ResponseEntity<ApiResponse<List<ExpenseReportResponse.Master>>> selectCostMasterList(
            @Valid @RequestBody ExpenseReportRequest request) {
        List<ExpenseReportResponse.Master> result = expenseReportService.selectCostMasterList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 비용내역 상세 조회
     */
    @Operation(summary = "비용내역 상세 조회", description = "검색조건에 맞는 비용내역 상세 목록 조회")
    @PostMapping("/selectCostDetailList")
    public ResponseEntity<ApiResponse<List<ExpenseReportResponse.Detail>>> selectCostDetailList(
            @Valid @RequestBody ExpenseReportRequest request) {
        List<ExpenseReportResponse.Detail> result = expenseReportService.selectCostDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 비용내역 월별 조회
     */
    @Operation(summary = "비용내역 월별 조회", description = "검색조건에 맞는 비용내역 월별 목록 조회")
    @PostMapping("/selectCostMonthList")
    public ResponseEntity<ApiResponse<List<ExpenseReportResponse.Month>>> selectCostMonthList(
            @Valid @RequestBody ExpenseReportRequest request) {
        List<ExpenseReportResponse.Month> result = expenseReportService.selectCostMonthList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 비용내역 공정별 조회
     */
    @Operation(summary = "비용내역 공정별 조회", description = "검색조건에 맞는 비용내역 공정별 목록 조회")
    @PostMapping("/selectCostProcessList")
    public ResponseEntity<ApiResponse<List<ExpenseReportResponse.Process>>> selectCostProcessList(
            @Valid @RequestBody ExpenseReportRequest request) {
        List<ExpenseReportResponse.Process> result = expenseReportService.selectCostProcessList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

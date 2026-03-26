package com.ocic.onerp.appr.main.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.appr.main.dto.ErpApprovalStatRow;
import com.ocic.onerp.appr.main.service.ErpApprovalSummaryService;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "ERP 결재현황 API", description = "홈 위젯 ERP 결재현황 집계")
@RestController
@RequestMapping("/appr/main/erp-approval")
@RequiredArgsConstructor
public class ErpApprovalSummaryController {

    private final ErpApprovalSummaryService erpApprovalSummaryService;

    @Operation(summary = "ERP 결재현황 집계", description = "당월 1일~현재, 로그인 사용자 기준 상태별 건수")
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<List<ErpApprovalStatRow>>> getSummary() {
        return ResponseEntity.ok(ApiResponse.success(erpApprovalSummaryService.getSummary()));
    }
}

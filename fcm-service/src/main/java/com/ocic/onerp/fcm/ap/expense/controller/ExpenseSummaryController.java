package com.ocic.onerp.fcm.ap.expense.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSummaryRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSummaryResponse;
import com.ocic.onerp.fcm.ap.expense.service.ExpenseSummaryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "지출결의 요약 API", description = "지출결의 요약에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ExpenseSummaryController {
    private final ExpenseSummaryService expenseSummaryService;

    /**
     * 지출결의 요약 목록 조회
     */
    @Operation(summary = "지출결의 요약 조회", description = "검색조건에 맞는 지출결의 요약 목록을 조회합니다.")
    @PostMapping("/selectStatementInfo")
    public ResponseEntity<ApiResponse<List<ExpenseSummaryResponse>>> selectStatementInfo(
            @Valid @RequestBody ExpenseSummaryRequest request) {
        List<ExpenseSummaryResponse> result = expenseSummaryService.selectStatementInfo(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}


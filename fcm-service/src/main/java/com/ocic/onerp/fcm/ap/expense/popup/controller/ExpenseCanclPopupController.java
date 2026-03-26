/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseCanclPopupController.java (fcm-service)
 * 설명        : 지출결의 취소 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.controller;

import com.ocic.onerp.fcm.ap.expense.popup.service.ExpenseCanclPopupService;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseCanclPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.ExpenseCanclPopupResponse;
import com.ocic.onerp.common.response.ApiResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;

@Tag(name = "지출결의 취소 팝업 API", description = "지출결의 취소(역분개) 팝업 관련 API")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/popup/expense-cancl")
@RequiredArgsConstructor
public class ExpenseCanclPopupController {

    private final ExpenseCanclPopupService expenseCanclPopupService;

    @Operation(summary = "지출결의 취소", description = "기존 지출결의에 대한 취소(역분개) 전표를 생성합니다.")
    @PostMapping("/cancel")
    public ResponseEntity<ApiResponse<ExpenseCanclPopupResponse>> cancelExpense(
            @RequestBody ExpenseCanclPopupSearchRequest request) {
        ExpenseCanclPopupResponse result = expenseCanclPopupService.cancelExpense(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "환율 조회", description = "날짜와 통화에 따른 환율을 조회합니다.")
    @GetMapping("/exchange-rate")
    public ResponseEntity<ApiResponse<BigDecimal>> getExchangeRate(@RequestParam("date") String date,
            @RequestParam("curr") String curr) {
        BigDecimal result = expenseCanclPopupService.getExchangeRate(date, curr);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

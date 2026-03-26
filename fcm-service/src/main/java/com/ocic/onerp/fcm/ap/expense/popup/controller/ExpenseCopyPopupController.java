package com.ocic.onerp.fcm.ap.expense.popup.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseCopyPopupRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.ExpenseCopyPopupResponse;
import com.ocic.onerp.fcm.ap.expense.popup.service.ExpenseCopyPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 지출결의 복사 팝업 컨트롤러
 */
@RestController("apExpenseCopyPopupController")
@RequestMapping("/fcm/ap/expense/popup")
@RequiredArgsConstructor
@Tag(name = "지출결의 복사 팝업 API", description = "지출결의 전표 복사 기능을 제공합니다.")
public class ExpenseCopyPopupController {

    private final ExpenseCopyPopupService expenseCopyPopupService;

    @Operation(summary = "지출결의 전표 복사", description = "기존 지출결의 전표를 복사하여 새로운 전표를 생성합니다.")
    @PostMapping("/expense-copy")
    public ApiResponse<ExpenseCopyPopupResponse> createExpenseCopy(@RequestBody ExpenseCopyPopupRequest request) {
        return ApiResponse.success(expenseCopyPopupService.createExpenseCopy(request));
    }
}

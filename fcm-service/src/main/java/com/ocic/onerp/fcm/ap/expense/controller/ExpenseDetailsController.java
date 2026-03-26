package com.ocic.onerp.fcm.ap.expense.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseDetailsRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseDetailsResponse;
import com.ocic.onerp.fcm.ap.expense.service.ExpenseDetailsService;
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


@Tag(name = "지출결의 상세 API", description = "지출결의 상세 리스트에 대한 작업을 수행")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense")
@RequiredArgsConstructor
@SecurityRequirement(name = "Barer Authentication")
public class ExpenseDetailsController {
    private final ExpenseDetailsService expenseDetailsService;

    // 지출결의 상세 리스트 조회
    @Operation(summary = "지출결의 상세 조회", description = "검색조건에 맞는 지출결의 상세 리스트를 조회합니다.")
    @PostMapping("/selectFdList")
    public ResponseEntity<ApiResponse<List<ExpenseDetailsResponse>>> selectFdList(
            @Valid @RequestBody ExpenseDetailsRequest request) {
        List<ExpenseDetailsResponse> result = expenseDetailsService.selectFdList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseApprovalController.java (fcm-service)
 * 설명        : 지출결의 승인 API 컨트롤러
 * 변경이력    :
 * - 2026.02.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseApprovalSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseApprovalRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseApprovalListResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseApprovalResponse;
import com.ocic.onerp.fcm.ap.expense.service.ExpenseApprovalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "지출결의 승인 API", description = "지출결의 승인에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/approval")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ExpenseApprovalController {

    private final ExpenseApprovalService expenseApprovalService;

    /**
     * 지출결의 승인 목록 조회
     */
    @Operation(summary = "지출결의 승인 목록 조회", description = "검색조건에 맞는 지출결의 승인 목록을 조회합니다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<ExpenseApprovalListResponse>>> selectExpenseApprovalList(
            @Valid @ModelAttribute ExpenseApprovalSrchRequest request) {
        List<ExpenseApprovalListResponse> result = expenseApprovalService.selectExpenseApprovalList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지출결의 승인 생성
     */
    @Operation(summary = "지출결의 승인 생성", description = "지출결의를 승인합니다.")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<ExpenseApprovalResponse>> createExpenseApprovalSlip(
            @Valid @RequestBody ExpenseApprovalRequest request) {
        ExpenseApprovalResponse result = expenseApprovalService.createExpenseApprovalSlip(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지출결의 승인 취소
     */
    @Operation(summary = "지출결의 승인 취소", description = "지출결의 승인을 취소합니다.")
    @PostMapping("/cancel")
    public ResponseEntity<ApiResponse<ExpenseApprovalResponse>> cancelExpenseApprovalSlip(
            @Valid @RequestBody ExpenseApprovalRequest request) {
        ExpenseApprovalResponse result = expenseApprovalService.cancelExpenseApprovalSlip(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지출결의 헤더 정보 저장
     */
    @Operation(summary = "지출결의 헤더 정보 저장", description = "지출결의 헤더 정보를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveExpenseApprovalHder(
            @Valid @RequestBody List<ExpenseApprovalListResponse> headers) {
        expenseApprovalService.saveExpenseApprovalHder(headers);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

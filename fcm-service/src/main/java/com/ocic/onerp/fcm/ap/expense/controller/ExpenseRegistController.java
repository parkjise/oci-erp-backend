/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistController.java (fcm-service)
 * 설명        : 지출결의 등록 API 컨트롤러
 * 변경이력    :
 * - 2026.01.21 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistConfmRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSaveRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSummaryRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseBudgetCheckRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistCalTaxRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistHderResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistDetailResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistListResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseBudgetCheckResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseCheckCancelResponse;
import com.ocic.onerp.fcm.ap.expense.service.BudgetControlService;

import com.ocic.onerp.fcm.ap.expense.service.ExpenseRegistService;
import com.ocic.onerp.fcm.ap.expense.service.TaxCalculationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "지출결의 등록 API", description = "지출결의 등록 및 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/regist")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ExpenseRegistController {

    private final ExpenseRegistService expenseRegistService;
    private final BudgetControlService budgetControlService;
    private final TaxCalculationService taxCalculationService;

    /**
     * 지출결의 등록 목록 조회
     */
    @Operation(summary = "지출결의 등록 목록 조회", description = "검색 조건에 맞는 지출결의 등록 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<ExpenseRegistListResponse>>> selectExpenseRegistList(
            @Valid @RequestBody ExpenseRegistSummaryRequest request) {
        List<ExpenseRegistListResponse> result = expenseRegistService.selectExpenseRegistList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지출결의 등록 헤더 조회
     */
    @Operation(summary = "지출결의 등록 헤더 조회", description = "특정 지출결의 등록의 헤더 정보를 조회합니다.")
    @GetMapping("/header")
    public ResponseEntity<ApiResponse<ExpenseRegistHderResponse>> selectExpenseRegistHder(
            @Valid @ModelAttribute ExpenseRegistSrchRequest request) {
        ExpenseRegistHderResponse result = expenseRegistService.selectExpenseRegistHder(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지출결의 등록 상세 목록 조회
     */
    @Operation(summary = "지출결의 등록 상세 목록 조회", description = "특정 지출결의 등록의 상세 목록 정보를 조회합니다.")
    @GetMapping("/details")
    public ResponseEntity<ApiResponse<List<ExpenseRegistDetailResponse>>> selectExpenseRegistDetailList(
            @Valid @ModelAttribute ExpenseRegistSrchRequest request) {
        List<ExpenseRegistDetailResponse> result = expenseRegistService.selectExpenseRegistDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지출결의 등록 저장
     */
    @Operation(summary = "지출결의 등록 저장", description = "지출결의 등록 헤더 및 상세 정보를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<String>> saveExpenseRegist(
            @Valid @RequestBody ExpenseRegistSaveRequest request) {
        expenseRegistService.saveExpenseRegist(request);
        return ResponseEntity.ok(ApiResponse.success(request.getHeader().getInvoiceId(), "지출결의 등록이 성공적으로 저장되었습니다."));
    }

    /**
     * 지출결의 등록 삭제
     */
    @Operation(summary = "지출결의 등록 삭제", description = "지출결의 등록 정보를 삭제합니다.")
    @PostMapping("/delete")
    public ResponseEntity<ApiResponse<Void>> deleteExpenseRegist(
            @Valid @RequestBody ExpenseRegistSrchRequest request) {
        expenseRegistService.deleteExpenseRegist(request);
        return ResponseEntity.ok(ApiResponse.success(null, "지출결의 등록이 성공적으로 삭제되었습니다."));
    }

    /**
     * 지출결의 등록 세금 계산
     */
    @Operation(summary = "지출결의 등록 세금 계산", description = "지출결의 등록 내역에 대한 세금을 계산하고 반영합니다.")
    @PostMapping("/cal-tax")
    public ResponseEntity<ApiResponse<Void>> calTaxExpenseRegist(
            @Valid @RequestBody ExpenseRegistCalTaxRequest request) {
        taxCalculationService.calculateTax(request);
        return ResponseEntity.ok(ApiResponse.success(null, "세금 계산이 완료되었습니다."));
    }

    /**
     * 예산 가용 확인
     */
    @Operation(summary = "예산 가용 확인", description = "지출결의 등록 시 예산 가용 여부를 확인합니다.")
    @PostMapping("/check-budget")
    public ResponseEntity<ApiResponse<ExpenseBudgetCheckResponse>> checkBudget(
            @Valid @RequestBody ExpenseBudgetCheckRequest request) {
        ExpenseBudgetCheckResponse result = budgetControlService.checkBudget(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지출결의 승인 상신 (시뮬레이션)
     */
    @Operation(summary = "지출결의 승인 상신", description = "지출결의 건에 대해 결재를 상신합니다. (현재 시뮬레이션)")
    @PostMapping("/approve")
    public ResponseEntity<ApiResponse<Void>> approveExpenseRegist(
            @Valid @RequestBody ExpenseRegistConfmRequest request) {
        expenseRegistService.approveExpenseRegist(request);
        return ResponseEntity.ok(ApiResponse.success(null, "지출결의가 결재 상신되었습니다."));
    }

    /**
     * 지출결의 승인 취소 (시뮬레이션)
     */
    @Operation(summary = "지출결의 승인 취소", description = "지출결의 건에 대해 결재 승인을 취소합니다. (현재 시뮬레이션)")
    @PostMapping("/cancel-approve")
    public ResponseEntity<ApiResponse<Void>> cancelApproveExpenseRegist(
            @Valid @RequestBody ExpenseRegistConfmRequest request) {
        expenseRegistService.cancelApproveExpenseRegist(request);
        return ResponseEntity.ok(ApiResponse.success(null, "지출결의 승인이 취소되었습니다."));
    }

    /**
     * 지출결의 메일 발송
     */
    @Operation(summary = "지출결의 메일 발송", description = "지출결의 건에 대해 관련자에게 메일을 발송합니다.")
    @PostMapping("/send-email")
    public ResponseEntity<ApiResponse<Void>> sendExpenseEmail(
            @Valid @RequestBody ExpenseRegistSrchRequest request) {
        expenseRegistService.sendExpenseEmail(request);
        return ResponseEntity.ok(ApiResponse.success(null, "정상적으로 메일 발송되었습니다."));
    }

    /**
     * 거래처 계좌 등록 개수 확인
     */
    @Operation(summary = "거래처 계좌 등록 개수 확인", description = "거래처에 등록된 계좌 개수를 확인합니다.")
    @GetMapping("/customer-account-count")
    public ResponseEntity<ApiResponse<Integer>> getCustomerAccountCount(
            @RequestParam("officeId") String officeId,
            @RequestParam("custNo") String custNo) {
        int count = expenseRegistService.getCustomerAccountCount(officeId, custNo);
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    /**
     * IFRS 계정 유형 조회
     */
    @Operation(summary = "IFRS 계정 유형 조회", description = "지정된 계정 코드의 IFRS 계정 유형을 조회합니다.")
    @GetMapping("/ifrs-account-type")
    public ResponseEntity<ApiResponse<String>> selectGetIfrsAcntType(
            @RequestParam("officeId") String officeId,
            @RequestParam("crAccount") String crAccount) {
        String accountType = expenseRegistService.selectGetIfrsAcntType(officeId, crAccount);
        return ResponseEntity.ok(ApiResponse.success(accountType));
    }

    /**
     * 지출결의 취소 정보 체크
     */
    @Operation(summary = "지출결의 취소 정보 체크", description = "지출결의 건에 대해 취소 가능 여부를 체크합니다.")
    @GetMapping("/check-cancel")
    public ResponseEntity<ApiResponse<ExpenseCheckCancelResponse>> checkCancelData(
            @RequestParam("invoiceId") String invoiceId) {
        ExpenseCheckCancelResponse result = expenseRegistService.checkCancelData(invoiceId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

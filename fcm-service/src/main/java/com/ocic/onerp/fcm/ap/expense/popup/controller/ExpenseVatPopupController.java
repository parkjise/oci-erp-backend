/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ExpenseVatPopupController.java
 * 설명 : 지출결의 부가세 팝업 Controller
 * 변경이력 :
 * - 2026.02.09 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.popup.dto.ExpenseVatPopupDto;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseVatPopupSaveRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseVatPopupSrchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.service.ExpenseVatPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/fcm/ap/expense/popup/vat")
@RequiredArgsConstructor
@Tag(name = "ExpenseVatPopup", description = "지출결의 부가세 팝업 API")
public class ExpenseVatPopupController {

    private final ExpenseVatPopupService vatPopupService;

    @Operation(summary = "부가세 데이터 조회", description = "지출결의 부가세 데이터를 조회합니다.")
    @GetMapping
    public ResponseEntity<ApiResponse<List<ExpenseVatPopupDto>>> selectExpenseVatPopup(
            @Valid ExpenseVatPopupSrchRequest request) {
        List<ExpenseVatPopupDto> list = vatPopupService.selectExpenseVatPopup(request);
        return ResponseEntity.ok(ApiResponse.success(list));
    }

    @Operation(summary = "부가세 데이터 저장", description = "지출결의 부가세 데이터를 저장(등록/수정/삭제)합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveExpenseVatPopup(
            @Valid @RequestBody ExpenseVatPopupSaveRequest request) {
        vatPopupService.saveExpenseVatPopup(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "부가세 데이터 생성", description = "지출결의 부가세 데이터를 생성합니다.")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Void>> createExpenseVatPopup(
            @Valid @RequestBody ExpenseVatPopupDto request) {
        vatPopupService.createExpenseVatPopup(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "부가세 데이터 취소", description = "지출결의 부가세 데이터를 취소합니다.")
    @PostMapping("/cancel")
    public ResponseEntity<ApiResponse<Void>> cancelExpenseVatPopup(
            @Valid @RequestBody ExpenseVatPopupDto request) {
        vatPopupService.cancelExpenseVatPopup(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "부가세 데이터 전표화", description = "지출결의 부가세 데이터를 전표화합니다.")
    @PostMapping("/slip")
    public ResponseEntity<ApiResponse<Void>> slipExpenseVatPopup(
            @Valid @RequestBody ExpenseVatPopupDto request) {
        vatPopupService.slipExpenseVatPopup(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "부가세 데이터 역분개", description = "지출결의 부가세 데이터를 역분개합니다.")
    @PostMapping("/reverse")
    public ResponseEntity<ApiResponse<Void>> reverseExpenseVatPopup(
            @Valid @RequestBody ExpenseVatPopupDto request) {
        vatPopupService.reverseExpenseVatPopup(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

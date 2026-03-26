/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCnncPopupController.java (fcm-service)
 * 설명        : 부가세 연결 팝업 Controller
 * 변경이력    :
 * - 2026.01.27 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupSrchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.VatCnncPopupListResponse;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupApplyRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupUnapplyRequest;
import com.ocic.onerp.fcm.ap.expense.popup.service.VatCnncPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "부가세 연결 팝업 API", description = "부가세 연결 팝업 관련 API")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/popup/vat-cnnc")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class VatCnncPopupController {

    private final VatCnncPopupService vatCnncPopupService;

    /**
     * 전자세금계산서 존재 여부 체크
     */
    @Operation(summary = "전자세금계산서 존재 여부 체크", description = "날짜와 금액 기준으로 매칭 가능한 전자세금계산서 건수를 조회합니다.")
    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Integer>> countVatMatchingTargets(
            @RequestParam("mkDate") String mkDate,
            @RequestParam("amount") long amount) {
        int count = vatCnncPopupService.countVatMatchingTargets(mkDate, amount);
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    /**
     * 부가세 연결 팝업 목록 조회
     */
    @Operation(summary = "부가세 연결 팝업 목록 조회", description = "부가세 연결 대상 목록을 조회합니다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<VatCnncPopupListResponse>>> selectVatCnncPopupList(
            @Valid @ModelAttribute VatCnncPopupSrchRequest request) {
        List<VatCnncPopupListResponse> result = vatCnncPopupService.selectVatCnncPopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 부가세 연결 (전자세금계산서 매칭)
     */
    @Operation(summary = "부가세 연결", description = "전자세금계산서와 지출결의를 연결합니다.")
    @PostMapping("/apply")
    public ResponseEntity<ApiResponse<Void>> updateVatApply(
            @Valid @RequestBody VatCnncPopupApplyRequest request) {
        vatCnncPopupService.updateVatApply(request);
        return ResponseEntity.ok(ApiResponse.success(null, "부가세 연결이 완료되었습니다."));
    }

    @Operation(summary = "부가세 연결 해제", description = "전자세금계산서와 지출결의 연결을 해제합니다.")
    @PostMapping("/unapply")
    public ResponseEntity<ApiResponse<Void>> updateVatUnapply(
            @Valid @RequestBody VatCnncPopupUnapplyRequest request) {
        vatCnncPopupService.updateVatUnapply(request);
        return ResponseEntity.ok(ApiResponse.success(null, "부가세 연결 해제가 완료되었습니다."));
    }

    /**
     * 이미 연결된 VAT 확인
     */
    @Operation(summary = "이미 연결된 VAT 확인", description = "해당 라인에 이미 전자세금계산서가 연결되어 있는지 확인합니다.")
    @GetMapping("/check-applied")
    public ResponseEntity<ApiResponse<Boolean>> checkVatAlreadyApplied(
            @RequestParam("invoiceLineId") String invoiceLineId) {
        boolean isApplied = vatCnncPopupService.checkVatAlreadyApplied(invoiceLineId);
        return ResponseEntity.ok(ApiResponse.success(isApplied));
    }

    /**
     * 고아 VAT 정리
     */
    @Operation(summary = "고아 VAT 정리", description = "지출결의는 삭제됐는데 VAT는 남아있는 경우 정리합니다.")
    @PostMapping("/cleanup-orphan")
    public ResponseEntity<ApiResponse<Integer>> cleanupOrphanVat() {
        int cleanedCount = vatCnncPopupService.cleanupOrphanVat();
        return ResponseEntity.ok(ApiResponse.success(cleanedCount, cleanedCount + "건의 고아 VAT가 정리되었습니다."));
    }
}

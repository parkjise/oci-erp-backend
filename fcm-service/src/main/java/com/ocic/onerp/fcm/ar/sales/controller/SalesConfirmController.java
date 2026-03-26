/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmController.java (fcm-service)
 * 설명        : 매출 확정 API 컨트롤러
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesConfirmCreditListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesConfirmListResponse;
import com.ocic.onerp.fcm.ar.sales.service.SalesConfirmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "매출 확정 API", description = "매출 확정(SalesConfirm)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SalesConfirmController {

    private final SalesConfirmService salesConfirmService;

    /**
     * 매출 확정 리스트 조회
     */
    @Operation(summary = "매출 확정 리스트 조회", description = "매출 확정 리스트를 조회합니다.")
    @GetMapping("/selectSalesConfirmList")
    public ResponseEntity<ApiResponse<List<SalesConfirmListResponse>>> selectSalesConfirmList(
            @ModelAttribute SalesConfirmSrchRequest request) {
        List<SalesConfirmListResponse> result = salesConfirmService.selectSalesConfirmList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * Credit 리스트 조회
     */
    @Operation(summary = "Credit 리스트 조회", description = "Credit 리스트를 조회합니다.")
    @GetMapping("/selectCreditList")
    public ResponseEntity<ApiResponse<List<SalesConfirmCreditListResponse>>> selectCreditList(
            @ModelAttribute SalesConfirmCreditListSrchRequest request) {
        List<SalesConfirmCreditListResponse> result = salesConfirmService.selectCreditList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * Credit 확정일 저장
     */
    @Operation(summary = "Credit 확정일 저장", description = "Credit 확정일을 저장합니다.")
    @PostMapping("/updateCreditDate")
    public ResponseEntity<ApiResponse<Void>> updateCreditDate(
            @Valid @RequestBody SalesConfirmUpdateCreditDateRequest request) {
        salesConfirmService.updateCreditDate(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Credit 확정일이 저장되었습니다."));
    }

    /**
     * 전표 삭제 (프로시저 호출 API)
     */
    @Operation(summary = "전표 삭제", description = "매출 확정 전표를 삭제합니다. (프로시저: P_DEL_SALES_SLIP)")
    @PostMapping("/deleteGlSlip")
    public ResponseEntity<ApiResponse<Void>> deleteGlSlip(
            @Valid @RequestBody SalesConfirmDeleteGlSlipRequest request) {
        salesConfirmService.deleteGlSlip(request);
        return ResponseEntity.ok(ApiResponse.success(null, "전표가 삭제되었습니다."));
    }

    /**
     * 전표 생성 (프로시저 호출 API)
     */
    @Operation(summary = "전표 생성", description = "매출 확정 전표를 생성합니다. (프로시저: P_CRT_SALES_SLIP)")
    @PostMapping("/makeSlip")
    public ResponseEntity<ApiResponse<Long>> makeSlip(
            @Valid @RequestBody SalesConfirmMakeSlipRequest request) {
        Long slpHeaderId = salesConfirmService.makeSlip(request);
        return ResponseEntity.ok(ApiResponse.success(slpHeaderId, "전표가 생성되었습니다."));
    }

    /**
     * 이관 취소 (프로시저 호출 API)
     */
    @Operation(summary = "이관 취소", description = "매출 확정 이관을 취소합니다. (프로시저: P_DEL_SALES_INV)")
    @PostMapping("/cancelTransfer")
    public ResponseEntity<ApiResponse<Void>> cancelTransfer(
            @Valid @RequestBody SalesConfirmCancelTransferRequest request) {
        salesConfirmService.cancelTransfer(request);
        return ResponseEntity.ok(ApiResponse.success(null, "이관이 취소되었습니다."));
    }
}

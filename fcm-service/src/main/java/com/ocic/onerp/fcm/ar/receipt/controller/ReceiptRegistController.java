/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistController.java (fcm-service)
 * 설명        : 수금 등록 API 컨트롤러
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.controller;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistSrchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistSaveRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptApprovalRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistListResponse;
import com.ocic.onerp.fcm.ar.receipt.service.ReceiptRegistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "수금 등록 API", description = "수금 등록(ReceiptRegist)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/receipt-regist")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ReceiptRegistController {

    private final ReceiptRegistService receiptRegistService;

    /**
     * 수금 등록 목록 조회
     */
    @Operation(summary = "수금 등록 목록 조회", description = "검색조건에 맞는 수금 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<ReceiptRegistListResponse>>> selectReceiptRegistList(
            @Valid @RequestBody ReceiptRegistSrchRequest request) {
        List<ReceiptRegistListResponse> result = receiptRegistService.selectReceiptRegistList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수금 상세 목록 조회
     */
    @Operation(summary = "수금 상세 목록 조회", description = "수금 ID에 해당하는 상세(정산) 목록을 조회합니다.")
    @GetMapping("/details")
    public ResponseEntity<ApiResponse<List<ReceiptRegistDetailResponse>>> selectReceiptDetailList(
            @RequestParam("receiptId") Long receiptId,
            @RequestParam(value = "officeId", required = false) String officeId) {
        List<ReceiptRegistDetailResponse> result = receiptRegistService.selectReceiptDetailList(receiptId, officeId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수금 정보 저장 (헤더 + 상세)
     */
    @Operation(summary = "수금 정보 저장", description = "수금 헤더와 상세 정보를 저장(생성/수정/삭제)합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveReceipt(
            @Valid @RequestBody ReceiptRegistSaveRequest request) {
        receiptRegistService.saveReceipt(request);
        return ResponseEntity.ok(ApiResponse.success(null, "수금 정보가 저장되었습니다."));
    }

    /**
     * 수금 전표 생성
     */
    @Operation(summary = "수금 전표 생성", description = "수금 정보를 바탕으로 회계 전표를 생성합니다.")
    @PostMapping("/slip")
    public ResponseEntity<ApiResponse<Map<String, Object>>> createReceiptSlip(
            @RequestParam("receiptId") Long receiptId) {
        Map<String, Object> result = receiptRegistService.createReceiptSlip(receiptId);
        return ResponseEntity.ok(ApiResponse.success(result, "전표가 생성되었습니다."));
    }

    /**
     * 수금 전표 삭제
     */
    @Operation(summary = "수금 전표 삭제", description = "생성된 회계 전표를 삭제합니다.")
    @PostMapping("/slip/cancel")
    public ResponseEntity<ApiResponse<Void>> deleteReceiptSlip(
            @RequestParam("accSlpId") Long accSlpId) {
        receiptRegistService.deleteReceiptSlip(accSlpId);
        return ResponseEntity.ok(ApiResponse.success(null, "전표가 삭제되었습니다."));
    }

    /**
     * 수금 결재 상신 (Simulation)
     */
    @Operation(summary = "수금 결재 상신", description = "수금 건에 대해 전자결재를 상신합니다.")
    @PostMapping("/approval")
    public ResponseEntity<ApiResponse<Void>> approveReceipt(
            @Valid @RequestBody ReceiptApprovalRequest request) {
        receiptRegistService.approveReceipt(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

}

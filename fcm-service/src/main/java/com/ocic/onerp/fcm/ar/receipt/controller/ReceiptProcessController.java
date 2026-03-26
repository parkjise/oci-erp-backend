/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptProcessController.java (fcm-service)
 * 설명        : 수금처리 Controller
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessSaveRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessUpdateRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptProcessDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.service.ReceiptProcessService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "수금처리 API", description = "수금처리(은행계좌 입금정보)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/receipt-process")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ReceiptProcessController {

    private final ReceiptProcessService receiptProcessService;

    /**
     * 수금처리 리스트 조회
     */
    @Operation(summary = "수금처리 리스트 조회", description = "수금처리 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<ReceiptProcessDetailResponse>>> selectReceiptProcessList(
            @Valid @RequestBody ReceiptProcessSearchRequest request) {
        List<ReceiptProcessDetailResponse> result = receiptProcessService.selectReceiptProcessList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수금자료 생성
     */
    @Operation(summary = "수금자료 생성", description = "수금자료를 생성합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveReceiptProcess(
            @Valid @RequestBody ReceiptProcessSaveRequest request) {
        receiptProcessService.saveReceiptProcess(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 수금처리 제외/제외취소
     */
    @Operation(summary = "수금처리 제외/제외취소", description = "수금 대상 정보를 제외하거나 제외를 취소합니다.")
    @PostMapping("/exception")
    public ResponseEntity<ApiResponse<Void>> updateException(
            @Valid @RequestBody ReceiptProcessUpdateRequest request) {
        receiptProcessService.updateException(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

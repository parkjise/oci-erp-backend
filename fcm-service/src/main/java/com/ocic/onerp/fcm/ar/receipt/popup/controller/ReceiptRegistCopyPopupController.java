/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistCopyPopupController.java (fcm-service)
 * 설명        : 수금등록 복사 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.ReceiptRegistCopyPopupRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.ReceiptRegistCopyPopupResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.service.ReceiptRegistCopyPopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "수금등록 복사 팝업 API", description = "수금등록 복사 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ReceiptRegistCopyPopupController {

    private final ReceiptRegistCopyPopupService receiptRegistCopyPopupService;

    /**
     * 수금 정보 복사
     */
    @Operation(summary = "수금 정보 복사", description = "기존 수금 정보를 바탕으로 새로운 수금 정보를 생성합니다.")
    @PostMapping("/copy")
    public ResponseEntity<ApiResponse<ReceiptRegistCopyPopupResponse>> copyReceipt(
            @Valid @RequestBody ReceiptRegistCopyPopupRequest request) {
        ReceiptRegistCopyPopupResponse response = receiptRegistCopyPopupService.copyReceipt(request);
        return ResponseEntity.ok(ApiResponse.success(response, "수금 정보가 복사되었습니다."));
    }
}

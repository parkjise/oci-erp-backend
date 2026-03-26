package com.ocic.onerp.fcm.ar.receipt.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptInqireSearchResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptInqireSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.service.ReceiptInqireService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "수금내역 조회", description = "수금내역 조회")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/receiptInqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ReceiptInqireController {

    private final ReceiptInqireService receiptInqireService;
    /**
     * 수금처리 리스트 조회
     */
    @Operation(summary = "수금내역 리스트 조회", description = "수금 내역 목록을 조회함.")
    @PostMapping("/selectReceiptInqire")
    public ResponseEntity<ApiResponse<List<ReceiptInqireSearchResponse>>> selectReceiptInqireList(
            @Valid @RequestBody ReceiptInqireSearchRequest request) {
        List<ReceiptInqireSearchResponse> result = receiptInqireService.selectReceiptInqireList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

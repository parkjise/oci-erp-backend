/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptAtmcApplyController.java (fcm-service)
 * 설명        : 수금 자동Apply Controller
 * 변경이력    :
 * - 2026.01.20 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptAtmcApplyProcedureRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptAtmcApplySearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptAtmcApplyDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.service.ReceiptAtmcApplyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "수금 자동Apply", description = "Receipt Automatic Apply API")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/receipt-atmc-apply")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ReceiptAtmcApplyController {

    private final ReceiptAtmcApplyService service;

    /**
     * 수금 자동Apply 목록 조회
     */
    @Operation(summary = "수금 자동Apply 목록 조회")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<ReceiptAtmcApplyDetailResponse>>> selectReceiptAtmcApplyList(
            @Valid @RequestBody ReceiptAtmcApplySearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectReceiptAtmcApplyList(request)));
    }

    /**
     * 수금 자동Apply 생성 (Apply)
     */
    @Operation(summary = "수금 자동Apply 생성")
    @PostMapping("/apply")
    public ResponseEntity<ApiResponse<Void>> createApply(@Valid @RequestBody ReceiptAtmcApplyProcedureRequest request,
            Principal principal) {
        if (principal != null) {
            request.setUserId(principal.getName());
        }
        service.createApply(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

}

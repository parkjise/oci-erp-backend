package com.ocic.onerp.fcm.ar.taxinvoice.controller;

import java.util.List;

import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptInqireSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptInqireSearchResponse;
import com.ocic.onerp.fcm.ar.receipt.service.ReceiptInqireService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.taxinvoice.dto.request.PartnerEmailInqireRequest;
import com.ocic.onerp.fcm.ar.taxinvoice.dto.response.PartnerEmailInqireResponse;
import com.ocic.onerp.fcm.ar.taxinvoice.service.PartnerEmailInqireService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "거래처 메일 목록 조회", description = "거래처 메일 목록 조회")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/taxinvoice/partnerEmailInqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PartnerEmailInqireController {
    private final PartnerEmailInqireService PartnerEmailInqireService;
    /**
     * 거래처 메일 목록 조회
     */
    @Operation(summary = "거래처 메일 목록 조회", description = "거래처 메일 목록 조회함.")
    @PostMapping("/selectPartnerEmailInqire")
    public ResponseEntity<ApiResponse<List<PartnerEmailInqireResponse>>> selectPartnerEmailInqire(
            @Valid @RequestBody PartnerEmailInqireRequest request) {
        List<PartnerEmailInqireResponse> result = PartnerEmailInqireService.selectPartnerEmailInqire(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

/*
 * Project     : ONERP
 * File Name   : ErnCalcInputController.java
 * Description : 수익률재계산 입력 Controller
 * AS-IS Ref   : W_TR_BA204E0 (PB), TRAC108E0Controller (Java)
 * History     :
 * - 2026.03.19 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.request.ErnCalcInputSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.ErnCalcInputSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.ErnCalcInputDetailResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.ErnCalcInputListResponse;
import com.ocic.onerp.tr.deposit.deposit.service.ErnCalcInputService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "수익률재계산 입력", description = "수익률재계산 입력 API")
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/tr/deposit/deposit")
@RequiredArgsConstructor
public class ErnCalcInputController {

    private final ErnCalcInputService ernCalcInputService;

    /**
     * 목록 조회
     */
    @Operation(summary = "수익률재계산 목록 조회", description = "CTR_DEPOSIT 목록 조회 (w_slip_id IS NULL)")
    @GetMapping("/selectErnCalcInputList")
    public ResponseEntity<ApiResponse<List<ErnCalcInputListResponse>>> selectList(
            @ModelAttribute ErnCalcInputSearchRequest request) {
        List<ErnCalcInputListResponse> result = ernCalcInputService.selectList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 상세 조회
     */
    @Operation(summary = "수익률재계산 상세 조회", description = "deposit_id 기준 상세 조회")
    @GetMapping("/selectErnCalcInputDetail")
    public ResponseEntity<ApiResponse<ErnCalcInputDetailResponse>> selectDetail(
            @RequestParam Long depositId) {
        ErnCalcInputDetailResponse result = ernCalcInputService.selectDetail(depositId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 저장
     */
    @Operation(summary = "수익률재계산 저장", description = "편집 가능 필드만 UPDATE")
    @PostMapping("/saveErnCalcInput")
    public ResponseEntity<ApiResponse<Void>> save(
            @RequestBody ErnCalcInputSaveRequest request) {
        ernCalcInputService.save(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

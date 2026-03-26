/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCodeRegistController.java
 * 설명        : 부가세코드등록 API 컨트롤러 (AS-IS ACAC106E0Controller TO-BE 변환)
 * 변경이력    :
 * - 2026-01-21 : 박지연
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;

import com.ocic.onerp.fcm.md.other.dto.request.VatCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.VatCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.VatCodeRegistListResponse;
import com.ocic.onerp.fcm.md.other.service.VatCodeRegistService;
import jakarta.validation.Valid;
import jakarta.servlet.http.HttpServletRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/fcm/md/other/VatCodeRegist")
@Tag(name = "부가세코드등록 API", description = "부가세코드등록(세금코드) 조회/저장 작업을 수행합니다.")
public class VatCodeRegistController {

    private final VatCodeRegistService vatCodeRegistService;

    /**
     * 부가세코드등록 목록 조회
     * AS-IS: /ac/ac/ACAC106E0/selectListMain (dma_search -> dlt_main)
     */
    @Operation(summary = "부가세코드등록 목록 조회", description = "검색 조건에 맞는 부가세코드등록 목록을 조회합니다.")
    @PostMapping("/selectVatCodeRegistList")
    public ResponseEntity<ApiResponse<List<VatCodeRegistListResponse>>> selectVatCodeRegistList(
            @Valid @RequestBody VatCodeRegistSrchRequest request) {

        List<VatCodeRegistListResponse> result = vatCodeRegistService.selectVatCodeRegistList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 부가세코드등록 저장 (생성 / 수정 / 삭제)
     * AS-IS: /ac/ac/ACAC106E0/saveMain (dlt_main + audit)
     */
    @Operation(summary = "부가세코드등록 저장", description = "부가세코드등록 데이터를 저장(생성/수정/삭제)합니다.")
    @PostMapping("/saveVatCodeRegist")
    public ResponseEntity<ApiResponse<Void>> saveVatCodeRegist(
            HttpServletRequest httpServletRequest,
            @Valid @RequestBody VatCodeRegistSaveRequest request) {

        vatCodeRegistService.saveVatCodeRegist(httpServletRequest, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

}

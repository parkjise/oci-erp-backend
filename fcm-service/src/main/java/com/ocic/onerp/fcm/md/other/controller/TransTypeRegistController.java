/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeRegistController.java
 * 설명        : 거래유형 등록 API 컨트롤러
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.TransTypeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.TransTypeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.TransTypeRegistResponse;
import com.ocic.onerp.fcm.md.other.service.TransTypeRegistService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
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
@Tag(name = "거래유형 등록", description = "거래유형 등록 API")
@RequestMapping("/fcm/md/other/transTypeRegist")
public class TransTypeRegistController {

    private final TransTypeRegistService transTypeRegistService;

    /**
     * 거래유형 등록 목록 조회
     * AS-IS: /ar/aa/ARAA101E0/selectListHeader
     */
    @Operation(summary = "거래유형 등록 목록 조회", description = "거래유형 등록 목록을 조회합니다.")
    @PostMapping("/selectListHeader")
    public ResponseEntity<ApiResponse<List<TransTypeRegistResponse>>> selectListHeader(
            @Valid @RequestBody TransTypeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(transTypeRegistService.selectListHeader(request))
        );
    }

    /**
     * 거래유형 등록 저장
     * AS-IS: /ar/aa/ARAA101E0/saveHeader
     */
    @Operation(summary = "거래유형 등록 저장", description = "거래유형 등록 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveHeader")
    public ResponseEntity<ApiResponse<Void>> saveHeader(
            HttpServletRequest req,
            @Valid @RequestBody TransTypeRegistSaveRequest request) {
        transTypeRegistService.saveHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}


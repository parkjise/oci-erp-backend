/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EtcCodeRegistController.java
 * 설명        : 기타코드등록 API 컨트롤러
 * 변경이력    :
 * - 2026.01.21 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.EtcCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.EtcCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.EtcCodeRegistListResponse;
import com.ocic.onerp.fcm.md.other.service.EtcCodeRegistService;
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
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/fcm/md/other/etcCodeRegist")
@Tag(name = "기타코드등록 API", description = "기타코드등록 조회/저장 API")
public class EtcCodeRegistController {

    private final EtcCodeRegistService etcCodeRegistService;

    /**
     * 기타코드등록 목록 조회
     * AS-IS: /ac/ac/ACAC107E0/selectListMain
     */
    @Operation(summary = "기타코드등록 목록 조회")
    @PostMapping("/selectEtcCodeRegistList")
    public ResponseEntity<ApiResponse<List<EtcCodeRegistListResponse>>> selectEtcCodeRegistList(
            @RequestBody EtcCodeRegistSrchRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(etcCodeRegistService.selectEtcCodeRegistList(request))
        );
    }

    /**
     * 기타코드등록 저장 (생성/수정/삭제)
     * AS-IS: /ac/ac/ACAC107E0/saveMain
     */
    @Operation(summary = "기타코드등록 저장")
    @PostMapping("/saveEtcCodeRegist")
    public ResponseEntity<ApiResponse<Void>> saveEtcCodeRegist(
            HttpServletRequest req,
            @Valid @RequestBody EtcCodeRegistSaveRequest request) {

        etcCodeRegistService.saveEtcCodeRegist(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MaturityDateConfirmController.java (fcm-service)
 * 설명        : 만기일자확정 입력 API 컨트롤러
 * 변경이력    :
 * - 2026.03.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmSaveRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmSrchRequest;
import com.ocic.onerp.tr.notes.notespayable.service.MaturityDateConfirmService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 만기일자확정 입력 API 컨트롤러
 *
 * <pre>
 * URI 설계 원칙 (SlipRegistController 참조):
 *   - GET  /tr/notes/payable/maturity-date-confirm/list  : 만기일자확정 목록 조회
 *   - POST /tr/notes/payable/maturity-date-confirm/save  : 만기일자확정 일괄 저장
 * </pre>
 */
@Tag(name = "만기일자확정 입력 API", description = "지급어음 만기일자확정 입력에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/tr/notes/payable/maturity-date-confirm")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class MaturityDateConfirmController {

    private final MaturityDateConfirmService maturityDateConfirmService;

    /**
     * 만기일자확정 목록 조회
     */
    @Operation(summary = "만기일자확정 목록 조회", description = "검색조건에 맞는 지급어음 만기일자확정 목록을 조회합니다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<MaturityDateConfirmResponse>>> selectMaturityDateConfirmList(
            @Valid @ModelAttribute MaturityDateConfirmSrchRequest request) {
        List<MaturityDateConfirmResponse> result = maturityDateConfirmService.selectMaturityDateConfirmList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 만기일자확정 일괄 저장
     */
    @Operation(summary = "만기일자확정 일괄 저장", description = "선택된 지급어음의 만기일자 및 확정여부를 일괄 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveMaturityDateConfirmList(
            @Valid @RequestBody MaturityDateConfirmSaveRequest request) {
        maturityDateConfirmService.saveMaturityDateConfirmList(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

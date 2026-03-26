/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppApprovalLineController.java (appr-service)
 * 설명        : 즐겨찾기 결재선 관리 API 컨트롤러
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Clean Code, Swagger, Korean Comments)
 */
package com.ocic.onerp.appr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.appr.dto.AppApprovalLineDto;
import com.ocic.onerp.appr.service.AppApprovalLineService;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "즐겨찾기 결재선 API", description = "사용자가 자주 사용하는 결재선(즐겨찾기)에 대한 등록, 조회, 수정 기능을 제공합니다.")
@Slf4j
@RestController
@RequestMapping("/appr/approval-lines")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AppApprovalLineController {

    private final AppApprovalLineService appApprovalLineService;

    @Operation(summary = "나의 결재선 목록 조회", description = "로그인한 사용자의 즐겨찾기 결재선 목록을 조회합니다.")
    @GetMapping
    public ResponseEntity<ApiResponse<List<AppApprovalLineDto>>> selectMyApprovalLineList(
            @Parameter(hidden = true) @RequestHeader(name = "X-User-Id", required = false) String userId,
            @Parameter(description = "결재선 명칭 검색어") @RequestParam(name = "lineName", required = false) String lineName) {
        
        return ResponseEntity.ok(ApiResponse.success(appApprovalLineService.selectMyApprovalLineList(userId, lineName)));
    }

    @Operation(summary = "결재선 상세 조회", description = "결재선 ID로 상세 정보(결재자 목록 포함)를 조회합니다.")
    @GetMapping("/{lineId}")
    public ResponseEntity<ApiResponse<AppApprovalLineDto>> selectApprovalLineDetail(
            @Parameter(description = "결재선 ID") @PathVariable(name = "lineId") Long lineId) {
        return ResponseEntity.ok(ApiResponse.success(appApprovalLineService.selectApprovalLineDetail(lineId)));
    }

    @Operation(summary = "결재선 저장", description = "즐겨찾기 결재선을 신규 등록, 수정 또는 삭제합니다.")
    @PostMapping
    public ResponseEntity<ApiResponse<Long>> saveApprovalLine(
            @Parameter(hidden = true) @RequestHeader(name = "X-User-Id", required = false) String userId,
            @Valid @RequestBody AppApprovalLineDto lineDto) {

        if (lineDto.getOwnerGuid() == null && userId != null) {
            lineDto.setOwnerGuid(userId);
        }

        return ResponseEntity.ok(ApiResponse.success(appApprovalLineService.saveApprovalLine(lineDto)));
    }

    @Operation(summary = "결재선 명칭 수정", description = "결재선 명칭만 수정합니다.")
    @PutMapping("/name")
    public ResponseEntity<ApiResponse<Void>> updateLineName(
            @RequestBody AppApprovalLineDto lineDto) {
        appApprovalLineService.updateLineName(lineDto);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

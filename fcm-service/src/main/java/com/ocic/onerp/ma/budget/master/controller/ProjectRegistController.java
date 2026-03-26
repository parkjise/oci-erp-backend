/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistController.java
 * 설명        : 프로젝트 등록 API 컨트롤러
 * AS-IS      : ACAC108E0Controller
 * 변경이력    :
 * - 2026.02.11 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistCostCodeSrchRequest;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistSaveRequest;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistSrchRequest;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistCostCodeListResponse;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistListResponse;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistTreeResponse;
import com.ocic.onerp.ma.budget.master.service.ProjectRegistService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "프로젝트 등록", description = "프로젝트 등록 API")
@RequestMapping("/fcm/ma/budget/master/ProjectRegist")
public class ProjectRegistController {

    private final ProjectRegistService projectRegistService;

    /**
     * 프로젝트 트리 조회
     * AS-IS: /ac/ac/ACAC108E0/selectListTree
     */
    @Operation(summary = "프로젝트 트리 조회", description = "프로젝트 트리 계층 목록을 조회합니다.")
    @GetMapping("/selectListTree")
    public ResponseEntity<ApiResponse<List<ProjectRegistTreeResponse>>> selectListTree(
            @Valid @ModelAttribute ProjectRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(projectRegistService.selectListTree(request))
        );
    }

    /**
     * 프로젝트 목록 조회
     * AS-IS: /ac/ac/ACAC108E0/selectListHeader
     */
    @Operation(summary = "프로젝트 목록 조회", description = "프로젝트 목록을 조회합니다.")
    @GetMapping("/selectListHeader")
    public ResponseEntity<ApiResponse<List<ProjectRegistListResponse>>> selectListHeader(
            @Valid @ModelAttribute ProjectRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(projectRegistService.selectListHeader(request))
        );
    }

    /**
     * 공정코드 목록 조회
     * AS-IS: /ac/ac/ACAC108E0/selectCostCodeList
     */
    @Operation(summary = "공정코드 목록 조회", description = "공정코드 목록을 조회합니다.")
    @GetMapping("/selectCostCodeList")
    public ResponseEntity<ApiResponse<List<ProjectRegistCostCodeListResponse>>> selectCostCodeList(
            @Valid @ModelAttribute ProjectRegistCostCodeSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(projectRegistService.selectCostCodeList(request))
        );
    }

    /**
     * 프로젝트 저장 (생성/수정/삭제)
     * AS-IS: /ac/ac/ACAC108E0/saveHeader
     */
    @Operation(summary = "프로젝트 저장", description = "프로젝트 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveHeader")
    public ResponseEntity<ApiResponse<Void>> saveHeader(
            HttpServletRequest req,
            @Valid @RequestBody ProjectRegistSaveRequest request) {
        projectRegistService.saveHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}


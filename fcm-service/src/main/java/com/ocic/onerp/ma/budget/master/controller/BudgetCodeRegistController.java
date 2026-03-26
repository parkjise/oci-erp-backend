/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistController.java
 * 설명        : 예산코드 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.ma.budget.master.dto.request.*;
import com.ocic.onerp.ma.budget.master.dto.response.*;
import com.ocic.onerp.ma.budget.master.service.BudgetCodeRegistService;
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
@Tag(name = "예산코드 등록", description = "예산코드 등록 API")
@RequestMapping("/fcm/ma/budget/master/BudgetCodeRegist")
public class BudgetCodeRegistController {

    private final BudgetCodeRegistService budgetCodeRegistService;

    /**
     * 부서 계층 조회
     * AS-IS: /bg/aa/BGAA101E0/selectDeptHier
     */
    @Operation(summary = "부서 계층 조회", description = "부서 계층 목록을 조회합니다.")
    @GetMapping("/selectDeptHier")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistHierResponse>>> selectDeptHier(
            @Valid @ModelAttribute BudgetCodeRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectDeptHier(request))
        );
    }

    /**
     * 계정 계층 조회
     * AS-IS: /bg/aa/BGAA101E0/selectAcctHier
     */
    @Operation(summary = "계정 계층 조회", description = "계정 계층 목록을 조회합니다.")
    @GetMapping("/selectAcctHier")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistHierResponse>>> selectAcctHier(
            @Valid @ModelAttribute BudgetCodeRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectAcctHier(request))
        );
    }

    /**
     * 프로젝트 계층 조회
     * AS-IS: /bg/aa/BGAA101E0/selectProjectHier
     */
    @Operation(summary = "프로젝트 계층 조회", description = "프로젝트 계층 목록을 조회합니다.")
    @GetMapping("/selectProjectHier")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistHierResponse>>> selectProjectHier(
            @Valid @ModelAttribute BudgetCodeRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectProjectHier(request))
        );
    }

    /**
     * 기간 계층 조회
     * AS-IS: /bg/aa/BGAA101E0/selectPeriodHier
     */
    @Operation(summary = "기간 계층 조회", description = "기간 계층 목록을 조회합니다.")
    @GetMapping("/selectPeriodHier")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistHierResponse>>> selectPeriodHier(
            @Valid @ModelAttribute BudgetCodeRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectPeriodHier(request))
        );
    }

    /**
     * 부서 탭 목록 조회
     * AS-IS: /bg/aa/BGAA101E0/selectListTabDept
     */
    @Operation(summary = "부서 탭 목록 조회", description = "부서 탭 목록을 조회합니다.")
    @GetMapping("/selectListTabDept")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistDeptListResponse>>> selectListTabDept(
            @Valid @ModelAttribute BudgetCodeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectListTabDept(request))
        );
    }

    /**
     * 계정 탭 목록 조회
     * AS-IS: /bg/aa/BGAA101E0/selectListTabAccount
     */
    @Operation(summary = "계정 탭 목록 조회", description = "계정 탭 목록을 조회합니다.")
    @GetMapping("/selectListTabAccount")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistAccountListResponse>>> selectListTabAccount(
            @Valid @ModelAttribute BudgetCodeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectListTabAccount(request))
        );
    }

    /**
     * 프로젝트 탭 목록 조회
     * AS-IS: /bg/aa/BGAA101E0/selectListTabProject
     */
    @Operation(summary = "프로젝트 탭 목록 조회", description = "프로젝트 탭 목록을 조회합니다.")
    @GetMapping("/selectListTabProject")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistProjectListResponse>>> selectListTabProject(
            @Valid @ModelAttribute BudgetCodeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectListTabProject(request))
        );
    }

    /**
     * 기간 탭 목록 조회
     * AS-IS: /bg/aa/BGAA101E0/selectListTabPeriod
     */
    @Operation(summary = "기간 탭 목록 조회", description = "기간 탭 목록을 조회합니다.")
    @GetMapping("/selectListTabPeriod")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistPeriodListResponse>>> selectListTabPeriod(
            @Valid @ModelAttribute BudgetCodeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectListTabPeriod(request))
        );
    }

    /**
     * 미할당부서 탭 목록 조회
     * AS-IS: /bg/aa/BGAA101E0/selectListTabUnassigned
     */
    @Operation(summary = "미할당부서 탭 목록 조회", description = "미할당부서 탭 목록을 조회합니다.")
    @GetMapping("/selectListTabUnassigned")
    public ResponseEntity<ApiResponse<List<BudgetCodeRegistUnassignedListResponse>>> selectListTabUnassigned(
            @Valid @ModelAttribute BudgetCodeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCodeRegistService.selectListTabUnassigned(request))
        );
    }

    /**
     * 부서 저장
     * AS-IS: /bg/aa/BGAA101E0/saveDeptHeader
     */
    @Operation(summary = "부서 저장", description = "부서 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveDeptHeader")
    public ResponseEntity<ApiResponse<Void>> saveDeptHeader(
            HttpServletRequest req,
            @Valid @RequestBody BudgetCodeRegistDeptSaveRequest request) {
        budgetCodeRegistService.saveDeptHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 계정 저장
     * AS-IS: /bg/aa/BGAA101E0/saveAccountHeader
     */
    @Operation(summary = "계정 저장", description = "계정 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveAccountHeader")
    public ResponseEntity<ApiResponse<Void>> saveAccountHeader(
            HttpServletRequest req,
            @Valid @RequestBody BudgetCodeRegistAccountSaveRequest request) {
        budgetCodeRegistService.saveAccountHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 프로젝트 저장
     * AS-IS: /bg/aa/BGAA101E0/saveProjectHeader
     */
    @Operation(summary = "프로젝트 저장", description = "프로젝트 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveProjectHeader")
    public ResponseEntity<ApiResponse<Void>> saveProjectHeader(
            HttpServletRequest req,
            @Valid @RequestBody BudgetCodeRegistProjectSaveRequest request) {
        budgetCodeRegistService.saveProjectHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 기간 저장
     * AS-IS: /bg/aa/BGAA101E0/savePeriodHeader
     */
    @Operation(summary = "기간 저장", description = "기간 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/savePeriodHeader")
    public ResponseEntity<ApiResponse<Void>> savePeriodHeader(
            HttpServletRequest req,
            @Valid @RequestBody BudgetCodeRegistPeriodSaveRequest request) {
        budgetCodeRegistService.savePeriodHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}


/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistController.java
 * 설명        : 예산통제 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.ma.budget.master.dto.request.*;
import com.ocic.onerp.ma.budget.master.dto.response.*;
import com.ocic.onerp.ma.budget.master.service.BudgetCtrlRegistService;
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
@Tag(name = "예산통제 등록", description = "예산통제 등록 API")
@RequestMapping("/fcm/ma/budget/master/BudgetCtrlRegist")
public class BudgetCtrlRegistController {

    private final BudgetCtrlRegistService budgetCtrlRegistService;

    /**
     * 부서 계층 조회
     * AS-IS: /bg/aa/BGAA102E0/selectDeptHier
     */
    @Operation(summary = "부서 계층 조회", description = "부서 계층 목록을 조회합니다.")
    @GetMapping("/selectDeptHier")
    public ResponseEntity<ApiResponse<List<BudgetCtrlRegistHierResponse>>> selectDeptHier(
            @Valid @ModelAttribute BudgetCtrlRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCtrlRegistService.selectDeptHier(request))
        );
    }

    /**
     * 계정 계층 조회
     * AS-IS: /bg/aa/BGAA102E0/selectAcctHier
     */
    @Operation(summary = "계정 계층 조회", description = "계정 계층 목록을 조회합니다.")
    @GetMapping("/selectAcctHier")
    public ResponseEntity<ApiResponse<List<BudgetCtrlRegistHierResponse>>> selectAcctHier(
            @Valid @ModelAttribute BudgetCtrlRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCtrlRegistService.selectAcctHier(request))
        );
    }

    /**
     * 프로젝트 계층 조회
     * AS-IS: /bg/aa/BGAA102E0/selectProjectHier
     */
    @Operation(summary = "프로젝트 계층 조회", description = "프로젝트 계층 목록을 조회합니다.")
    @GetMapping("/selectProjectHier")
    public ResponseEntity<ApiResponse<List<BudgetCtrlRegistHierResponse>>> selectProjectHier(
            @Valid @ModelAttribute BudgetCtrlRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCtrlRegistService.selectProjectHier(request))
        );
    }

    /**
     * 기간 계층 조회
     * AS-IS: /bg/aa/BGAA102E0/selectPeriodHier
     */
    @Operation(summary = "기간 계층 조회", description = "기간 계층 목록을 조회합니다.")
    @GetMapping("/selectPeriodHier")
    public ResponseEntity<ApiResponse<List<BudgetCtrlRegistHierResponse>>> selectPeriodHier(
            @Valid @ModelAttribute BudgetCtrlRegistHierSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCtrlRegistService.selectPeriodHier(request))
        );
    }

    /**
     * 예산통제 목록 조회
     * AS-IS: /bg/aa/BGAA102E0/selectListHeader
     */
    @Operation(summary = "예산통제 목록 조회", description = "예산통제 목록을 조회합니다.")
    @GetMapping("/selectListHeader")
    public ResponseEntity<ApiResponse<List<BudgetCtrlRegistListResponse>>> selectListHeader(
            @Valid @ModelAttribute BudgetCtrlRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCtrlRegistService.selectListHeader(request))
        );
    }

    /**
     * 예산통제 저장
     * AS-IS: /bg/aa/BGAA102E0/saveHeader
     */
    @Operation(summary = "예산통제 저장", description = "예산통제 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveHeader")
    public ResponseEntity<ApiResponse<Void>> saveHeader(
            HttpServletRequest req,
            @Valid @RequestBody BudgetCtrlRegistSaveRequest request) {
        budgetCtrlRegistService.saveHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 예산통제 단건 저장
     * AS-IS: /bg/aa/BGAA102E0/saveOne
     */
    @Operation(summary = "예산통제 단건 저장", description = "예산통제 정보를 단건 저장합니다 (수정).")
    @PostMapping("/saveOne")
    public ResponseEntity<ApiResponse<Integer>> saveOne(
            HttpServletRequest req,
            @Valid @RequestBody BudgetCtrlRegistData request) {
        int result = budgetCtrlRegistService.saveOne(req, request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 예산통제 시작
     * AS-IS: /bg/aa/BGAA102E0/clickBtn
     */
    @Operation(summary = "예산통제 시작", description = "예산통제 시작 프로시저를 호출합니다.")
    @PostMapping("/startControl")
    public ResponseEntity<ApiResponse<BudgetCtrlRegistStartCtlResponse>> startControl(
            @Valid @RequestBody BudgetCtrlRegistStartCtlRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(budgetCtrlRegistService.startControl(request))
        );
    }
}


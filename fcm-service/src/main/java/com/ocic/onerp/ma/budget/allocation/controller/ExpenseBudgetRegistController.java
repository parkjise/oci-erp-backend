/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistController.java
 * 설명        : 비용예산 등록 API 컨트롤러
 * 변경이력    :
 * - 2026.02.19 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.allocation.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.ma.budget.allocation.dto.request.*;
import com.ocic.onerp.ma.budget.allocation.dto.response.*;
import com.ocic.onerp.ma.budget.allocation.service.ExpenseBudgetRegistService;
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
@Tag(name = "비용예산 등록", description = "비용예산 등록 API")
@RequestMapping("/fcm/ma/budget/allocation/ExpenseBudgetRegist")
public class ExpenseBudgetRegistController {

    private final ExpenseBudgetRegistService expenseBudgetRegistService;

    /**
     * 초기화: 통제코드 조회 (주예산 + 비용예산)
     * AS-IS: /bg/aa/BGAB101E0/init
     * Frontend: GET /fcm/ma/budget/allocation/ExpenseBudgetRegist/init
     */
    @Operation(summary = "초기화 - 통제코드 조회", description = "페이지 초기 로드 시 주예산+비용예산 통제코드를 조회합니다.")
    @GetMapping("/init")
    public ResponseEntity<ApiResponse<ExpenseBudgetRegistInitResponse>> init(
            @Valid @ModelAttribute ExpenseBudgetRegistInitRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(expenseBudgetRegistService.init(request))
        );
    }

    /**
     * 통제코드 ID 조회
     * AS-IS: /bg/aa/BGAB101E0/selectBgCodeId
     * Frontend: GET /fcm/ma/budget/allocation/ExpenseBudgetRegist/selectBgCodeId
     */
    @Operation(summary = "통제코드 ID 조회", description = "통제코드 변경 시 BG_CODE_ID를 조회합니다.")
    @GetMapping("/selectBgCodeId")
    public ResponseEntity<ApiResponse<ExpenseBudgetRegistBgCodeIdResponse>> selectBgCodeId(
            @Valid @ModelAttribute ExpenseBudgetRegistBgCodeIdRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(expenseBudgetRegistService.selectBgCodeId(request))
        );
    }

    /**
     * 비용예산 목록 조회
     * AS-IS: /bg/aa/BGAB101E0/selectListHeader
     * Frontend: GET /fcm/ma/budget/allocation/ExpenseBudgetRegist/selectListHeader
     */
    @Operation(summary = "비용예산 목록 조회", description = "비용예산 등록 목록을 조회합니다.")
    @GetMapping("/selectListHeader")
    public ResponseEntity<ApiResponse<List<ExpenseBudgetRegistListResponse>>> selectListHeader(
            @Valid @ModelAttribute ExpenseBudgetRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(expenseBudgetRegistService.selectListHeader(request))
        );
    }

    /**
     * 통제코드 목록 조회 (비용예산용)
     * AS-IS: selectCommonList (CLASSIFY_ID=BG_CONTROL_ALL, AS_TYPE='E')
     * Frontend: GET /fcm/ma/budget/allocation/ExpenseBudgetRegist/selectControlCodeList
     */
    @Operation(summary = "통제코드 목록 조회", description = "비용예산용 통제코드 목록을 조회합니다.")
    @GetMapping("/selectControlCodeList")
    public ResponseEntity<ApiResponse<List<ExpenseBudgetRegistControlCodeResponse>>> selectControlCodeList(
            @Valid @ModelAttribute ExpenseBudgetRegistControlCodeRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(expenseBudgetRegistService.selectControlCodeList(request))
        );
    }

    /**
     * 연도복사 중복 확인
     * AS-IS: /bg/aa/BGAB101E0/selectCountInfo
     * Frontend: GET /fcm/ma/budget/allocation/ExpenseBudgetRegist/selectCountInfo
     */
    @Operation(summary = "연도복사 중복 확인", description = "연도복사 대상 년도에 기존 데이터가 있는지 확인합니다.")
    @GetMapping("/selectCountInfo")
    public ResponseEntity<ApiResponse<ExpenseBudgetRegistCountInfoResponse>> selectCountInfo(
            @Valid @ModelAttribute ExpenseBudgetRegistCountInfoRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(expenseBudgetRegistService.selectCountInfo(request))
        );
    }

    /**
     * 연도복사 실행
     * AS-IS: /bg/aa/BGAB101E0/copyCur
     * Frontend: POST /fcm/ma/budget/allocation/ExpenseBudgetRegist/copyCur
     */
    @Operation(summary = "연도복사 실행", description = "From년도 데이터를 To년도로 복사합니다.")
    @PostMapping("/copyCur")
    public ResponseEntity<ApiResponse<Void>> copyCur(
            HttpServletRequest req,
            @Valid @RequestBody ExpenseBudgetRegistCopyCurRequest request) {
        expenseBudgetRegistService.copyCur(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 비용예산 저장
     * AS-IS: /bg/aa/BGAB101E0/saveHeader
     * Frontend: POST /fcm/ma/budget/allocation/ExpenseBudgetRegist/saveHeader
     */
    @Operation(summary = "비용예산 저장", description = "비용예산 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveHeader")
    public ResponseEntity<ApiResponse<Void>> saveHeader(
            HttpServletRequest req,
            @Valid @RequestBody ExpenseBudgetRegistSaveRequest request) {
        expenseBudgetRegistService.saveHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}


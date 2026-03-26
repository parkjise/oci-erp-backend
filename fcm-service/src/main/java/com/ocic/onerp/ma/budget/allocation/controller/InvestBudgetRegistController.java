/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestBudgetRegistController.java
 * 설명        : 투자예산 등록 API 컨트롤러
 */
package com.ocic.onerp.ma.budget.allocation.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistBgCodeIdRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistControlCodeRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistInitRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistSaveRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistSrchRequest;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistBgCodeIdResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistControlCodeResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistInitResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistListResponse;
import com.ocic.onerp.ma.budget.allocation.service.InvestBudgetRegistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "투자예산 등록", description = "투자예산 등록 API")
@RequestMapping("/fcm/ma/budget/allocation/InvestBudgetRegist")
public class InvestBudgetRegistController {

    private final InvestBudgetRegistService investBudgetRegistService;

    @Operation(summary = "초기화 - 통제코드 조회", description = "투자예산 통제코드 초기값을 조회합니다.")
    @GetMapping("/init")
    public ResponseEntity<ApiResponse<InvestBudgetRegistInitResponse>> init(
            @Valid @ModelAttribute InvestBudgetRegistInitRequest request) {
        return ResponseEntity.ok(ApiResponse.success(investBudgetRegistService.init(request)));
    }

    @Operation(summary = "통제코드 ID 조회", description = "통제코드 변경 시 BG_CODE_ID를 조회합니다.")
    @GetMapping("/selectBgCodeId")
    public ResponseEntity<ApiResponse<InvestBudgetRegistBgCodeIdResponse>> selectBgCodeId(
            @Valid @ModelAttribute InvestBudgetRegistBgCodeIdRequest request) {
        return ResponseEntity.ok(ApiResponse.success(investBudgetRegistService.selectBgCodeId(request)));
    }

    @Operation(summary = "투자예산 목록 조회", description = "투자예산 등록 목록을 조회합니다.")
    @GetMapping("/selectListHeader")
    public ResponseEntity<ApiResponse<List<InvestBudgetRegistListResponse>>> selectListHeader(
            @Valid @ModelAttribute InvestBudgetRegistSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(investBudgetRegistService.selectListHeader(request)));
    }

    @Operation(summary = "통제코드 목록 조회", description = "투자예산용 통제코드 목록을 조회합니다.")
    @GetMapping("/selectControlCodeList")
    public ResponseEntity<ApiResponse<List<InvestBudgetRegistControlCodeResponse>>> selectControlCodeList(
            @Valid @ModelAttribute InvestBudgetRegistControlCodeRequest request) {
        return ResponseEntity.ok(ApiResponse.success(investBudgetRegistService.selectControlCodeList(request)));
    }

    @Operation(summary = "투자예산 저장", description = "투자예산 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveHeader")
    public ResponseEntity<ApiResponse<Void>> saveHeader(
            HttpServletRequest req,
            @Valid @RequestBody InvestBudgetRegistSaveRequest request) {
        investBudgetRegistService.saveHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

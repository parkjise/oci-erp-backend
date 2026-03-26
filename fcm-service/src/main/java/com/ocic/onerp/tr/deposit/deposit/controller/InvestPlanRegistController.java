/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanRegistController.java
 * 설명        : 투자계획수립 API 컨트롤러
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.request.InvestPlanCopyRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.InvestPlanHeaderSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.InvestPlanSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanDetailResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanHeaderResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanNewHeaderResponse;
import com.ocic.onerp.tr.deposit.deposit.service.InvestPlanRegistService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 투자계획수립 API 컨트롤러
 */
@Tag(name = "투자계획수립 API", description = "투자계획수립 등록 및 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/deposit/deposit")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class InvestPlanRegistController {

    private final InvestPlanRegistService investPlanRegistService;

    /**
     * 헤더 목록 조회
     */
    @Operation(summary = "헤더 목록 조회", description = "검색 조건에 맞는 투자계획 헤더 목록을 조회합니다.")
    @GetMapping("/selectHeaderList")
    public ResponseEntity<ApiResponse<List<InvestPlanHeaderResponse>>> selectHeaderList(
            @Valid @ModelAttribute InvestPlanHeaderSearchRequest request) {
        List<InvestPlanHeaderResponse> result = investPlanRegistService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 단건 헤더 조회 (폼용)
     */
    @Operation(summary = "단건 헤더 조회", description = "특정 투자계획의 헤더 정보를 조회합니다.")
    @GetMapping("/selectHeader")
    public ResponseEntity<ApiResponse<InvestPlanHeaderResponse>> selectHeader(
            @Parameter(description = "투자계획 ID") @RequestParam Long investId,
            @Parameter(description = "회사 ID") @RequestParam String officeId) {
        InvestPlanHeaderResponse result = investPlanRegistService.selectHeader(investId, officeId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 상세 목록 조회
     */
    @Operation(summary = "상세 목록 조회", description = "특정 투자계획의 상세 목록을 조회합니다.")
    @GetMapping("/selectDetailList")
    public ResponseEntity<ApiResponse<List<InvestPlanDetailResponse>>> selectDetailList(
            @Parameter(description = "투자계획 ID") @RequestParam Long investId) {
        List<InvestPlanDetailResponse> result = investPlanRegistService.selectDetailList(investId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 신규 헤더 정보 조회 (ID 채번 + 작성일 + 작성번호)
     */
    @Operation(summary = "신규 헤더 정보 조회", description = "투자계획 ID 채번, 오늘 날짜, 작성번호를 조회합니다.")
    @GetMapping("/selectNextHeaderInfo")
    public ResponseEntity<ApiResponse<InvestPlanNewHeaderResponse>> selectNextHeaderInfo(
            @Parameter(description = "회사 ID") @RequestParam String officeId) {
        InvestPlanNewHeaderResponse result = investPlanRegistService.selectNextHeaderInfo(officeId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 저장 (헤더 + 상세)
     */
    @Operation(summary = "투자계획 저장", description = "투자계획 헤더 및 상세 정보를 저장합니다. 상세에서 selected='Y'인 경우 투자실행이 자동 수행됩니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> save(
            @Valid @RequestBody InvestPlanSaveRequest request) {
        investPlanRegistService.save(request);
        return ResponseEntity.ok(ApiResponse.success(null, "투자계획이 성공적으로 저장되었습니다."));
    }

    /**
     * 헤더 삭제 (헤더 + 상세 일괄)
     */
    @Operation(summary = "투자계획 삭제", description = "투자계획 헤더와 상세를 일괄 삭제합니다.")
    @PostMapping("/deleteHeader")
    public ResponseEntity<ApiResponse<Void>> deleteHeader(
            @Parameter(description = "투자계획 ID") @RequestParam Long investId) {
        investPlanRegistService.deleteHeader(investId);
        return ResponseEntity.ok(ApiResponse.success(null, "투자계획이 성공적으로 삭제되었습니다."));
    }

    /**
     * 문서 복사
     */
    @Operation(summary = "문서 복사", description = "기존 투자계획을 복사하여 새 문서를 생성합니다.")
    @PostMapping("/copyDocument")
    public ResponseEntity<ApiResponse<InvestPlanNewHeaderResponse>> copyDocument(
            @Valid @RequestBody InvestPlanCopyRequest request) {
        InvestPlanNewHeaderResponse result = investPlanRegistService.copyDocument(request);
        return ResponseEntity.ok(ApiResponse.success(result, "문서가 성공적으로 복사되었습니다."));
    }

    /**
     * 은행별 운용잔액 합계 조회
     */
    @Operation(summary = "은행별 운용잔액 합계 조회", description = "특정 은행의 운용잔액 합계를 조회합니다.")
    @GetMapping("/selectBankTotalAmt")
    public ResponseEntity<ApiResponse<BigDecimal>> selectBankTotalAmt(
            @Parameter(description = "은행코드") @RequestParam String bankCode) {
        BigDecimal result = investPlanRegistService.selectBankTotalAmt(bankCode);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

}

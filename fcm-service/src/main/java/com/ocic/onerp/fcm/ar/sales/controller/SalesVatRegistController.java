/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistController.java (fcm-service)
 * 설명        : 매출부가세 등록(수동) API 컨트롤러
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import com.ocic.onerp.fcm.ar.sales.service.SalesVatRegistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "매출부가세 등록 API", description = "매출부가세 등록(수동)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SalesVatRegistController {

    private final SalesVatRegistService salesVatRegistService;

    // ===== 조회 =====

    /**
     * 매출부가세 등록 헤더 목록 조회
     */
    @Operation(summary = "매출부가세 등록 헤더 목록 조회", description = "검색조건에 맞는 매출부가세 등록 헤더 목록을 조회합니다.")
    @GetMapping("/selectSalesVatRegistHeaderList")
    public ResponseEntity<ApiResponse<List<SalesVatRegistHeaderResponse>>> selectSalesVatRegistHeaderList(
            @ModelAttribute SalesVatRegistSearchRequest request) {
        List<SalesVatRegistHeaderResponse> result = salesVatRegistService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 매출부가세 등록 상세(품목) 목록 조회
     */
    @Operation(summary = "매출부가세 등록 상세 목록 조회", description = "부가세번호에 해당하는 상세(품목) 목록을 조회합니다.")
    @GetMapping("/selectSalesVatRegistDetailList")
    public ResponseEntity<ApiResponse<List<SalesVatRegistDetailResponse>>> selectSalesVatRegistDetailList(
            @ModelAttribute SalesVatRegistDetailSearchRequest request) {
        List<SalesVatRegistDetailResponse> result = salesVatRegistService.selectDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 사업장 정보 조회
     */
    @Operation(summary = "사업장 정보 조회", description = "공급자 정보 자동세팅을 위한 사업장 정보를 조회합니다.")
    @GetMapping("/selectSalesVatRegistOrgInfo")
    public ResponseEntity<ApiResponse<SalesVatRegistOrgInfoResponse>> selectSalesVatRegistOrgInfo(
            @ModelAttribute SalesVatRegistOrgInfoRequest request) {
        SalesVatRegistOrgInfoResponse result = salesVatRegistService.selectOrgInfo(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 세율 조회
     */
    @Operation(summary = "세율 조회", description = "부가세코드에 해당하는 세율을 조회합니다.")
    @GetMapping("/selectSalesVatRegistTaxRate")
    public ResponseEntity<ApiResponse<SalesVatRegistTaxRateResponse>> selectSalesVatRegistTaxRate(
            @ModelAttribute SalesVatRegistTaxRateRequest request) {
        SalesVatRegistTaxRateResponse result = salesVatRegistService.selectTaxRate(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 세금코드 정보 조회 (DTI_TYPE, ELEC_YN)
     */
    @Operation(summary = "세금코드 정보 조회", description = "세금코드의 DTI_TYPE(과세/면세)과 ELEC_YN(전자여부)을 조회합니다.")
    @GetMapping("/selectSalesVatRegistTaxCode")
    public ResponseEntity<ApiResponse<SalesVatRegistTaxCodeResponse>> selectSalesVatRegistTaxCode(
            @ModelAttribute SalesVatRegistTaxCodeRequest request) {
        SalesVatRegistTaxCodeResponse result = salesVatRegistService.selectTaxCode(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 부가세 시퀀스 번호 조회
     */
    @Operation(summary = "부가세 시퀀스 번호 조회", description = "ACVAT_AR_S 시퀀스의 다음 값을 조회합니다.")
    @GetMapping("/selectSalesVatRegistSeq")
    public ResponseEntity<ApiResponse<SalesVatRegistSeqResponse>> selectSalesVatRegistSeq() {
        SalesVatRegistSeqResponse result = salesVatRegistService.selectVatSeq();
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 매출 연결 가능 건수 조회
     */
    @Operation(summary = "매출 연결 가능 건수 조회", description = "부가세와 연결 가능한 매출 건수를 조회합니다.")
    @GetMapping("/selectSalesVatRegistConnectCount")
    public ResponseEntity<ApiResponse<SalesVatRegistConnectCntResponse>> selectSalesVatRegistConnectCount(
            @ModelAttribute SalesVatRegistConnectCntRequest request) {
        SalesVatRegistConnectCntResponse result = salesVatRegistService.selectVatConnectCnt(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ===== 매출연결 팝업 =====

    /**
     * 매출연결 팝업 - 임시테이블 매출 목록 조회
     */
    @Operation(summary = "매출연결 팝업 목록 조회", description = "임시테이블에 등록된 매출 목록을 조회합니다.")
    @GetMapping("/selectSalesConnectList")
    public ResponseEntity<ApiResponse<List<SalesConnectPopupResponse>>> selectSalesConnectList(
            @ModelAttribute SalesConnectPopupSearchRequest request) {
        List<SalesConnectPopupResponse> result = salesVatRegistService.selectSalesConnectList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 매출연결 팝업 - 미선택 항목 임시테이블에서 삭제
     */
    @Operation(summary = "매출연결 팝업 미선택 항목 삭제", description = "선택되지 않은 매출 항목을 임시테이블에서 삭제합니다.")
    @PostMapping("/deleteSalesConnectTemp")
    public ResponseEntity<ApiResponse<Void>> deleteSalesConnectTemp(
            @RequestBody SalesConnectPopupDeleteRequest request) {
        salesVatRegistService.deleteSalesConnectTemp(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    // ===== CUD =====

    /**
     * 매출 임시 데이터 생성 (DELETE + INSERT)
     */
    @Operation(summary = "매출 임시 데이터 생성", description = "임시 테이블을 삭제 후 대상 매출 데이터를 INSERT합니다.")
    @PostMapping("/insertSalesVatRegistTemp")
    public ResponseEntity<ApiResponse<Void>> insertSalesVatRegistTemp(
            @RequestBody SalesVatRegistTempRequest request) {
        salesVatRegistService.createSalesTemp(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 공급금액/부가세 합계 조회
     */
    @Operation(summary = "공급금액/부가세 합계 조회", description = "임시 테이블의 공급금액/부가세 합계를 조회합니다.")
    @GetMapping("/selectSalesVatRegistAmountSum")
    public ResponseEntity<ApiResponse<SalesVatRegistSupVatAmtResponse>> selectSalesVatRegistAmountSum(
            @RequestParam String userId) {
        SalesVatRegistSupVatAmtResponse result = salesVatRegistService.selectSupVatAmt(userId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 매출마스터 VAT_NUMBER 업데이트 (매출 연결)
     */
    @Operation(summary = "매출마스터 VAT_NUMBER 업데이트", description = "매출마스터에 부가세번호를 업데이트하여 매출을 연결합니다.")
    @PostMapping("/updateSalesVatRegistVatNumber")
    public ResponseEntity<ApiResponse<Void>> updateSalesVatRegistVatNumber(
            @RequestBody SalesVatRegistTempRequest request) {
        salesVatRegistService.updateVatNumber(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 부가세 헤더/상세 저장 (C/U/D)
     */
    @Operation(summary = "부가세 헤더/상세 저장", description = "매출부가세 등록 헤더/상세를 일괄 저장합니다. (C:등록, U:수정, D:삭제)")
    @PostMapping("/saveSalesVatRegist")
    public ResponseEntity<ApiResponse<Void>> saveSalesVatRegist(
            @RequestBody SalesVatRegistSaveRequest request) {
        salesVatRegistService.saveHeaderDetail(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

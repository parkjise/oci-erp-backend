/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatCreatController.java (fcm-service)
 * 설명        : 매출부가세 생성 API 컨트롤러
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.sales.client.TaxBillApiClient;
import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import com.ocic.onerp.fcm.ar.sales.service.SalesVatCreatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "매출부가세 생성 API", description = "매출부가세 생성에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SalesVatCreatController {

    private final SalesVatCreatService salesVatCreatService;
    private final TaxBillApiClient taxBillApiClient;

    // ===== 조회 =====

    /**
     * 매출부가세 목록 조회
     */
    @Operation(summary = "매출부가세 목록 조회", description = "검색조건에 맞는 매출부가세 목록을 조회합니다.")
    @GetMapping("/selectSalesVatList")
    public ResponseEntity<ApiResponse<List<SalesVatResponse>>> selectSalesVatList(
            @ModelAttribute SalesVatSearchRequest request) {
        List<SalesVatResponse> result = salesVatCreatService.selectList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 매출부가세 상세(품목) 조회
     */
    @Operation(summary = "매출부가세 상세 조회", description = "부가세번호에 해당하는 상세(품목) 목록을 조회합니다.")
    @GetMapping("/selectSalesVatItemList")
    public ResponseEntity<ApiResponse<List<SalesVatItemResponse>>> selectSalesVatItemList(
            @ModelAttribute SalesVatDetailSearchRequest request) {
        List<SalesVatItemResponse> result = salesVatCreatService.selectItemList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 기존 부가세 건수 조회
     */
    @Operation(summary = "기존 부가세 건수 조회", description = "기존 부가세 자료 건수를 조회합니다.")
    @GetMapping("/selectSalesVatExistingCount")
    public ResponseEntity<ApiResponse<SalesVatCountResponse>> selectSalesVatExistingCount(
            @ModelAttribute SalesVatCountRequest request) {
        int count = salesVatCreatService.selectVatCount(request);
        return ResponseEntity.ok(ApiResponse.success(new SalesVatCountResponse(count)));
    }

    /**
     * 신규 대상 건수 조회
     */
    @Operation(summary = "신규 대상 건수 조회", description = "신규 부가세 생성 대상 건수를 조회합니다.")
    @GetMapping("/selectSalesVatNewCount")
    public ResponseEntity<ApiResponse<SalesVatCountResponse>> selectSalesVatNewCount(
            @ModelAttribute SalesVatCountRequest request) {
        int count = salesVatCreatService.selectVatCount1(request);
        return ResponseEntity.ok(ApiResponse.success(new SalesVatCountResponse(count)));
    }

    /**
     * 마이너스 부가세 건수 조회
     */
    @Operation(summary = "마이너스 부가세 건수 조회", description = "마이너스 부가세 건수를 조회합니다.")
    @GetMapping("/selectSalesVatMinusCount")
    public ResponseEntity<ApiResponse<SalesVatCountResponse>> selectSalesVatMinusCount(
            @ModelAttribute SalesVatCountRequest request) {
        int count = salesVatCreatService.selectMinusVatcount(request);
        return ResponseEntity.ok(ApiResponse.success(new SalesVatCountResponse(count)));
    }

    /**
     * 정(+) 부가세 건수 조회
     */
    @Operation(summary = "정(+) 부가세 건수 조회", description = "정(+) 수정세금계산서 부가세 건수를 조회합니다.")
    @GetMapping("/selectSalesVatPlusCount")
    public ResponseEntity<ApiResponse<SalesVatCountResponse>> selectSalesVatPlusCount(
            @ModelAttribute SalesVatCountRequest request) {
        int count = salesVatCreatService.selectRelvaluecount(request);
        return ResponseEntity.ok(ApiResponse.success(new SalesVatCountResponse(count)));
    }

    /**
     * 부가세 생성 팝업 조회
     */
    @Operation(summary = "부가세 생성 팝업 조회", description = "부가세 생성 대상을 팝업에서 조회합니다.")
    @GetMapping("/selectSalesVatPopupList")
    public ResponseEntity<ApiResponse<List<SalesVatPopupResponse>>> selectSalesVatPopupList(
            @ModelAttribute SalesVatTempRequest request) {
        List<SalesVatPopupResponse> result = salesVatCreatService.selectPopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ===== 저장 =====

    /**
     * 매출부가세 헤더 저장 (C/U/D)
     */
    @Operation(summary = "매출부가세 헤더 저장", description = "매출부가세 헤더 정보를 저장합니다.")
    @PostMapping("/saveSalesVat")
    public ResponseEntity<ApiResponse<Void>> saveSalesVat(
            @Valid @RequestBody SalesVatSaveRequest request) {
        salesVatCreatService.saveVat(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 매출부가세 상세(품목) 저장 (C/U/D)
     */
    @Operation(summary = "매출부가세 상세 저장", description = "매출부가세 상세(품목) 정보를 저장합니다.")
    @PostMapping("/saveSalesVatItem")
    public ResponseEntity<ApiResponse<Void>> saveSalesVatItem(
            @Valid @RequestBody SalesVatItemSaveRequest request) {
        salesVatCreatService.saveVatItem(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    // ===== 부가세 생성 =====

    /**
     * 부가세 생성 (P_ACCT_ACVAT_AR 프로시저 대체)
     */
    @Operation(summary = "부가세 생성", description = "매출 데이터로부터 부가세를 자동 생성합니다.")
    @PostMapping("/createSalesVat")
    public ResponseEntity<ApiResponse<Void>> createSalesVat(
            @Valid @RequestBody SalesVatCreateRequest request) {
        salesVatCreatService.createVat(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 임시 데이터 생성
     */
    @Operation(summary = "임시 데이터 생성", description = "부가세 생성을 위한 임시 데이터를 생성합니다.")
    @PostMapping("/insertSalesVatTemp")
    public ResponseEntity<ApiResponse<Void>> insertSalesVatTemp(
            @Valid @RequestBody SalesVatTempRequest request) {
        salesVatCreatService.insertVatTemp(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 임시 데이터 삭제
     */
    @Operation(summary = "임시 데이터 삭제", description = "미선택한 부가세 임시 데이터를 삭제합니다.")
    @PostMapping("/deleteSalesVatTemp")
    public ResponseEntity<ApiResponse<Void>> deleteSalesVatTemp(
            @Valid @RequestBody SalesVatTempRequest request) {
        salesVatCreatService.deleteVatTemp(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    // ===== 삭제 =====

    /**
     * 부가세 삭제 (SASLSMST 연동 포함)
     */
    @Operation(summary = "부가세 삭제", description = "부가세 데이터를 삭제합니다. (매출자료 연결 해제 포함)")
    @PostMapping("/deleteSalesVat")
    public ResponseEntity<ApiResponse<Void>> deleteSalesVat(
            @RequestParam String vatNumber) {
        salesVatCreatService.deleteAcvat(vatNumber);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    // ===== 수정세금계산서 =====

    /**
     * 수정세금계산서 부가세 생성 (P_ACCT_ACVAT_AR_AMEND 프로시저 대체)
     */
    @Operation(summary = "수정세금계산서 생성", description = "수정세금계산서용 부가세를 생성합니다.")
    @PostMapping("/createSalesVatAmend")
    public ResponseEntity<ApiResponse<Void>> createSalesVatAmend(
            @Valid @RequestBody SalesVatAmendRequest request) {
        salesVatCreatService.createAmendVat(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    // ===== 전자발행 =====

    /**
     * 전자발행 - 명세서 포함 (P_ACCT_UNITAX_PKG.DTI_ARISSUE_DTI 대체)
     */
    @Operation(summary = "전자발행 (명세서 포함)", description = "거래명세서를 포함하여 전자세금계산서를 발행합니다.")
    @PostMapping("/issueSalesVatDtiWithDetail")
    public ResponseEntity<ApiResponse<SalesVatProcedureResponse>> issueSalesVatDtiWithDetail(
            @Valid @RequestBody SalesVatDtiRequest request) {
        SalesVatProcedureResponse result = salesVatCreatService.issueDtiWithDetail(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 전자발행 - 명세서 미포함 (P_ACCT_UNITAX_PKG.DTI_ARISSUE_DTT 대체)
     */
    @Operation(summary = "전자발행 (명세서 미포함)", description = "거래명세서 없이 전자세금계산서를 발행합니다.")
    @PostMapping("/issueSalesVatDti")
    public ResponseEntity<ApiResponse<SalesVatProcedureResponse>> issueSalesVatDti(
            @Valid @RequestBody SalesVatDtiRequest request) {
        SalesVatProcedureResponse result = salesVatCreatService.issueDtiWithoutDetail(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 전자발행 취소 (P_ACCT_UNITAX_PKG.DTI_STATUS_CHANGE 대체)
     */
    @Operation(summary = "전자발행 취소", description = "전자세금계산서 발행을 취소합니다.")
    @PostMapping("/cancelSalesVatDti")
    public ResponseEntity<ApiResponse<SalesVatProcedureResponse>> cancelSalesVatDti(
            @Valid @RequestBody SalesVatDtiRequest request) {
        SalesVatProcedureResponse result = salesVatCreatService.cancelDti(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ===== 거래처 이메일 =====

    /**
     * 거래처 이메일 업데이트
     */
    @Operation(summary = "거래처 이메일 업데이트", description = "거래처의 이메일이 없는 경우 업데이트합니다.")
    @PostMapping("/updateSalesVatCustomerEmail")
    public ResponseEntity<ApiResponse<Void>> updateSalesVatCustomerEmail(
            @RequestParam String custno,
            @RequestParam String byrEmail) {
        salesVatCreatService.updateCustomerEmail(custno, byrEmail);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    // ===== 외부 API =====

    /**
     * 텍스빌365 전자세금계산서 발행
     *
     * <p>프론트엔드로부터 vatNumber 목록을 받아, ACVAT_AR 데이터를 기반으로
     * Taxbill365 TAX_C001 API를 호출하고 결과를 DB에 반영한다.</p>
     */
    @Operation(summary = "텍스빌 전자발행", description = "Taxbill365 TAX_C001 API로 전자세금계산서를 발행합니다.")
    @PostMapping("/callSalesVatTaxBill")
    @SuppressWarnings("unchecked")
    public ResponseEntity<ApiResponse<Map<String, Object>>> callSalesVatTaxBill(
            @RequestBody Map<String, Object> requestData) {
        String officeId = (String) requestData.get("officeId");
        String batchId = String.valueOf(requestData.getOrDefault("batchId", ""));
        String dttYn = String.valueOf(requestData.getOrDefault("dttYn", "N"));
        List<Map<String, Object>> headers = (List<Map<String, Object>>) requestData.get("headers");

        Map<String, Object> result = salesVatCreatService.issueTaxBill(officeId, batchId, dttYn, headers);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ===== 전자발행 상태 일괄 조회 =====

    /**
     * 전자발행 상태 일괄 조회 (AS-IS: vatIssue → Taxbill TAX_R001)
     */
    @Operation(summary = "전자발행 상태 일괄 조회", description = "Taxbill365 TAX_R001 API로 전자발행 상태를 일괄 조회하고 DB를 업데이트합니다.")
    @PostMapping("/querySalesVatIssueStatus")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> querySalesVatIssueStatus(
            @RequestBody Map<String, Object> request) {
        String officeId = (String) request.get("officeId");
        @SuppressWarnings("unchecked")
        List<Map<String, String>> vatNumberList = (List<Map<String, String>>) request.get("vatNumbers");

        List<String> vatNumbers = new java.util.ArrayList<>();
        if (vatNumberList != null) {
            for (Map<String, String> item : vatNumberList) {
                vatNumbers.add(item.get("vatNumber"));
            }
        }

        List<Map<String, Object>> result = salesVatCreatService.querySalesVatIssueStatus(officeId, vatNumbers);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ===== 상태 업데이트 =====

    /**
     * 전자발행 상태 업데이트
     */
    @Operation(summary = "전자발행 상태 업데이트", description = "전자발행 상태(ATTRIBUTE10, AUTO_YN)를 업데이트합니다.")
    @PostMapping("/updateSalesVatAttribute")
    public ResponseEntity<ApiResponse<Void>> updateSalesVatAttribute(
            @RequestParam String vatNumber,
            @RequestParam String attribute10,
            @RequestParam(required = false) String autoYn) {
        salesVatCreatService.updateAttribute(vatNumber, attribute10, autoYn);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

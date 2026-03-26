/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ListController.java (fcm-service)
 * 설명        : 공통 목록 조회 API 컨트롤러 (FCM 전용)
 * 변경이력    :
 * - 2025.12.23 : System에서 FCM으로 이관
 */
package com.ocic.onerp.com.list.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.list.dto.*;
import com.ocic.onerp.com.list.service.ListService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "공통 목록 조회 API (FCM)", description = "FCM 계정 전용 공통 목록 조회 API")
@Slf4j
@RestController
@RequestMapping("/com/list")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ListController {

    private final ListService listService;

    // ========== 회계 관련 ==========

    /**
     * 회계 지급은행번호 조회
     */
    @Operation(summary = "회계 지급은행번호 조회", description = "회계 지급은행번호 목록을 조회합니다.")
    @PostMapping("/account/payment-bank-number")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectAccPayBnkNbrList(
            @Valid @RequestBody AccPayBnkNbrRequest request) {
        List<ListResponse> result = listService.selectAccPayBnkNbrList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== QA 관련 ==========

    /**
     * QA 조회 코드 조회 (QM 모듈)
     */
    @Operation(summary = "QA 조회 코드 조회", description = "QA 조회 코드 목록을 조회합니다. (QM 모듈)")
    @PostMapping("/qa/lookup-code")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectQaLookupDCodeList(
            @Valid @RequestBody QaLookupRequest request) {
        List<ListResponse> result = listService.selectQaLookupDCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * QA 계획 조회 (QM 모듈)
     */
    @Operation(summary = "QA 계획 조회", description = "QA 계획 목록을 조회합니다. (QM 모듈)")
    @PostMapping("/qa/plan")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectQaPlanList(
            @Valid @RequestBody QaPlanRequest request) {
        List<ListResponse> result = listService.selectQaPlanList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 재고 관련 ==========

    /**
     * 재고 자재 종류 조회
     */
    @Operation(summary = "재고 자재 종류 조회", description = "재고 자재 종류 목록을 조회합니다.")
    @PostMapping("/inventory/material-kind")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvMatkindList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvMatkindList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 재고 자재 코드 조회
     */
    @Operation(summary = "재고 자재 코드 조회", description = "재고 자재 코드 목록을 조회합니다.")
    @PostMapping("/inventory/material-code")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvMatlcodeList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvMatlcodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 재고 위치 조회
     */
    @Operation(summary = "재고 위치 조회", description = "재고 위치 목록을 조회합니다.")
    @PostMapping("/inventory/location")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvLocationList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvLocationList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 재고 BL 번호 조회
     */
    @Operation(summary = "재고 BL 번호 조회", description = "재고 BL 번호 목록을 조회합니다.")
    @PostMapping("/inventory/bl-number")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvBlNbrList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvBlNbrList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 재고 창고 조회
     */
    @Operation(summary = "재고 창고 조회", description = "재고 창고 목록을 조회합니다.")
    @PostMapping("/inventory/subinventory")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectSubinvList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectSubinvList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 재고 재고량(FGI) 조회
     */
    @Operation(summary = "재고 재고량(FGI) 조회", description = "재고 재고량(FGI) 목록을 조회합니다.")
    @PostMapping("/inventory/onhand-fgi")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectOnhandFgiList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectOnhandFgiList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 재고 재고량(LOT) 조회
     */
    @Operation(summary = "재고 재고량(LOT) 조회", description = "재고 재고량(LOT) 목록을 조회합니다.")
    @PostMapping("/inventory/onhand-lot")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectOnhandLotList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectOnhandLotList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 부가세/세금 관련 ==========

    /**
     * 부가세 종류 조회
     */
    @Operation(summary = "부가세 종류 조회", description = "부가세 종류 목록을 조회합니다.")
    @PostMapping("/tax/kind")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTaxKindList(
            @Valid @RequestBody TaxRequest request) {
        List<ListResponse> result = listService.selectTaxKindList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 공통 코드 조회 관련 ==========

    /**
     * TR 조회 코드 조회
     */
    @Operation(summary = "TR 조회 코드 조회", description = "TR 조회 코드 목록을 조회합니다.")
    @PostMapping("/lookup/tr")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTrLookupList(
            @Valid @RequestBody LookupRequest request) {
        List<ListResponse> result = listService.selectTrLookupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * COM 조회 코드 조회
     */
    @Operation(summary = "COM 조회 코드 조회", description = "COM 조회 코드 목록을 조회합니다.")
    @PostMapping("/lookup/com")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectComLookupCodeList(
            @Valid @RequestBody LookupRequest request) {
        List<ListResponse> result = listService.selectComLookupCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * CTD 조회 코드 조회
     */
    @Operation(summary = "CTD 조회 코드 조회", description = "CTD 조회 코드 목록을 조회합니다.")
    @PostMapping("/lookup/ctd")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCtdLookupCodeList(
            @Valid @RequestBody LookupRequest request) {
        List<ListResponse> result = listService.selectCtdLookupCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * DTI 상태 코드 조회
     */
    @Operation(summary = "DTI 상태 코드 조회", description = "DTI 상태 코드 목록을 조회합니다.")
    @PostMapping("/lookup/dti-status")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectdtiStatusCodeList(
            @Valid @RequestBody CommonListRequest request) {
        List<ListResponse> result = listService.selectdtiStatusCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== CMMS 관련 ==========

    /**
     * CMMS 조회 코드1 조회
     */
    @Operation(summary = "CMMS 조회 코드1 조회", description = "CMMS 조회 코드1 목록을 조회합니다.")
    @PostMapping("/cmms/lookup1")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmmLookupCodeList1(
            @Valid @RequestBody CmmLookupRequest request) {
        List<ListResponse> result = listService.selectCmmLookupCodeList1(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * CMMS 조회 코드2 조회
     */
    @Operation(summary = "CMMS 조회 코드2 조회", description = "CMMS 조회 코드2 목록을 조회합니다.")
    @PostMapping("/cmms/lookup2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmmLookupCodeList2(
            @Valid @RequestBody CmmLookupRequest request) {
        List<ListResponse> result = listService.selectCmmLookupCodeList2(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * CMMS 조회 코드3 조회
     */
    @Operation(summary = "CMMS 조회 코드3 조회", description = "CMMS 조회 코드3 목록을 조회합니다.")
    @PostMapping("/cmms/lookup3")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmmLookupCodeList3(
            @Valid @RequestBody CmmLookupRequest request) {
        List<ListResponse> result = listService.selectCmmLookupCodeList3(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * CMMS 조회 동기화 코드 조회
     */
    @Operation(summary = "CMMS 조회 동기화 코드 조회", description = "CMMS 조회 동기화 코드 목록을 조회합니다.")
    @PostMapping("/cmms/lookup-sync")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmmLookupSyncCodeList(
            @Valid @RequestBody CmmLookupRequest request) {
        List<ListResponse> result = listService.selectCmmLookupSyncCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 생산(WIP) 관련 ==========

    /**
     * 생산 기준정보 조회
     */
    @Operation(summary = "생산 기준정보 조회", description = "생산 기준정보 목록을 조회합니다.")
    @PostMapping("/wip/lookups")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectWipLookups(
            @Valid @RequestBody WipRequest request) {
        List<ListResponse> result = listService.selectWipLookups(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 생산 트랜잭션 유형 조회
     */
    @Operation(summary = "생산 트랜잭션 유형 조회", description = "생산 트랜잭션 유형 목록을 조회합니다.")
    @PostMapping("/wip/transaction-type")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectWipTType(
            @Valid @RequestBody WipRequest request) {
        List<ListResponse> result = listService.selectWipTType(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 주문(Order) 관련 ==========

    /**
     * 주문 타입 조회
     */
    @Operation(summary = "주문 타입 조회", description = "주문 타입 코드 목록을 조회합니다.")
    @PostMapping("/order/type")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectOrdTypeList(
            @Valid @RequestBody OrderRequest request) {
        List<ListResponse> result = listService.selectOrdTypeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 프로젝트 관련 ==========

    /**
     * 공정 라인 코드 조회
     */
    @Operation(summary = "공정 라인 코드 조회", description = "공정 라인 코드 목록을 조회합니다.")
    @PostMapping("/project/process-line")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectProcLineCdeList(
            @Valid @RequestBody ProjectRequest request) {
        List<ListResponse> result = listService.selectProcLineCdeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 기타 ==========

    /**
     * 국가 조회
     */
    @Operation(summary = "국가 조회", description = "국가 목록을 조회합니다.")
    @PostMapping("/nation")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectNationList(
            @Valid @RequestBody CommonListRequest request) {
        List<ListResponse> result = listService.selectNationList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 중요도 기준 조회
     */
    @Operation(summary = "중요도 기준 조회", description = "중요도 기준 목록을 조회합니다.")
    @PostMapping("/importance-std")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectImportanceStdList(
            @Valid @RequestBody CmmLookupRequest request) {
        List<ListResponse> result = listService.selectImportanceStdList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 2차 추가 이관 API (1/3) ==========

    // 회계
    @Operation(summary = "회계 비용센터 코드 조회", description = "회계 비용센터 코드 목록을 조회합니다.")
    @PostMapping("/account/cost-center")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectAccCstCdeList(@Valid @RequestBody OrgRequest request) {
        List<ListResponse> result = listService.selectAccCstCdeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "회계 계좌번호 조회", description = "회계 계좌번호 목록을 조회합니다.")
    @PostMapping("/account/account-number")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectAccNbrTrList(@Valid @RequestBody BankRequest request) {
        List<ListResponse> result = listService.selectAccNbrTrList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "계정 유형 조회", description = "계정 유형 목록을 조회합니다.")
    @PostMapping("/account/account-type")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectAccountTypeList(
            @Valid @RequestBody LookupRequest request) {
        List<ListResponse> result = listService.selectAccountTypeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "회계 계정코드(재고) 조회", description = "회계 계정코드(재고) 목록을 조회합니다.")
    @PostMapping("/account/account-code-inventory")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectAcctAcaccdeInvList(
            @Valid @RequestBody AcctAcaccdeInvRequest request) {
        List<ListResponse> result = listService.selectAcctAcaccdeInvList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 은행
    @Operation(summary = "은행 계좌 조회", description = "은행 계좌 목록을 조회합니다.")
    @PostMapping("/bank/account")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectBankAccountList(
            @Valid @RequestBody BankRequest request) {
        List<ListResponse> result = listService.selectBankAccountList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "은행 코드 조회", description = "은행 코드 목록을 조회합니다.")
    @PostMapping("/bank")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectBankCdeList(@Valid @RequestBody BankRequest request) {
        List<ListResponse> result = listService.selectBankCdeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "은행 코드(거래) 조회", description = "은행 코드(거래) 목록을 조회합니다.")
    @PostMapping("/bank/transaction")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectBankCdeTrList(
            @Valid @RequestBody BankRequest request) {
        List<ListResponse> result = listService.selectBankCdeTrList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "은행만 조회", description = "은행 목록을 조회합니다.")
    @PostMapping("/bank/only")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectBankOnlyList(@Valid @RequestBody BankRequest request) {
        List<ListResponse> result = listService.selectBankOnlyList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "은행 지역 조회", description = "은행 지역 목록을 조회합니다.")
    @PostMapping("/bank/region")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectBankRgnList(@Valid @RequestBody BankRequest request) {
        List<ListResponse> result = listService.selectBankRgnList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 재고 (1/2)
    @Operation(summary = "재고 비용센터 코드 조회", description = "재고 비용센터 코드 목록을 조회합니다.")
    @PostMapping("/inventory/cost-center")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCstCdeList(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCstCdeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 조직 조회", description = "재고 조직 목록을 조회합니다.")
    @PostMapping("/inventory/org")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvOrgList(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvOrgList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 카테고리1 조회", description = "재고 카테고리1 목록을 조회합니다.")
    @PostMapping("/inventory/category1")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCateg1List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCateg1List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 카테고리2 조회", description = "재고 카테고리2 목록을 조회합니다.")
    @PostMapping("/inventory/category2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCateg2List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCateg2List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 카테고리3 조회", description = "재고 카테고리3 목록을 조회합니다.")
    @PostMapping("/inventory/category3")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCateg3List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCateg3List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 카테고리4 조회", description = "재고 카테고리4 목록을 조회합니다.")
    @PostMapping("/inventory/category4")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCateg4List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCateg4List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 카테고리5 조회", description = "재고 카테고리5 목록을 조회합니다.")
    @PostMapping("/inventory/category5")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCateg5List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCateg5List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 카테고리 배열1 조회", description = "재고 카테고리 배열1 목록을 조회합니다.")
    @PostMapping("/inventory/category-array1")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCategArr1List(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCategArr1List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 카테고리 배열2 조회", description = "재고 카테고리 배열2 목록을 조회합니다.")
    @PostMapping("/inventory/category-array2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvCategArr2List(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvCategArr2List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 재고 (2/2)
    @Operation(summary = "재고 조직 카테고리1 조회", description = "재고 조직 카테고리1 목록을 조회합니다.")
    @PostMapping("/inventory/org-category1")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvOrgCateg1List(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvOrgCateg1List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 조직 카테고리2 조회", description = "재고 조직 카테고리2 목록을 조회합니다.")
    @PostMapping("/inventory/org-category2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectInvOrgCateg2List(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectInvOrgCateg2List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 품목 그룹 조회", description = "재고 품목 그룹 목록을 조회합니다.")
    @PostMapping("/inventory/item-group")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectItemGroupList(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectItemGroupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 품목 대분류 조회", description = "재고 품목 대분류 목록을 조회합니다.")
    @PostMapping("/inventory/item-group1")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectItmgrp1List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectItmgrp1List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 품목 중분류 조회", description = "재고 품목 중분류 목록을 조회합니다.")
    @PostMapping("/inventory/item-group2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectItmgrp2List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectItmgrp2List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "재고 품목 소분류 조회", description = "재고 품목 소분류 목록을 조회합니다.")
    @PostMapping("/inventory/item-group3")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectItmgrp3List(@Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectItmgrp3List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 부가세/세금
    @Operation(summary = "부가세 코드 조회", description = "부가세 코드 목록을 조회합니다.")
    @PostMapping("/tax/code")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTaxCodeList(@Valid @RequestBody TaxRequest request) {
        List<ListResponse> result = listService.selectTaxCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "부가세 카테고리1 조회", description = "부가세 카테고리1 목록을 조회합니다.")
    @PostMapping("/tax/category1")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTaxCate1List(@Valid @RequestBody TaxRequest request) {
        List<ListResponse> result = listService.selectTaxCate1List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "부가세 카테고리2 조회", description = "부가세 카테고리2 목록을 조회합니다.")
    @PostMapping("/tax/category2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTaxCate2List(@Valid @RequestBody TaxRequest request) {
        List<ListResponse> result = listService.selectTaxCate2List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "부가세 코드3 조회", description = "부가세 코드3 목록을 조회합니다.")
    @PostMapping("/tax/code3")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTaxCode3List(@Valid @RequestBody TaxRequest request) {
        List<ListResponse> result = listService.selectTaxCode3List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 지급조건
    @Operation(summary = "지급조건 조회", description = "지급조건 목록을 조회합니다.")
    @PostMapping("/payment-terms")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTermsCodeList(
            @Valid @RequestBody PaymentTermsRequest request) {
        List<ListResponse> result = listService.selectTermsCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "지급조건 조회", description = "지급조건 목록을 조회합니다.")
    @PostMapping("/payment-terms/list")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectPaymentTermsList(
            @Valid @RequestBody PaymentTermsRequest request) {
        List<ListResponse> result = listService.selectPaymentTermsList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "지급조건2 조회", description = "지급조건2 목록을 조회합니다.")
    @PostMapping("/payment-terms/list2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectPaymentTerms2List(
            @Valid @RequestBody PaymentTermsRequest request) {
        List<ListResponse> result = listService.selectPaymentTerms2List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 공통 코드 조회 (2/2)
    @Operation(summary = "공통 코드 조회", description = "공통 코드 목록을 조회합니다.")
    @PostMapping("/lookup/cac")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCacLookupsList(
            @Valid @RequestBody LookupRequest request) {
        List<ListResponse> result = listService.selectCacLookupsList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "원가 공통 코드 조회", description = "원가 공통 코드 목록을 조회합니다.")
    @PostMapping("/lookup/cost")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCostLookupsList(
            @Valid @RequestBody LookupRequest request) {
        List<ListResponse> result = listService.selectCostLookupsList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 원가
    @Operation(summary = "원가 코드 조회", description = "원가 코드 목록을 조회합니다.")
    @PostMapping("/cost/code")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCdCostcodeList(
            @Valid @RequestBody CostRequest request) {
        List<ListResponse> result = listService.selectCdCostcodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "원가 코드(WIP) 조회", description = "원가 코드(WIP) 목록을 조회합니다.")
    @PostMapping("/cost/code-wip")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCdCostcodeWip(
            @Valid @RequestBody CostRequest request) {
        List<ListResponse> result = listService.selectCdCostcodeWip(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "원가 코드 원가(WIP) 조회", description = "원가 코드 원가(WIP) 목록을 조회합니다.")
    @PostMapping("/cost/code-cost-wip")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCdCostcodeCostWip(
            @Valid @RequestBody CostRequest request) {
        List<ListResponse> result = listService.selectCdCostcodeCostWip(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "원가 부문 조회", description = "원가 부문 목록을 조회합니다.")
    @PostMapping("/cost/part")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCostPartList(
            @Valid @RequestBody LookupRequest request) {
        List<ListResponse> result = listService.selectCostPartList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 생산(WIP) (2/2)
    @Operation(summary = "생산 관련 부서 조회", description = "생산 관련 부서 목록을 조회합니다.")
    @PostMapping("/wip/dept")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmdeptcdWip(@Valid @RequestBody WipRequest request) {
        List<ListResponse> result = listService.selectCmdeptcdWip(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 거래 유형
    @Operation(summary = "거래 유형 조회", description = "거래 유형 목록을 조회합니다.")
    @PostMapping("/transaction/type")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTransactionTypeList(
            @Valid @RequestBody TransactionRequest request) {
        List<ListResponse> result = listService.selectTransactionTypeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "거래 유형(AR) 조회", description = "거래 유형(AR) 목록을 조회합니다.")
    @PostMapping("/transaction/type-ar")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTransactionTypeArList(
            @Valid @RequestBody TransactionRequest request) {
        List<ListResponse> result = listService.selectTransactionTypeArList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "거래 유형(OM) 조회", description = "거래 유형(OM) 목록을 조회합니다.")
    @PostMapping("/transaction/type-om")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectTransactionTypeOmList(
            @Valid @RequestBody TransactionRequest request) {
        List<ListResponse> result = listService.selectTransactionTypeOmList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // 프로젝트 (2/2)
    @Operation(summary = "프로젝트 코드 조회", description = "프로젝트 코드 목록을 조회합니다.")
    @PostMapping("/project")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectProjectCodeList(
            @Valid @RequestBody ProjectRequest request) {
        List<ListResponse> result = listService.selectProjectCodeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "프로젝트 코드2 조회", description = "프로젝트 코드2 목록을 조회합니다.")
    @PostMapping("/project2")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectProjectCode2List(
            @Valid @RequestBody ProjectRequest request) {
        List<ListResponse> result = listService.selectProjectCode2List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "프로젝트 코드3 조회", description = "프로젝트 코드3 목록을 조회합니다.")
    @PostMapping("/project3")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectProjectCode3List(
            @Valid @RequestBody ProjectRequest request) {
        List<ListResponse> result = listService.selectProjectCode3List(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // SCM
    @Operation(summary = "품목 그룹(SCM) 조회", description = "품목 그룹(SCM) 목록을 조회합니다.")
    @PostMapping("/scm/item-group")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectItemGroupSCMList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectItemGroupSCMList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @Operation(summary = "품목 군(SCM) 조회", description = "품목 군(SCM) 목록을 조회합니다.")
    @PostMapping("/scm/item-gun")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectItemGunSCMList(
            @Valid @RequestBody InvRequest request) {
        List<ListResponse> result = listService.selectItemGunSCMList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수불 트랜잭션 유형 조회
     */
    @Operation(summary = "수불 트랜잭션 유형 조회", description = "수불 트랜잭션 유형 목록을 조회합니다.")
    @PostMapping("/inventory/mtl-tran-type")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectMtlTranTypeList(
            @Valid @RequestBody MtlTranTypeRequest request) {
        List<ListResponse> result = listService.selectMtlTranTypeList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    // ========== 예산(Budget) 관련 ==========

    /**
     * 예산 년도 조회
     */
    @Operation(summary = "예산 년도 조회", description = "예산 코드에 해당하는 예산 년도 목록을 조회합니다.")
    @PostMapping("/budget/bg-year")
    public ResponseEntity<ApiResponse<List<ListResponse>>> selectBgYearList(
            @Valid @RequestBody BudgetRequest request) {
        List<ListResponse> result = listService.selectBgYearList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

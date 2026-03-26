/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderRegistController.java
 * 설명        : 구매결의등록 API 컨트롤러
 * 변경이력    :
 * - 2026.02.06 :  (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.controller;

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
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderDetailSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderHeaderSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderSaveRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurreqFindSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderDetailResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderExchgResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderHeaderResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderTaxRateResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurreqFindResponse;
import com.ocic.onerp.po.purchase.order.service.PurchsOrderRegistService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 구매결의등록 API 컨트롤러
 */
@Tag(name = "구매결의등록 API", description = "구매결의 등록 및 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/po/purchs-order")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PurchsOrderRegistController {

    private final PurchsOrderRegistService purchsOrderRegistService;

    /**
     * 구매결의 헤더 목록 조회
     */
    @Operation(summary = "구매결의 헤더 목록 조회", description = "검색 조건에 맞는 구매결의 헤더 목록을 조회합니다.")
    @GetMapping("/header")
    public ResponseEntity<ApiResponse<List<PurchsOrderHeaderResponse>>> selectHeaderList(
            @Valid @ModelAttribute PurchsOrderHeaderSearchRequest request) {
        List<PurchsOrderHeaderResponse> result = purchsOrderRegistService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 구매결의 상세 목록 조회
     */
    @Operation(summary = "구매결의 상세 목록 조회", description = "특정 구매결의의 상세 목록을 조회합니다.")
    @GetMapping("/detail")
    public ResponseEntity<ApiResponse<List<PurchsOrderDetailResponse>>> selectDetailList(
            @Valid @ModelAttribute PurchsOrderDetailSearchRequest request) {
        List<PurchsOrderDetailResponse> result = purchsOrderRegistService.selectDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 구매결의 저장 (헤더 + 상세)
     */
    @Operation(summary = "구매결의 저장", description = "구매결의 헤더 및 상세 정보를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveHeaderDetail(
            @Valid @RequestBody PurchsOrderSaveRequest request) {
        purchsOrderRegistService.saveHeaderDetail(request);
        return ResponseEntity.ok(ApiResponse.success(null, "구매결의가 성공적으로 저장되었습니다."));
    }

    /**
     * 부가세율 조회
     */
    @Operation(summary = "부가세율 조회", description = "부가세유형에 따른 부가세율을 조회합니다.")
    @GetMapping("/tax-rate")
    public ResponseEntity<ApiResponse<PurchsOrderTaxRateResponse>> selectTaxRate(
            @Parameter(description = "회사 ID") @RequestParam String officeId,
            @Parameter(description = "부가세유형") @RequestParam String vatType) {
        PurchsOrderTaxRateResponse result = purchsOrderRegistService.selectTaxRate(officeId, vatType);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 환율 조회
     */
    @Operation(summary = "환율 조회", description = "환율일자와 통화코드에 따른 환율을 조회합니다.")
    @GetMapping("/exchg-rate")
    public ResponseEntity<ApiResponse<PurchsOrderExchgResponse>> selectExchgRate(
            @Parameter(description = "환율일자 (YYYYMMDD)") @RequestParam String curDate,
            @Parameter(description = "통화코드") @RequestParam String currency) {
        PurchsOrderExchgResponse result = purchsOrderRegistService.selectExchgRate(curDate, currency);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 구매요청 검색 팝업 목록 조회
     */
    @Operation(summary = "구매요청 검색 팝업 목록 조회", description = "구매결의등록에서 사용하는 구매요청 검색 팝업 목록을 조회합니다.")
    @GetMapping("/purreq-find")
    public ResponseEntity<ApiResponse<List<PurreqFindResponse>>> selectPurreqFindList(
            @Valid @ModelAttribute PurreqFindSearchRequest request) {
        List<PurreqFindResponse> result = purchsOrderRegistService.selectPurreqFindList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

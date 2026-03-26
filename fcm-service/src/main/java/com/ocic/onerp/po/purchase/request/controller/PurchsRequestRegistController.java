/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestRegistController.java
 * 설명        : 구매요청등록 API 컨트롤러
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.controller;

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
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestDetailSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestHeaderSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestSaveRequest;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestDetailResponse;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestExpPriceResponse;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestHeaderResponse;
import com.ocic.onerp.po.purchase.request.service.PurchsRequestRegistService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 구매요청등록 API 컨트롤러
 */
@Tag(name = "구매요청등록 API", description = "구매요청 등록 및 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/po/purchs-request")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PurchsRequestRegistController {

    private final PurchsRequestRegistService purchsRequestRegistService;

    /**
     * 구매요청 헤더 목록 조회
     */
    @Operation(summary = "구매요청 헤더 목록 조회", description = "검색 조건에 맞는 구매요청 헤더 목록을 조회합니다.")
    @GetMapping("/header")
    public ResponseEntity<ApiResponse<List<PurchsRequestHeaderResponse>>> selectHeaderList(
            @Valid @ModelAttribute PurchsRequestHeaderSearchRequest request) {
        List<PurchsRequestHeaderResponse> result = purchsRequestRegistService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 구매요청 상세 목록 조회
     */
    @Operation(summary = "구매요청 상세 목록 조회", description = "특정 구매요청의 상세 목록을 조회합니다.")
    @GetMapping("/detail")
    public ResponseEntity<ApiResponse<List<PurchsRequestDetailResponse>>> selectDetailList(
            @Valid @ModelAttribute PurchsRequestDetailSearchRequest request) {
        List<PurchsRequestDetailResponse> result = purchsRequestRegistService.selectDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 구매요청 저장 (헤더 + 상세)
     */
    @Operation(summary = "구매요청 저장", description = "구매요청 헤더 및 상세 정보를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveHeaderDetail(
            @Valid @RequestBody PurchsRequestSaveRequest request) {
        purchsRequestRegistService.saveHeaderDetail(request);
        return ResponseEntity.ok(ApiResponse.success(null, "구매요청이 성공적으로 저장되었습니다."));
    }

    /**
     * 최근 구매단가 조회
     */
    @Operation(summary = "최근 구매단가 조회", description = "품목의 최근 구매단가를 조회합니다.")
    @GetMapping("/exp-price")
    public ResponseEntity<ApiResponse<PurchsRequestExpPriceResponse>> selectExpPrice(
            @Parameter(description = "회사 ID") @RequestParam String officeId,
            @Parameter(description = "사업장 ID") @RequestParam String orgId,
            @Parameter(description = "품목코드") @RequestParam String matcode) {
        PurchsRequestExpPriceResponse result = purchsRequestRegistService.selectExpPrice(officeId, orgId, matcode);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

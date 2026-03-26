/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsReceiptRegistController.java
 * 설명        : 구매입고등록 API 컨트롤러
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptDetailSearchRequest;
import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptHeaderSearchRequest;
import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptSaveRequest;
import com.ocic.onerp.po.purchase.receipt.dto.request.PurkpoFindRequest;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptDetailResponse;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptHeaderResponse;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurkpoFindResponse;
import com.ocic.onerp.po.purchase.receipt.service.PurchsReceiptRegistService;
import com.ocic.onerp.po.purchase.receipt.service.PurkpoFindService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 구매입고등록 API 컨트롤러
 */
@Tag(name = "구매입고등록 API", description = "구매입고 등록 및 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/po/purchs-receipt")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PurchsReceiptRegistController {

    private final PurchsReceiptRegistService purchsReceiptRegistService;
    private final PurkpoFindService purkpoFindService;

    /**
     * 구매입고 헤더 목록 조회
     */
    @Operation(summary = "구매입고 헤더 목록 조회", description = "검색 조건에 맞는 구매입고 헤더 목록을 조회합니다.")
    @GetMapping("/header")
    public ResponseEntity<ApiResponse<List<PurchsReceiptHeaderResponse>>> selectHeaderList(
            @Valid @ModelAttribute PurchsReceiptHeaderSearchRequest request) {
        List<PurchsReceiptHeaderResponse> result = purchsReceiptRegistService.selectHeaderList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 구매입고 상세 목록 조회
     */
    @Operation(summary = "구매입고 상세 목록 조회", description = "특정 구매입고의 상세 목록을 조회합니다.")
    @GetMapping("/detail")
    public ResponseEntity<ApiResponse<List<PurchsReceiptDetailResponse>>> selectDetailList(
            @Valid @ModelAttribute PurchsReceiptDetailSearchRequest request) {
        List<PurchsReceiptDetailResponse> result = purchsReceiptRegistService.selectDetailList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 구매입고 저장 (헤더 + 상세)
     */
    @Operation(summary = "구매입고 저장", description = "구매입고 헤더 및 상세 정보를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveHeaderDetail(
            @Valid @RequestBody PurchsReceiptSaveRequest request) {
        purchsReceiptRegistService.saveHeaderDetail(request);
        return ResponseEntity.ok(ApiResponse.success(null, "구매입고가 성공적으로 저장되었습니다."));
    }

    /**
     * 구매결의(내자) 검색 목록 조회
     */
    @Operation(summary = "구매결의(내자) 검색", description = "구매결의 상태 완료 건 중 잔량이 있는 데이터를 조회합니다.")
    @GetMapping("/purkpo-find")
    public ResponseEntity<ApiResponse<List<PurkpoFindResponse>>> selectPurkpoFind(
            @Valid @ModelAttribute PurkpoFindRequest request) {
        List<PurkpoFindResponse> result = purkpoFindService.selectPurkpoFind(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 선적(외자) 검색 목록 조회
     */
    @Operation(summary = "선적(외자) 검색", description = "수입선적 데이터 중 잔량이 있는 데이터를 조회합니다.")
    @GetMapping("/purkpo-bl-find")
    public ResponseEntity<ApiResponse<List<PurkpoFindResponse>>> selectPurkpoBlFind(
            @Valid @ModelAttribute PurkpoFindRequest request) {
        List<PurkpoFindResponse> result = purkpoFindService.selectPurkpoBlFind(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

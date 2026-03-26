/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipCreatController.java (fcm-service)
 * 설명        : 매출전표 생성 API 컨트롤러
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipCreatSaveRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipCreatSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipTransferRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesSlipCreatListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesSlipTransferResponse;
import com.ocic.onerp.fcm.ar.sales.service.SalesSlipCreatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "매출전표 생성 API", description = "매출전표 생성에 대한 작업을 수행합니다")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SalesSlipCreatController {

  private final SalesSlipCreatService salesSlipCreatService;

  /**
   * 매출전표 생성 목록 조회
   */
  @Operation(summary = "매출전표 생성 - 목록 조회", description = "검색 조건에 맞는 출하 데이터 목록을 조회합니다.")
  @GetMapping("/selectSalesSlipCreatList")
  public ResponseEntity<ApiResponse<List<SalesSlipCreatListResponse>>> selectSalesSlipCreatList(
      @Valid @ModelAttribute SalesSlipCreatSrchRequest request) {
    log.info("매출전표 생성 목록 조회 API 호출 - 검색 조건: {}", request);
    List<SalesSlipCreatListResponse> result =
        salesSlipCreatService.selectSalesSlipCreatList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 매출전표 생성 데이터 저장
   */
  @Operation(summary = "매출전표 생성 - 데이터 저장", description = "매출전표 생성 데이터를 저장합니다.")
  @PostMapping("/saveSalesSlipCreat")
  public ResponseEntity<ApiResponse<Integer>> saveSalesSlipCreat(
      @Valid @RequestBody SalesSlipCreatSaveRequest request) {
    log.info("매출전표 생성 저장 API 호출 - 데이터 건수: {}", request.getList().size());
    int result = salesSlipCreatService.saveSalesSlipCreat(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 매출이관
   */
  @Operation(summary = "매출전표 생성 - 매출이관", description = "선택된 출하 데이터를 매출 전표로 이관합니다.")
  @PostMapping("/transferSalesSlip")
  public ResponseEntity<ApiResponse<SalesSlipTransferResponse>> transferSalesSlip(
      @Valid @RequestBody SalesSlipTransferRequest request) {
    log.info("매출이관 API 호출 - 문서 ID: {}", request.getDocId());
    SalesSlipTransferResponse result = salesSlipCreatService.transferSalesSlip(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}


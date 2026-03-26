/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MainDashboardController.java (system-service)
 * 설명        : 메인 대시보드 위젯 데이터 API 컨트롤러 (여러 위젯용 단일 진입점)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (매출 현황, 추후 위젯별 엔드포인트 추가)
 * - 2026.03.10 : 카테고리 리스트(제품) API 추가 (demo 19-31 라인 반영)
 * - 2026.03.10 : 다른 컨트롤러 패턴 정렬 (import 순서, 반환 스타일, 메서드 주석)
 */
package com.ocic.onerp.system.main.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.main.dto.CardUsageResponse;
import com.ocic.onerp.system.main.dto.CategoryListResponse;
import com.ocic.onerp.system.main.dto.CustTop5Response;
import com.ocic.onerp.system.main.dto.MainSalesSearchRequest;
import com.ocic.onerp.system.main.dto.SalesStatusResponse;
import com.ocic.onerp.system.main.service.MainDashboardService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 메인 대시보드 위젯 데이터 API.
 * 하나의 컨트롤러로 여러 위젯(거래처 매출, 카드 사용, 매출 개요 등) API를 제공하며,
 * 새 위젯 추가 시 동일 컨트롤러에 메서드만 추가하면 됩니다.
 */
@Tag(name = "메인 대시보드 API", description = "메인 대시보드 위젯별 데이터 조회 API")
@Slf4j
@RestController
@RequestMapping("/system/main/dashboard")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class MainDashboardController {

  private final MainDashboardService mainDashboardService;

  @Operation(summary = "카테고리 리스트(제품)", description = "대시보드 TOP5 거래처 매출 위젯 카테고리(제품) 리스트 조회")
  @PostMapping("/category/list")
  public ResponseEntity<ApiResponse<CategoryListResponse>> getCategoryList(
      @RequestBody(required = false) MainSalesSearchRequest request) {
    MainSalesSearchRequest search = request != null ? request : MainSalesSearchRequest.builder().build();
    return ResponseEntity.ok(ApiResponse.success(mainDashboardService.selectCategoryList(search)));
  }

  @Operation(summary = "거래처별 매출 현황", description = "대시보드 매출 현황 위젯 데이터 조회")
  @PostMapping("/sales/status")
  public ResponseEntity<ApiResponse<SalesStatusResponse>> getSalesStatus(
      @RequestBody(required = false) MainSalesSearchRequest request) {
    MainSalesSearchRequest search = request != null ? request : MainSalesSearchRequest.builder().build();
    return ResponseEntity.ok(ApiResponse.success(mainDashboardService.selectSalesStatus(search)));
  }

  @Operation(summary = "TOP5 거래처 매출", description = "대시보드 TOP5 거래처 매출 위젯 데이터 조회")
  @PostMapping("/cust/top5")
  public ResponseEntity<ApiResponse<CustTop5Response>> getCustOfMatTop5List(
      @RequestBody(required = false) MainSalesSearchRequest request) {
    MainSalesSearchRequest search = request != null ? request : MainSalesSearchRequest.builder().build();
    return ResponseEntity.ok(ApiResponse.success(mainDashboardService.selectCustOfMatTop5List(search)));
  }

  @Operation(summary = "카드 사용 현황", description = "대시보드 카드 사용 현황(월 합계·최근 1건) 조회")
  @PostMapping("/card/usage")
  public ResponseEntity<ApiResponse<CardUsageResponse>> getCardUsage(
      @RequestBody(required = false) MainSalesSearchRequest request) {
    MainSalesSearchRequest search = request != null ? request : MainSalesSearchRequest.builder().build();
    return ResponseEntity.ok(ApiResponse.success(mainDashboardService.selectCardUsage(search)));
  }
}

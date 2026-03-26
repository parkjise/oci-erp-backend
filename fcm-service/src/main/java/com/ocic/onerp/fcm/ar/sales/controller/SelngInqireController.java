/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SelngInqireController.java (fcm-service)
 * 설명        : 매출내역 조회 API 컨트롤러
 * 변경이력    :
 * - 2026.01.15 : 고은서 (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.SelngInqireSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngInqireListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngInqireDetailResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.SelngInqireDetailSrchRequest;
import com.ocic.onerp.fcm.ar.sales.service.SelngInqireService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "매출내역 조회 API", description = "매출내역 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SelngInqireController {

  private final SelngInqireService selngInqireService;

  /**
   * 매출내역 목록 조회
   */
  @Operation(summary = "매출내역 목록 조회", description = "검색조건에 맞는 매출내역 목록을 조회합니다.")
  @PostMapping("/selectSelngInqireList")
  public ResponseEntity<ApiResponse<List<SelngInqireListResponse>>> selectSelngInqireList(
      @Valid @RequestBody SelngInqireSrchRequest request) {
    log.info("매출내역 목록 조회 API 호출 - 검색 조건: {}", request);
    List<SelngInqireListResponse> result = 
        selngInqireService.selectSelngInqireList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 매출내역 상세 조회
   */
  @Operation(summary = "매출내역 상세 조회", description = "매출내역 상세를 조회합니다.")
  @PostMapping("/selectSelngInqireDetail")
  public ResponseEntity<ApiResponse<List<SelngInqireDetailResponse>>> selectSelngInqireDetail(
      @Valid @RequestBody SelngInqireDetailSrchRequest request) {
    log.info("매출내역 상세 조회 API 호출 - 검색 조건: {}", request);
    System.out.println("매출 상세 내역 조회");
    List<SelngInqireDetailResponse> result =
        selngInqireService.selectSelngInqireDetail(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SelngSlipInqireController.java (fcm-service)
 * 설명        : 매출전표 조회 API 컨트롤러
 * 변경이력    :
 * - 2025.12.XX : 최초 작성
 */
package com.ocic.onerp.fcm.ar.sales.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.SelngSlipInqireSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngSlipInqireListResponse;
import com.ocic.onerp.fcm.ar.sales.service.SelngSlipInqireService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "매출전표 조회 API", description = "매출전표 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SelngSlipInqireController {

  private final SelngSlipInqireService selngSlipInqireService;

  /**
   * 매출전표 목록 조회
   */
  @Operation(summary = "매출전표 목록 조회", description = "검색조건에 맞는 매출전표 목록을 조회합니다.")
  @PostMapping("/selectSelngSlipInqireList")
  public ResponseEntity<ApiResponse<List<SelngSlipInqireListResponse>>> selectSelngSlipInqireList(
      @Valid @RequestBody SelngSlipInqireSrchRequest request) {
    List<SelngSlipInqireListResponse> result = selngSlipInqireService.selectSelngSlipInqireList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}


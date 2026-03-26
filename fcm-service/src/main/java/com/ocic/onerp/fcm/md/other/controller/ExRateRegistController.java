/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistController.java (fcm-service)
 * 설명        : 환율 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.ExRateRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.ExRateRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.ExRateRegistCountResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ExRateRegistListResponse;
import com.ocic.onerp.fcm.md.other.service.ExRateRegistService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "환율 등록 API", description = "환율 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/other/exchange-rates")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ExRateRegistController {

  private final ExRateRegistService exRateRegistService;

  /**
   * 환율 등록 메인 목록 조회
   */
  @Operation(summary = "환율 등록 - 목록 조회", description = "검색조건에 맞는 환율 목록을 조회합니다.")
  @GetMapping("/list")
  public ResponseEntity<ApiResponse<List<ExRateRegistListResponse>>> selectExRateRegistList(
      @Valid @ModelAttribute ExRateRegistSrchRequest request) {
    List<ExRateRegistListResponse> result = exRateRegistService.selectExRateRegistList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 환율 등록 중복 건수 조회
   */
  @Operation(summary = "환율 등록 - 중복 건수 조회", description = "복사 목적지에 존재하는 건수를 조회합니다.")
  @GetMapping("/count")
  public ResponseEntity<ApiResponse<ExRateRegistCountResponse>> selectExRateRegistCount(
      @Valid @ModelAttribute ExRateRegistSrchRequest request) {
    ExRateRegistCountResponse result = exRateRegistService.selectExRateRegistCount(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 환율 등록 메인 저장
   */
  @Operation(summary = "환율 등록 - 저장", description = "환율을 저장합니다.")
  @PostMapping("/save")
  public ResponseEntity<ApiResponse<Void>> saveExRateRegist(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody ExRateRegistSaveRequest request) {
    exRateRegistService.saveExRateRegist(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 환율 등록 복사
   */
  @Operation(summary = "환율 등록 - 복사", description = "환율을 복사합니다.")
  @PostMapping("/copy")
  public ResponseEntity<ApiResponse<Integer>> cloneExRateRegist(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody ExRateRegistSrchRequest request) {
    Integer result = exRateRegistService.cloneExRateRegist(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

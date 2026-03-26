/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluController.java (fcm-service)
 * 설명        : 외화평가 API 컨트롤러
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluCreatRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluDeleteRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluReverseRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluDetailListResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluHderListResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluResultResponse;
import com.ocic.onerp.fcm.gl.settlement.service.FrgnCurrRevaluService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "외화평가 API", description = "외화평가에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/settlement")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class FrgnCurrRevaluController {

  private final FrgnCurrRevaluService frgnCurrRevaluService;

  /**
   * 외화평가 헤더 목록 조회
   */
  @Operation(summary = "외화평가 헤더 목록 조회", description = "검색조건에 맞는 외화평가 헤더 목록을 조회합니다.")
  @PostMapping("/selectFrgnCurrRevaluHderList")
  public ResponseEntity<ApiResponse<List<FrgnCurrRevaluHderListResponse>>> selectFrgnCurrRevaluHderList(
      @Valid @RequestBody FrgnCurrRevaluSrchRequest request) {
    List<FrgnCurrRevaluHderListResponse> result = frgnCurrRevaluService.selectFrgnCurrRevaluHderList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 외화평가 상세 목록 조회
   */
  @Operation(summary = "외화평가 상세 목록 조회", description = "검색조건에 맞는 외화평가 상세 목록을 조회합니다.")
  @PostMapping("/selectFrgnCurrRevaluDetailList")
  public ResponseEntity<ApiResponse<List<FrgnCurrRevaluDetailListResponse>>> selectFrgnCurrRevaluDetailList(
      @Valid @RequestBody FrgnCurrRevaluSrchRequest request) {
    List<FrgnCurrRevaluDetailListResponse> result = frgnCurrRevaluService.selectFrgnCurrRevaluDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 외화평가 생성
   */
  @Operation(summary = "외화평가 생성", description = "외화평가 데이터를 생성합니다.")
  @PostMapping("/createFrgnCurrRevalu")
  public ResponseEntity<ApiResponse<FrgnCurrRevaluResultResponse>> createFrgnCurrRevalu(
      @Valid @RequestBody FrgnCurrRevaluCreatRequest request) {
    FrgnCurrRevaluResultResponse result = frgnCurrRevaluService.createFrgnCurrRevalu(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 외화평가 삭제
   */
  @Operation(summary = "외화평가 삭제", description = "외화평가 데이터를 삭제합니다.")
  @PostMapping("/deleteFrgnCurrRevalu")
  public ResponseEntity<ApiResponse<FrgnCurrRevaluResultResponse>> deleteFrgnCurrRevalu(
      @Valid @RequestBody FrgnCurrRevaluDeleteRequest request) {
    FrgnCurrRevaluResultResponse result = frgnCurrRevaluService.deleteFrgnCurrRevalu(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 외화평가 Reverse
   */
  @Operation(summary = "외화평가 Reverse", description = "외화평가 전표를 Reverse합니다.")
  @PostMapping("/reverseFrgnCurrRevalu")
  public ResponseEntity<ApiResponse<FrgnCurrRevaluResultResponse>> reverseFrgnCurrRevalu(
      @Valid @RequestBody FrgnCurrRevaluReverseRequest request) {
    FrgnCurrRevaluResultResponse result = frgnCurrRevaluService.reverseFrgnCurrRevalu(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}


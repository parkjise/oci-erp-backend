/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementController.java (fcm-service)
 * 설명        : 지급조건 등록(선급비용 정산 처리) API 컨트롤러
 * 변경이력    :
 * - 2025.12.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseSettlementProcRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseSettlementSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseSettlementDetailResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseSettlementProcResponse;
import com.ocic.onerp.fcm.gl.settlement.service.PrepaidExpenseSettlementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "선급비용 정산 처리 API", description = "선급비용 정산 처리 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/settlement")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PrepaidExpenseSettlementController {

  private final PrepaidExpenseSettlementService prepaidExpenseSettlementService;

  /**
   * 지급조건 등록 상세 목록 조회
   */
  @Operation(summary = "선급비용 정산 처리 상세 목록 조회", description = "검색조건에 맞는 선급비용 정산 처리 상세 목록을 조회합니다.")
  @PostMapping("/selectPrepaidExpenseSettlementDetailList")
  public ResponseEntity<ApiResponse<List<PrepaidExpenseSettlementDetailResponse>>> selectPrepaidExpenseSettlementDetailList(
      @Valid @RequestBody PrepaidExpenseSettlementSrchRequest request) {
    List<PrepaidExpenseSettlementDetailResponse> result = prepaidExpenseSettlementService.selectPrepaidExpenseSettlementDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * GL 수기처리 업데이트
   */
  @Operation(summary = "선급비용 정산 처리 GL 수기처리 여부 업데이트", description = "선택한 행의 선급비용 정산 처리 GL 수기처리 여부를 업데이트합니다.")
  @PostMapping("/updatePrepaidExpenseSettlementGlgu")
  public ResponseEntity<ApiResponse<Void>> updatePrepaidExpenseSettlementGlgu(
      @Valid @RequestBody List<PrepaidExpenseSettlementDetailResponse> request) {
    prepaidExpenseSettlementService.updatePrepaidExpenseSettlementGlgu(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 전표 생성
   */
  @Operation(summary = "선급비용 정산 처리 전표 생성", description = "선급비용 정산 처리 전표를 생성합니다.")
  @PostMapping("/createPrepaidExpenseSettlementSlip")
  public ResponseEntity<ApiResponse<PrepaidExpenseSettlementProcResponse>> createPrepaidExpenseSettlementSlip(
      @Valid @RequestBody PrepaidExpenseSettlementProcRequest request) {
    PrepaidExpenseSettlementProcResponse result = prepaidExpenseSettlementService.createPrepaidExpenseSettlementSlip(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 취소
   */
  @Operation(summary = "선급비용 정산 처리 전표 취소", description = "선급비용 정산 처리 전표를 취소합니다.")
  @PostMapping("/cancelPrepaidExpenseSettlementSlip")
  public ResponseEntity<ApiResponse<PrepaidExpenseSettlementProcResponse>> cancelPrepaidExpenseSettlementSlip(
      @Valid @RequestBody PrepaidExpenseSettlementProcRequest request) {
    PrepaidExpenseSettlementProcResponse result = prepaidExpenseSettlementService.cancelPrepaidExpenseSettlementSlip(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}


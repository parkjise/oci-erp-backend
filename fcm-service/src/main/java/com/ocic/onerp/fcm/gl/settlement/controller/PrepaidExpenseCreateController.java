/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateController.java (fcm-service)
 * 설명        : 선급비용자료생성 API 컨트롤러
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseCreateSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseCreateSaveRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseCreateListResponse;
import com.ocic.onerp.fcm.gl.settlement.service.PrepaidExpenseCreateService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "선급비용자료생성 API", description = "선급비용자료생성에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/settlement")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PrepaidExpenseCreateController {

  private final PrepaidExpenseCreateService prepaidExpenseCreateService;

  /**
   * 선급비용자료생성 목록 조회
   */
  @Operation(summary = "선급비용자료생성 목록 조회", description = "검색조건에 맞는 선급비용자료생성 목록을 조회합니다.")
  @PostMapping("/selectPrepaidExpenseCreateList")
  public ResponseEntity<ApiResponse<List<PrepaidExpenseCreateListResponse>>> selectPrepaidExpenseCreateList(
      @Valid @RequestBody PrepaidExpenseCreateSrchRequest request) {
    List<PrepaidExpenseCreateListResponse> result = prepaidExpenseCreateService.selectPrepaidExpenseCreateList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 선급비용자료생성 신규자료검색
   */
  @Operation(summary = "선급비용자료생성 신규자료검색", description = "신규 선급비용자료를 검색합니다.")
  @PostMapping("/selectNewPrepaidExpenseCreateList")
  public ResponseEntity<ApiResponse<List<PrepaidExpenseCreateListResponse>>> selectNewPrepaidExpenseCreateList(
      @Valid @RequestBody PrepaidExpenseCreateSrchRequest request) {
    List<PrepaidExpenseCreateListResponse> result = prepaidExpenseCreateService.selectNewPrepaidExpenseCreateList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 선급비용자료생성 저장 (통합)
   * 헤더와 상세를 저장하고 인보이스라인을 업데이트합니다.
   * rowStatus가 "C"인 경우만 처리합니다.
   */
  @Operation(summary = "선급비용자료생성 저장", description = "선급비용자료를 저장합니다. 헤더와 상세를 저장하고 인보이스라인의 PREPAID_EXP를 'Y'로 업데이트합니다.")
  @PostMapping("/savePrepaidExpenseCreate")
  public ResponseEntity<ApiResponse<Void>> savePrepaidExpenseCreate(
      @Valid @RequestBody PrepaidExpenseCreateSaveRequest request) {
    prepaidExpenseCreateService.savePrepaidExpenseCreate(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 선급비용자료생성 삭제
   * 헤더와 상세를 삭제하고 인보이스라인을 업데이트합니다.
   * rowStatus가 "D"인 경우만 처리합니다.
   */
  @Operation(summary = "선급비용자료생성 삭제", description = "선급비용자료를 삭제합니다. 헤더와 상세를 삭제하고 인보이스라인의 PREPAID_EXP를 'N'으로 업데이트합니다.")
  @PostMapping("/deletePrepaidExpenseCreate")
  public ResponseEntity<ApiResponse<Void>> deletePrepaidExpenseCreate(
      @Valid @RequestBody PrepaidExpenseCreateSaveRequest request) {
    prepaidExpenseCreateService.deletePrepaidExpenseCreate(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}










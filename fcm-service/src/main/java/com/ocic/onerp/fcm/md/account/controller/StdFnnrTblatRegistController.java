/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StdFnnrTblatRegistController.java (fcm-service)
 * 설명        : 표준재무제표 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistDetailSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistMainSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.StdFnnrTblatRegistDetailListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.StdFnnrTblatRegistMainListResponse;
import com.ocic.onerp.fcm.md.account.service.StdFnnrTblatRegistService;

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

@Tag(name = "표준재무제표 등록 API", description = "표준재무제표 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/account")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class StdFnnrTblatRegistController {

  private final StdFnnrTblatRegistService stdFnnrTblatRegistService;

  /**
   * 표준재무제표 등록 - 메인 목록 조회
   */
  @Operation(summary = "표준재무제표 등록 - 메인 목록 조회", description = "표준재무제표 등록 메인 목록을 조회합니다.")
  @GetMapping("/financial-statements/main/list")
  public ResponseEntity<ApiResponse<List<StdFnnrTblatRegistMainListResponse>>> selectStdFnnrTblatRegistMainList(
      @Valid @ModelAttribute StdFnnrTblatRegistSrchRequest request) {
    List<StdFnnrTblatRegistMainListResponse> result = stdFnnrTblatRegistService
        .selectStdFnnrTblatRegistMainList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 표준재무제표 등록 - 상세 목록 조회
   */
  @Operation(summary = "표준재무제표 등록 - 상세 목록 조회", description = "표준재무제표 등록 상세 목록을 조회합니다.")
  @GetMapping("/financial-statements/detail/list")
  public ResponseEntity<ApiResponse<List<StdFnnrTblatRegistDetailListResponse>>> selectStdFnnrTblatRegistDetailList(
      @Valid @ModelAttribute StdFnnrTblatRegistSrchRequest request) {
    List<StdFnnrTblatRegistDetailListResponse> result = stdFnnrTblatRegistService
        .selectStdFnnrTblatRegistDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 표준재무제표 등록 - 메인 저장
   */
  @Operation(summary = "표준재무제표 등록 - 메인 저장", description = "표준재무제표 등록 메인을 저장합니다.")
  @PostMapping("/financial-statements/main/save")
  public ResponseEntity<ApiResponse<Void>> saveStdFnnrTblatRegistMain(
      @Valid @RequestBody StdFnnrTblatRegistMainSaveRequest request) {
    stdFnnrTblatRegistService.saveStdFnnrTblatRegistMain(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 표준재무제표 등록 - 상세 저장
   */
  @Operation(summary = "표준재무제표 등록 - 상세 저장", description = "표준재무제표 등록 상세를 저장합니다.")
  @PostMapping("/financial-statements/detail/save")
  public ResponseEntity<ApiResponse<Void>> saveStdFnnrTblatRegistDetail(
      @Valid @RequestBody StdFnnrTblatRegistDetailSaveRequest request) {
    stdFnnrTblatRegistService.saveStdFnnrTblatRegistDetail(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageController.java (fcm-service)
 * 설명        : 마감 TAG 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.closing.dto.ClosTagManageHderData;
import com.ocic.onerp.fcm.gl.closing.dto.request.ClosTagManageCreatRequest;
import com.ocic.onerp.fcm.gl.closing.dto.request.ClosTagManageSaveRequest;
import com.ocic.onerp.fcm.gl.closing.dto.request.ClosTagManageSrchRequest;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageDetailListResponse;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageListResponse;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageProcResponse;
import com.ocic.onerp.fcm.gl.closing.service.ClosTagManageService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "마감 TAG 관리 API", description = "마감 TAG 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/closing")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ClosTagManageController {

  private final ClosTagManageService closTagManageService;

  /**
   * 마감 TAG 관리 목록 조회
   */
  @Operation(summary = "마감 TAG 관리 목록 조회", description = "검색조건에 맞는 마감 TAG 관리 목록을 조회합니다.")
  @PostMapping("/selectClosTagManageList")
  public ResponseEntity<ApiResponse<List<ClosTagManageListResponse>>> selectClosTagManageList(
      @Valid @RequestBody ClosTagManageSrchRequest request) {
    List<ClosTagManageListResponse> result = closTagManageService.selectClosTagManageList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 마감 TAG 관리 상세 목록 조회
   */
  @Operation(summary = "마감 TAG 관리 상세 목록 조회", description = "검색조건에 맞는 마감 TAG 관리 상세 목록을 조회합니다.")
  @PostMapping("/selectClosTagManageDetailList")
  public ResponseEntity<ApiResponse<List<ClosTagManageDetailListResponse>>> selectClosTagManageDetailList(
      @Valid @RequestBody ClosTagManageSrchRequest request) {
    List<ClosTagManageDetailListResponse> result = closTagManageService.selectClosTagManageDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 마감 TAG 관리 헤더/상세 저장
   */
  @Operation(summary = "마감 TAG 관리 헤더/상세 저장", description = "마감 TAG 관리 헤더와 상세를 저장합니다.")
  @PostMapping("/saveClosTagManageHderDetail")
  public ResponseEntity<ApiResponse<ClosTagManageProcResponse>> saveClosTagManageHderDetail(
      @Valid @RequestBody ClosTagManageSaveRequest request) {
    ClosTagManageProcResponse result = closTagManageService.saveClosTagManageHderDetail(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 마감 TAG 관리 GL 업데이트
   */
  @Operation(summary = "마감 TAG 관리 GL 업데이트", description = "마감 TAG 관리 GL을 업데이트합니다.")
  @PostMapping("/updateClosTagManageGL")
  public ResponseEntity<ApiResponse<ClosTagManageProcResponse>> updateClosTagManageGL(
      @Valid @RequestBody ClosTagManageHderData request) {
    ClosTagManageProcResponse result = closTagManageService.updateClosTagManageGL(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 마감 TAG 관리 TAG 생성
   */
  @Operation(summary = "마감 TAG 관리 TAG 생성", description = "마감 TAG 관리 TAG를 생성합니다.")
  @PostMapping("/createClosTagManageTag")
  public ResponseEntity<ApiResponse<ClosTagManageProcResponse>> createClosTagManageTag(
      @Valid @RequestBody ClosTagManageCreatRequest request) {
    ClosTagManageProcResponse result = closTagManageService.createClosTagManageTag(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

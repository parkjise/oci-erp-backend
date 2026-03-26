/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FACommonController.java (fcm-service)
 * 설명        : 고정자산 템플릿 API 컨트롤러
 * 변경이력    :
 * - 2026.01.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAAssetMasterSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAFixCodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAAssetMasterListResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAFixCodeListResponse;
import com.ocic.onerp.fcm.fa.asset.service.FACommonService;

import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "고정자산 공통 API", description = "고정자산에서 공통적으로 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/fa/asset")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class FACommonController {

  private final FACommonService fACommonService;

  /**
   * 고정자산 공통 - 소분류 목록 조회
   */
  @Operation(summary = "고정자산 공통 - 소분류 팝업 목록 조회", description = "고정자산 소분류 팝업 목록을 조회합니다.")
  @GetMapping("/fdst-fix-scode-list")
  public ResponseEntity<ApiResponse<List<FAFixCodeListResponse>>> selectFixScodeList(
      @Valid @ModelAttribute FAFixCodeSrchRequest request) {
    List<FAFixCodeListResponse> result = fACommonService.selectFixScodeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 고정자산 공통 - 팝업 목록 조회
   */
  @Operation(summary = "고정자산 공통 - 팝업 목록 조회", description = "고정자산 팝업 목록을 조회합니다.")
  @GetMapping("/fdst-asset-master-list")
  public ResponseEntity<ApiResponse<List<FAAssetMasterListResponse>>> selectAssetMasterList(
      @Valid @ModelAttribute FAAssetMasterSrchRequest request) {
    List<FAAssetMasterListResponse> result = fACommonService.selectAssetMasterList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 고정자산 공통 - 대분류 팝업 목록 조회
   */
  @Operation(summary = "고정자산 공통 - 대분류 팝업 목록 조회", description = "고정자산 대분류 팝업 목록을 조회합니다.")
  @GetMapping("/fdst-fix-lcode-list")
  public ResponseEntity<ApiResponse<List<FAFixCodeListResponse>>> selectFixLcodeList(
      @Valid @ModelAttribute FAFixCodeSrchRequest request) {
    List<FAFixCodeListResponse> result = fACommonService.selectFixLcodeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

}

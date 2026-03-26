/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAScodeController.java (fcm-service)
 * 설명        : 고정자산 세부분류 API 컨트롤러
 * 변경이력    :
 * - 2026.01.22 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAScodeResponse;
import com.ocic.onerp.fcm.fa.asset.service.FAScodeService;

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

@Tag(name = "고정자산 세부분류 API", description = "고정자산 세부분류에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/fa/asset")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class FAScodeController {

  private final FAScodeService fAScodeService;

  /**
   * 고정자산 세부분류 - 목록 조회
   */
  @Operation(summary = "고정자산 세부분류 - 목록 조회", description = "고정자산 세부분류 목록을 조회합니다.")
  @GetMapping("/select-scode-list")
  public ResponseEntity<ApiResponse<List<FAScodeResponse>>> selectFAScodeList(
      @Valid @ModelAttribute FAScodeSrchRequest request) {
    List<FAScodeResponse> result = fAScodeService.selectFAScodeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 고정자산 세부분류 - 저장
   */
  @Operation(summary = "고정자산 세부분류 - 저장", description = "고정자산 세부분류 저장합니다.")
  @PostMapping("/save-scode-list")
  public ResponseEntity<ApiResponse<Void>> saveFAScodeList(
      @Valid @RequestBody FAScodeSaveRequest request,
      HttpServletRequest httpServletRequest) {
    fAScodeService.saveFAScodeList(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

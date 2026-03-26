/*
 * 프로젝트 명  : ONERP
 * 파일 명     : YyCyfdPopupController.java (fcm-service)
 * 설명        : 연이월 팝업 API 컨트롤러
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.closing.popup.dto.request.YyCyfdPopupSrchRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.YyCyfdPopupProcResponse;
import com.ocic.onerp.fcm.gl.closing.popup.service.YyCyfdPopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "연이월 팝업 API", description = "연이월 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/closing/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class YyCyfdPopupController {

  private final YyCyfdPopupService yyCyfdPopupService;

  /**
   * 연이월 처리
   * 회계연도 간 잔액을 이월 처리합니다.
   */
  @Operation(summary = "연이월 처리", description = "회계연도 간 잔액을 이월 처리합니다.")
  @PostMapping("/processYyCyfd")
  public ResponseEntity<ApiResponse<YyCyfdPopupProcResponse>> processYyCyfd(
      @Valid @RequestBody YyCyfdPopupSrchRequest request) {
    YyCyfdPopupProcResponse result = yyCyfdPopupService.processYyCyfd(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}


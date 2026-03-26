/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosingCheckController.java (fcm-service)
 * 설명        : 마감 체크 API 컨트롤러
 * 변경이력    :
 * - 2026.01.06 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.closing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.com.closing.dto.AutoPostCheckRequest;
import com.ocic.onerp.com.closing.service.ClosingCheckService;
import com.ocic.onerp.com.closing.dto.ClosingCheckRequest;
import com.ocic.onerp.com.closing.dto.ClosingCheckResponse;
import com.ocic.onerp.common.response.ApiResponse;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "마감 체크 API", description = "회계 일자 및 모듈 마감 여부를 체크합니다.")
@RestController
@RequestMapping("/com/closing")
public class ClosingCheckController {

  @Autowired
  private ClosingCheckService closingCheckService;

  /**
   * 마감 여부 체크
   */
  @Operation(summary = "마감 여부 체크", description = "입력된 일자와 모듈에 대해 마감 여부를 확인합니다.")
  @PostMapping("/check")
  public ResponseEntity<ClosingCheckResponse> checkClosing(
      @RequestBody ClosingCheckRequest request) {
    if (request.getNotException() == null || !request.getNotException()) {
      return ResponseEntity.ok(closingCheckService.checkClosingStatus(request));
    } else {
      return ResponseEntity.ok(closingCheckService.checkClosingStatusNotException(request));
    }
  }

  /**
   * 전표 자동 전기 여부 확인
   */
  @Operation(summary = "전표 자동 전기 여부 확인", description = "입력된 모듈에 대해 전표의 자동 전기 여부를 확인합니다.")
  @GetMapping("/is-auto-post")
  public ResponseEntity<ApiResponse<String>> checkClosing(
      @Valid @ModelAttribute AutoPostCheckRequest request) {
    String result = closingCheckService.getAutoPostYn(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

}

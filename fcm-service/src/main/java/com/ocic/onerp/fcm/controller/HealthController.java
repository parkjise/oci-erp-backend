/*
 * 프로젝트 명  : ONERP
 * 파일 명     : HealthController.java (fcm-service)
 * 설명        : FCM 서비스의 Health Check 컨트롤러
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.fcm.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Health Check", description = "FCM 서비스의 헬스 체크 API")
@RestController
@RequestMapping("/fcm/health")
public class HealthController {

  /**
   * <pre>
   * 1. MethodName : health
   * 2. Description: FCM 서비스의 헬스 체크를 수행합니다.
   * </pre>
   * 
   * @return 서비스 상태 정보
   */
  @Operation(summary = "헬스 체크", description = "FCM 서비스의 상태를 확인합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<String>> health() {
    return ResponseEntity.ok(ApiResponse.success("FCM Service is running"));
  }
}


/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MainController.java (system-service)
 * 설명        : 메인 화면 초기 데이터 조회 API 컨트롤러
 * 변경이력    :
 * - 2025.11.18 : 최초 작성
 * - 2026.03.10 : 다른 컨트롤러 패턴 정렬 (import 순서, 반환 스타일, @Operation)
 */
package com.ocic.onerp.system.main.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.main.dto.MainInitResponse;
import com.ocic.onerp.system.main.service.MainService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 메인 화면 초기 데이터 조회 API 컨트롤러
 */
@Tag(name = "메인 화면 API", description = "메인 화면 초기 데이터 조회 API")
@Slf4j
@RestController
@RequestMapping("/system/main")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class MainController {

  private final MainService mainService;

  @Operation(summary = "초기 데이터 조회", description = "메인 화면 초기화에 필요한 메뉴 리스트를 조회합니다.")
  @GetMapping("/init")
  public ResponseEntity<ApiResponse<MainInitResponse>> getInitData() {
    return ResponseEntity.ok(ApiResponse.success(mainService.getInitData()));
  }
}




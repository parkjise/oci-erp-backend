/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DashboardController.java (system-service)
 * 설명        : 대시보드(사용자 위젯 배치) API 컨트롤러
 * 변경이력    :
 * - 2026.03.06 : 김민수 (최초작성)
 */
package com.ocic.onerp.system.pgm.access.dashboard.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.access.dashboard.dto.UserDashboardPlacementDto;
import com.ocic.onerp.system.pgm.access.dashboard.dto.UserDashboardPlacementSaveRequest;
import com.ocic.onerp.system.pgm.access.dashboard.service.UserDashboardPlacementService;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "대시보드 API", description = "사용자 대시보드 위젯 배치 조회/저장")
@Slf4j
@RestController
@RequestMapping("/system/pgm/access/dashboard")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class DashboardController {

  private final UserDashboardPlacementService userDashboardPlacementService;

  @Operation(summary = "나의 대시보드 배치 조회", description = "로그인한 사용자의 대시보드 위젯 배치(영역별) 목록을 조회합니다. mainType(레이아웃 ID)으로 필터링 가능.")
  @GetMapping("/placement")
  public ResponseEntity<ApiResponse<List<UserDashboardPlacementDto>>> getMyPlacement(
      @RequestParam(value = "mainType", required = false) String mainType) {
    return ResponseEntity.ok(ApiResponse.success(userDashboardPlacementService.getMyPlacement(mainType)));
  }

  @Operation(summary = "나의 대시보드 배치 저장", description = "로그인한 사용자의 대시보드 위젯 배치를 저장합니다.")
  @PostMapping("/placement")
  public ResponseEntity<ApiResponse<Void>> saveMyPlacement(
      @Valid @RequestBody UserDashboardPlacementSaveRequest request) {
    userDashboardPlacementService.saveMyPlacement(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

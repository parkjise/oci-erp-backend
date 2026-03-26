/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DashboardLayoutController.java (system-service)
 * 설명        : 대시보드 레이아웃 템플릿 API 컨트롤러
 * 변경이력    :
 * - 2026.03.10 : 김민수 (최초작성)
 * - 2026.03.10 : pgm.dashboard → pgm.access.dashboard 통합
 */
package com.ocic.onerp.system.pgm.access.dashboard.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.access.dashboard.dto.DashboardLayoutTemplateDto;
import com.ocic.onerp.system.pgm.access.dashboard.service.DashboardLayoutService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "대시보드 레이아웃 템플릿 API", description = "레이아웃 템플릿 CRUD")
@Slf4j
@RestController
@RequestMapping("/system/pgm/access/dashboard/templates")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class DashboardLayoutController {

  private final DashboardLayoutService dashboardLayoutService;

  @Operation(summary = "레이아웃 템플릿 목록 조회")
  @GetMapping
  public ResponseEntity<ApiResponse<List<DashboardLayoutTemplateDto>>> getList() {
    return ResponseEntity.ok(ApiResponse.success(dashboardLayoutService.getList()));
  }

  @Operation(summary = "레이아웃 템플릿 단건 조회")
  @GetMapping("/{layoutId}")
  public ResponseEntity<ApiResponse<DashboardLayoutTemplateDto>> getById(
      @PathVariable("layoutId") String layoutId) {
    DashboardLayoutTemplateDto dto = dashboardLayoutService.getById(layoutId);
    return ResponseEntity.ok(ApiResponse.success(dto));
  }

  @Operation(summary = "레이아웃 템플릿 등록")
  @PostMapping
  public ResponseEntity<ApiResponse<DashboardLayoutTemplateDto>> create(
      @Valid @RequestBody DashboardLayoutTemplateDto dto) {
    return ResponseEntity.ok(ApiResponse.success(dashboardLayoutService.create(dto)));
  }

  @Operation(summary = "레이아웃 템플릿 수정")
  @PutMapping("/{layoutId}")
  public ResponseEntity<ApiResponse<DashboardLayoutTemplateDto>> update(
      @PathVariable("layoutId") String layoutId,
      @Valid @RequestBody DashboardLayoutTemplateDto dto) {
    return ResponseEntity.ok(ApiResponse.success(dashboardLayoutService.update(layoutId, dto)));
  }

  @Operation(summary = "레이아웃 템플릿 삭제")
  @DeleteMapping("/{layoutId}")
  public ResponseEntity<ApiResponse<Void>> delete(
      @PathVariable("layoutId") String layoutId) {
    dashboardLayoutService.delete(layoutId);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

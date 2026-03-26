/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiPermissionController.java (system-service)
 * 설명        : API 권한 관리 및 캐시 무효화 컨트롤러 (미사용)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.api.controller;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.security.service.ApiPermissionService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "API 권한 관리(미사용)", description = "API 권한 및 캐시 관리 API")
@Slf4j
@RestController
@RequestMapping("/system/api-permissions")
@ConditionalOnBean(ApiPermissionService.class)
@ConditionalOnProperty(name = "api.auto-register.enabled", havingValue = "true",
    matchIfMissing = false)
@SecurityRequirement(name = "Bearer Authentication")
public class ApiPermissionController {

  // 현재 미사용 상태 - 향후 필요 시 활성화 예정
  // private final ApiPermissionService apiPermissionService;

  // public ApiPermissionController(@Lazy ApiPermissionService apiPermissionService) {
  //   this.apiPermissionService = apiPermissionService;
  // }

  /**
   * 특정 역할-API 매핑의 권한 캐시 무효화
   * 현재 미사용 상태 - 향후 필요 시 활성화 예정
   */
  // @Operation(summary = "권한 캐시 무효화", description = "특정 역할 또는 API의 권한 캐시를 무효화합니다.")
  // @PostMapping("/cache/invalidate")
  // public ResponseEntity<ApiResponse<Void>> invalidateCache(
  //     @RequestParam(value = "roleNo", required = false) String roleNo, 
  //     @RequestParam(value = "apiId", required = false) String apiId) {
  //   // 구현 예정
  // }
}


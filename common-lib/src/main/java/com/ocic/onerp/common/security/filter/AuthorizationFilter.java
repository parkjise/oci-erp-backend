/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AuthorizationFilter.java (common-lib)
 * 설명        : API 권한 체크 필터 (서블릿 기반, 각 서비스에서 사용)
 *              Gateway에서 검증된 사용자 정보를 기반으로 DB에 등록된 API 권한을 체크합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.message.CommonMessageService;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.common.security.service.ApiPermissionLogService;
import com.ocic.onerp.common.security.service.ApiPermissionService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

@Slf4j
@Component
public class AuthorizationFilter extends OncePerRequestFilter {

  @Autowired(required = false)
  private ApiPermissionService apiPermissionService;

  @Autowired(required = false)
  private ApiPermissionLogService logService;

  @Autowired
  private CommonMessageService messageService;

  @Autowired
  private ObjectMapper objectMapper;

  private static final List<String> PERMITTED_PATHS = Arrays.asList("/auth/login", "/auth/refresh", "/auth/logout","/auth/reset-password","/auth/change-initial-password",
      "/auth/resources/",
      "/api/auth/login","/api/auth/reset-password","/api/auth/change-initial-password", "/api/auth/refresh", "/api/auth/logout", // /api prefix paths
      "/system/pgm/lang/label/translations", // 다국어 번역 조회 API는 Public Endpoint
      "/swagger-ui", "/swagger-ui.html", "/v3/api-docs", "/webjars", "/actuator");

  /**
   * API 권한 체크 수행 Gateway에서 검증된 사용자 정보를 기반으로 DB에 등록된 권한을 확인합니다.
   */
  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {

    String path = request.getRequestURI();
    String method = request.getMethod();

    if (isPermittedPath(path)) {
      filterChain.doFilter(request, response);
      return;
    }

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication == null || !authentication.isAuthenticated()) {
      log.warn("No authentication for path: {}", path);
      onAccessDenied(response, null, null, path, method, "Not authenticated");
      return;
    }

    String roles = null;
    if (authentication.getPrincipal() instanceof com.ocic.onerp.common.security.user.UserPrincipal) {
      roles = ((com.ocic.onerp.common.security.user.UserPrincipal) authentication.getPrincipal()).getRoles();
    }

    if (!StringUtils.hasText(roles)) {
      roles = authentication.getAuthorities().stream()
          .map(authority -> {
            String authorityStr = authority.getAuthority();
            return authorityStr.startsWith("ROLE_") ? authorityStr.substring(5) : authorityStr;
          })
          .reduce((a, b) -> a + "," + b)
          .orElse("");
    }

    String userId = authentication.getName();
    if (!StringUtils.hasText(roles)) {
      log.warn("No roles for user: {} on path: {}", userId, path);
      onAccessDenied(response, userId, roles, path, method, "No roles");
      return;
    }

    filterChain.doFilter(request, response);
  }

  private boolean isPermittedPath(String path) {
    return PERMITTED_PATHS.stream().anyMatch(path::startsWith);
  }

  private String convertToGatewayPath(String servicePath) {
    if (servicePath.startsWith("/api/")) {
      return servicePath;
    }
    if (servicePath.startsWith("/system/") || servicePath.startsWith("/auth/")
        || servicePath.startsWith("/fcm/")) {
      return "/api" + servicePath;
    }
    return servicePath;
  }

  private void onAccessDenied(HttpServletResponse response, String userId, String roles,
      String path, String method, String reason) throws IOException {
    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setCharacterEncoding("UTF-8");

    String locale = java.util.Locale.getDefault().getLanguage();
    String message = messageService.getMessage(ErrorCode.ACCESS_DENIED.getMessageKey(), null, locale);

    ApiResponse<Void> apiResponse = ApiResponse.fail(ErrorCode.ACCESS_DENIED.getCode(), message);

    try {
      String json = objectMapper.writeValueAsString(apiResponse);
      response.getWriter().write(json);
    } catch (Exception e) {
      log.error("Error writing access denied response", e);
      response.getWriter()
          .write("{\"success\":false,\"code\":\"403\",\"message\":\"Access Denied\"}");
    }
  }
}

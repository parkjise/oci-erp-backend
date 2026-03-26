/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InternalUserAuthenticationFilter.java (common-lib)
 * 설명        : Gateway에서 검증된 사용자 정보를 커스텀 헤더(X-User-Id 등)로부터 추출하여
 *              Spring Security 컨텍스트에 인증 정보를 설정하는 필터.
 *              내부 마이크로서비스에서 사용됩니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.filter;

import com.ocic.onerp.common.security.SecurityContextUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class InternalUserAuthenticationFilter extends OncePerRequestFilter {

  private final SecurityContextUtils securityContextUtils;

  private static final List<String> PERMITTED_PATHS = Arrays.asList(
      "/system/language", "/v3/api-docs", "/swagger-ui", "/webjars", "/actuator");

  @Override
  protected boolean shouldNotFilter(HttpServletRequest request) {
    String path = request.getRequestURI();
    return PERMITTED_PATHS.stream().anyMatch(path::startsWith);
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {

    String path = request.getRequestURI();
    log.debug("InternalUserAuthenticationFilter: Processing request for path: {}", path);

    String userId = request.getHeader("X-User-Id");
    String empCode = request.getHeader("X-Emp-Code");
    if (!StringUtils.hasText(empCode)) {
      empCode = userId;
    }

    String rawUserName = request.getHeader("X-User-Name");
    String userName = rawUserName;
    if (StringUtils.hasText(rawUserName)) {
      try {
        userName = URLDecoder.decode(rawUserName, StandardCharsets.UTF_8.toString());
      } catch (Exception e) {
        log.warn("Failed to decode X-User-Name: {}", rawUserName, e);
      }
    }

    String deptCode = request.getHeader("X-Dept-Code");
    String officeId = request.getHeader("X-Office-Id");
    String roles = request.getHeader("X-User-Roles");

    if (StringUtils.hasText(userId)) {
      try {
        Authentication authentication = securityContextUtils
            .getAuthenticationForInternalUser(userId, empCode, userName, deptCode, officeId, roles);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        log.debug("InternalUserAuthenticationFilter: Authenticated user '{}' for path: {}", userId, path);
      } catch (Exception e) {
        log.error("InternalUserAuthenticationFilter: Failed to set authentication for user '{}' on path {}: {}",
            userId, path, e.getMessage(), e);
        SecurityContextHolder.clearContext();
      }
    }

    filterChain.doFilter(request, response);
  }
}

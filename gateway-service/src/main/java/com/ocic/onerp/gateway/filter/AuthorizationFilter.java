/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AuthorizationFilter.java (gateway-service)
 * 설명        : Gateway 필터 (현재는 permitAll 경로 체크만 수행, 권한 체크는 비활성화)
 * 변경이력    :
 * - 2025.11.18 : ckkim (최초작성)
 */
package com.ocic.onerp.gateway.filter;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Component("gatewayAuthorizationFilter")
public class AuthorizationFilter implements GlobalFilter, Ordered {

  private static final List<String> PERMITTED_PATHS = Arrays.asList("/api/auth/login", "/api/auth/refresh",
      "/api/auth/reset-password", "/api/auth/change-initial-password",
      "/api/auth/logout",
      "/api/auth/resources/", "/api/system/language", // 다국어 조회 API는 Public Endpoint
      "/swagger-ui", "/swagger-ui.html", "/v3/api-docs",
      "/api/auth/v3/api-docs", "/api/system/v3/api-docs", "/api/fcm/v3/api-docs", "/api/appr/v3/api-docs", "/webjars");

  @Override
  public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
    String path = exchange.getRequest().getURI().getPath();

    if (isPermittedPath(path)) {
      log.debug("AuthorizationFilter: Path '{}' is permitted, skipping authorization check.", path);
      return chain.filter(exchange);
    }

    // 인증된 사용자 정보를 다운스트림 서비스로 전달하기 위해 헤더에 주입
    String userId = exchange.getAttribute("JWT_USER_ID");
    String roles = exchange.getAttribute("JWT_ROLES");
    String userName = exchange.getAttribute("JWT_USER_NAME");
    String deptCode = exchange.getAttribute("JWT_DEPT_CODE");
    String officeId = exchange.getAttribute("JWT_OFFICE_ID");
    String locale = exchange.getAttribute("JWT_LOCALE");

    if (userId != null) {
      log.debug("AuthorizationFilter: Injecting headers for user: {}", userId);

      String encodedUserName = userName;
      try {
        if (userName != null) {
          encodedUserName = URLEncoder.encode(userName, StandardCharsets.UTF_8.toString());
        }
      } catch (Exception e) {
        log.warn("Failed to encode userName: {}", userName, e);
      }

      String finalEncodedUserName = encodedUserName;

      ServerWebExchange mutatedExchange = exchange.mutate()
          .request(builder -> {
            addHeaderIfPresent(builder, "X-User-Id", userId);
            addHeaderIfPresent(builder, "X-User-Roles", roles);
            addHeaderIfPresent(builder, "X-User-Name", finalEncodedUserName);
            addHeaderIfPresent(builder, "X-Dept-Code", deptCode);
            addHeaderIfPresent(builder, "X-Office-Id", officeId);
            addHeaderIfPresent(builder, "X-User-Locale", locale);
          })
          .build();
      return chain.filter(mutatedExchange);
    }

    return chain.filter(exchange);
  }

  private boolean isPermittedPath(String path) {
    return PERMITTED_PATHS.stream().anyMatch(path::startsWith);
  }

  private void addHeaderIfPresent(org.springframework.http.server.reactive.ServerHttpRequest.Builder builder,
      String key, String value) {
    if (value != null) {
      builder.header(key, value);
    }
  }

  @Override
  public int getOrder() {
    // Spring Security 필터(AUTHENTICATION, AUTHORIZATION) 다음에 실행
    // SecurityWebFiltersOrder.AUTHENTICATION = -100
    // SecurityWebFiltersOrder.AUTHORIZATION = -200
    // 따라서 1로 설정하여 Spring Security 필터 이후에 실행
    return 1;
  }
}

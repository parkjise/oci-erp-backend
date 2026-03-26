/*
 * 프로젝트 명  : ONERP
 * 파일 명     : JwtTokenValidationFilter.java (gateway-service)
 * 설명        : 게이트웨이에서 JWT 토큰을 검증하고 사용자 정보를 다운스트림 서비스로 전달하는 글로벌 필터
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.gateway.filter;

import java.net.URI;
import java.util.Arrays;
import java.util.List;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import com.ocic.onerp.common.constants.OnerpConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtTokenValidationFilter implements GlobalFilter, Ordered {

  // 인증/권한 검증이 필요 없는 경로 목록을 명시적으로 정의 (정확한 매칭 또는 시작점 매칭)
  private static final List<String> PERMITTED_PATHS_EXACT = Arrays.asList("/api/auth/login", "/api/auth/refresh", "/api/auth/reset-password","/api/auth/change-initial-password",
      "/api/auth/logout", "/swagger-ui.html");
  private static final List<String> PERMITTED_PATHS_STARTS_WITH = Arrays.asList("/swagger-ui", // Swagger UI 정적 리소스
                                                                                               // (css, js 등)
      "/v3/api-docs", // Gateway 자체의 v3/api-docs (라우팅이 없는)
      "/webjars", // WebJars 리소스
      "/api/auth/v3/api-docs", // Auth Service의 OpenAPI 문서 프록시 경로
      "/api/system/v3/api-docs", // System Service의 OpenAPI 문서 프록시 경로
      "/api/fcm/v3/api-docs", // Fcm Service의 OpenAPI 문서 프록시 경로
      "/api/appr/v3/api-docs", // Appr Service의 OpenAPI 문서 프록시 경로
      "/api/system/pgm/lang/label/translations" // 다국어 번역 조회 API는 Public Endpoint (Frontend 배포 시 사용)
  );

  /**
   * <pre>
   * 1. MethodName : filter
   * 2. Description: 모든 게이트웨이 요청을 필터링하여 JWT 토큰의 유효성을 검사합니다.
   *                 토큰이 유효하면 사용자 정보를 HTTP 헤더에 추가하여 다운스트림 서비스로 전달합니다.
   * </pre>
   * 
   * @param exchange ServerWebExchange 객체
   * @param chain    게이트웨이 필터 체인
   * @return Mono<Void>
   */
  @Override
  public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
    ServerHttpRequest request = exchange.getRequest();
    URI uri = request.getURI();
    String path = uri.getPath();

    log.info("JwtTokenValidationFilter: [START] Processing request for path: {}, Method: {}", path,
        request.getMethod());

    if (isPathPermitted(path)) {
      log.info("JwtTokenValidationFilter: Path '{}' is permitted, skipping.", path);
      return chain.filter(exchange);
    }

    // JwtAuthenticationWebFilter에서 이미 검증된 정보를 exchange attribute에서 가져옴
    String userId = (String) exchange.getAttributes().get("JWT_USER_ID");
    String userName = (String) exchange.getAttributes().get("JWT_USER_NAME");
    String deptCode = (String) exchange.getAttributes().get("JWT_DEPT_CODE");
    String roles = (String) exchange.getAttributes().get("JWT_ROLES");
    String locale = (String) exchange.getAttributes().get("JWT_LOCALE");

    // JwtAuthenticationWebFilter에서 이미 검증되었는지 확인
    if (userId == null) {
      log.debug(
          "JwtTokenValidationFilter: JWT authentication not completed by JwtAuthenticationWebFilter for path: {}. Skipping header addition.",
          path);
      // 인증이 완료되지 않았다면 Spring Security가 이미 처리했을 것이므로, 그냥 통과
      return chain.filter(exchange);
    }

    log.info(
        "JwtTokenValidationFilter: Adding downstream headers for user: {} (Roles: {}) on path: {}",
        userId, roles, path);

    // 다운스트림 서비스로 전달할 사용자 정보 헤더 추가
    ServerHttpRequest modifiedRequest = request.mutate().header(OnerpConstants.USER_ID_HEADER, userId)
        .header(OnerpConstants.USER_NAME_HEADER, userName != null ? userName : "")
        .header(OnerpConstants.DEPT_CODE_HEADER, deptCode != null ? deptCode : "")
        .header(OnerpConstants.LOCALE_HEADER,
            locale != null ? locale : OnerpConstants.DEFAULT_LOCALE)
        .header(OnerpConstants.USER_ROLES_HEADER, roles != null ? roles : "").build();

    log.info("JwtTokenValidationFilter: Headers added for downstream service. UserId: {}, Path: {}",
        userId, path);

    // 헤더가 추가된 요청으로 필터 체인 계속 진행
    return chain.filter(exchange.mutate().request(modifiedRequest).build());
  }

  /**
   * <pre>
   * 1. MethodName : isPathPermitted
   * 2. Description: 인증/권한 검증이 필요 없는 경로인지를 확인합니다.
   * </pre>
   * 
   * @param path 요청 경로
   * @return 허용되는 경로이면 true, 아니면 false
   */
  private boolean isPathPermitted(String path) {
    if (PERMITTED_PATHS_EXACT.stream().anyMatch(path::equals)) {
      return true;
    }
    if (PERMITTED_PATHS_STARTS_WITH.stream().anyMatch(path::startsWith)) {
      return true;
    }
    return false;
  }

  /**
   * <pre>
   * 1. MethodName : getOrder
   * 2. Description: 필터의 실행 순서를 정의합니다. 값이 낮을수록 먼저 실행됩니다.
   *                 -1로 설정하여 Gateway 필터 체인의 최우선순위로 실행되도록 합니다.
   *                 이 필터는 JWT 검증을 수행하고, Spring Security 필터 체인보다 먼저 실행되어
   *                 검증된 정보를 exchange attribute에 저장하여 JwtAuthenticationWebFilter가 사용할 수 있도록 합니다.
   * </pre>
   * 
   * @return 필터 순서
   */
  @Override
  public int getOrder() {
    // Spring Security 필터보다 먼저 실행되도록 매우 낮은 값 설정
    // SecurityWebFiltersOrder.AUTHENTICATION = -100
    // SecurityWebFiltersOrder.AUTHORIZATION = -200
    // 따라서 -300보다 낮은 값으로 설정하여 가장 먼저 실행되도록 함
    return -300;
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : JwtAuthenticationWebFilter.java (gateway-service)
 * 설명        : Spring Security WebFilter로 JWT 토큰을 검증하고 인증 컨텍스트를 설정하는 필터
 *              ServerAuthenticationConverter를 구현하여 Spring Security 필터 체인에서 JWT 인증을 처리합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.gateway.filter;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.jwt.JwtTokenProvider;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.server.authentication.ServerAuthenticationConverter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationWebFilter implements ServerAuthenticationConverter {

  private final JwtTokenProvider jwtTokenProvider;

  /**
   * <pre>
   * 1. MethodName : convert
   * 2. Description: JWT 토큰을 직접 검증하고 Authentication 객체를 생성합니다.
   *                 Spring Security 필터 체인에서 호출됩니다.
   * </pre>
   * 
   * @param exchange ServerWebExchange 객체
   * @return Authentication 객체 (토큰이 유효한 경우) 또는 Mono.empty() (토큰이 없거나 유효하지 않은 경우)
   */
  @Override
  public Mono<Authentication> convert(ServerWebExchange exchange) {
    String path = exchange.getRequest().getPath().value();

    log.info("JwtAuthenticationWebFilter: Converting exchange for path: {}", path);

    // Authorization 헤더에서 JWT 토큰 추출
    String authorizationHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
    String token = null;

    if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
      token = authorizationHeader.substring(7);
      log.debug("JwtAuthenticationWebFilter: Authorization header found for path: {}", path);
    } else {
      log.debug(
          "JwtAuthenticationWebFilter: No Authorization header or not Bearer token for path: {}",
          path);
      return Mono.empty();
    }

    if (token == null) {
      log.warn(
          "JwtAuthenticationWebFilter: No valid JWT token found in Authorization header for path: {}",
          path);
      return Mono.empty();
    }

    try {
      // JWT 토큰 검증
      if (!jwtTokenProvider.validateToken(token)) {
        log.warn("JwtAuthenticationWebFilter: Invalid JWT token for path: {}", path);
        return Mono.empty();
      }

      // JWT 토큰에서 사용자 정보 추출
      String userId = Optional.ofNullable(jwtTokenProvider.extractUserId(token)).orElse(null);
      String roles = Optional.ofNullable(jwtTokenProvider.extractRoles(token)).orElse("");

      if (userId == null) {
        log.warn("JwtAuthenticationWebFilter: No userId found in JWT token for path: {}", path);
        return Mono.empty();
      }

      log.info("JwtAuthenticationWebFilter: Token validated for user: {} (Roles: {})", userId,
          roles);

      // 검증된 JWT 토큰 정보를 exchange attribute에 저장하여 다른 필터에서 사용할 수 있도록 함
      exchange.getAttributes().put("JWT_TOKEN", token);
      exchange.getAttributes().put("JWT_USER_ID", userId);
      exchange.getAttributes().put("JWT_USER_NAME",
          Optional.ofNullable(
              jwtTokenProvider.extractClaim(token, claims -> claims.get("userName", String.class)))
              .orElse(null));
      exchange.getAttributes().put("JWT_DEPT_CODE",
          Optional.ofNullable(
              jwtTokenProvider.extractClaim(token, claims -> claims.get("deptCode", String.class)))
              .orElse(null));
      exchange.getAttributes().put("JWT_OFFICE_ID",
          Optional.ofNullable(
              jwtTokenProvider.extractClaim(token, claims -> claims.get("officeId", String.class)))
              .orElse(null));
      exchange.getAttributes().put("JWT_ROLES", roles);

      // Locale 추출
      String localeHeader = exchange.getRequest().getHeaders().getFirst(OnerpConstants.LOCALE_HEADER);
      String locale;
      if (localeHeader != null && !localeHeader.isEmpty()) {
        locale = localeHeader.split(",")[0];
      } else {
        locale = OnerpConstants.DEFAULT_LOCALE;
      }
      exchange.getAttributes().put("JWT_LOCALE", locale);

      // Authentication 객체 생성
      List<GrantedAuthority> authorities = new ArrayList<>();
      if (roles != null && !roles.isEmpty()) {
        String[] roleArray = roles.split(",");
        for (String role : roleArray) {
          String trimmedRole = role.trim();
          if (!trimmedRole.isEmpty()) {
            if (!trimmedRole.startsWith("ROLE_")) {
              trimmedRole = "ROLE_" + trimmedRole;
            }
            authorities.add(new SimpleGrantedAuthority(trimmedRole));
          }
        }
      }
      if (authorities.isEmpty()) {
        authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
      }

      Authentication authentication = new UsernamePasswordAuthenticationToken(userId, null, authorities);
      log.info(
          "JwtAuthenticationWebFilter: Authentication created successfully for user: {} with {} authorities",
          userId, authorities.size());
      return Mono.just(authentication);
    } catch (ExpiredJwtException e) {
      log.warn("JwtAuthenticationWebFilter: Expired JWT token for path: {}. Message: {}", path,
          e.getMessage());
      return Mono.empty();
    } catch (UnsupportedJwtException | MalformedJwtException | SignatureException
        | IllegalArgumentException e) {
      log.warn(
          "JwtAuthenticationWebFilter: Invalid JWT token format or signature for path: {}. Message: {}",
          path, e.getMessage());
      return Mono.empty();
    } catch (Exception e) {
      log.error("JwtAuthenticationWebFilter: Error validating JWT token for path: {}", path, e);
      return Mono.empty();
    }
  }
}

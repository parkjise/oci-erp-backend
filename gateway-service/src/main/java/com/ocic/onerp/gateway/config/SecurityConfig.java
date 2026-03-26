/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SecurityConfig.java (gateway-service)
 * 설명        : Gateway의 Spring Security 설정 (WebFlux 기반)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.AuthenticationWebFilter;
import org.springframework.security.web.server.util.matcher.ServerWebExchangeMatcher;
import org.springframework.web.cors.reactive.CorsWebFilter;
import com.ocic.onerp.common.config.CacheConfig;
import com.ocic.onerp.common.security.config.CommonSecurityConfig;
import com.ocic.onerp.gateway.filter.JwtAuthenticationWebFilter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Configuration
@EnableWebFluxSecurity
@RequiredArgsConstructor
@Import({ CommonSecurityConfig.class, CacheConfig.class })
public class SecurityConfig {

  private final UnauthorizedAuthenticationEntryPoint unauthorizedAuthenticationEntryPoint;
  private final JwtAuthenticationWebFilter jwtAuthenticationWebFilter;
  private final CorsWebFilter corsWebFilter;

  @Bean
  public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
    AuthenticationWebFilter jwtAuthFilter = new AuthenticationWebFilter(new ReactiveAuthenticationManager() {
      @Override
      public Mono<Authentication> authenticate(Authentication authentication) {
        return Mono.just(authentication);
      }
    });
    jwtAuthFilter.setServerAuthenticationConverter(jwtAuthenticationWebFilter);
    jwtAuthFilter.setRequiresAuthenticationMatcher(exchange -> {
      String path = exchange.getRequest().getPath().value();
      log.debug("JwtAuthFilter requiresAuthenticationMatcher: Checking path: {}", path);

      if (path.startsWith("/api/auth/login") || path.startsWith("/api/auth/refresh") || path.startsWith("/api/auth/reset-password") || path.startsWith("/api/auth/change-initial-password")
          || path.startsWith("/api/auth/logout") || path.startsWith("/api/auth/resources")
          || path.startsWith("/api/system/pgm/lang/label/translations")
          || path.startsWith("/swagger-ui") || path.startsWith("/swagger-ui.html")
          || path.startsWith("/v3/api-docs") || path.startsWith("/api/auth/v3/api-docs")
          || path.startsWith("/api/system/v3/api-docs") || path.startsWith("/api/fcm/v3/api-docs")
          || path.startsWith("/api/appr/v3/api-docs")
          || path.startsWith("/webjars") || path.startsWith("/actuator")
          || path.equals("/favicon.ico")) {
        log.debug("JwtAuthFilter requiresAuthenticationMatcher: Path {} does not require authentication", path);
        return ServerWebExchangeMatcher.MatchResult.notMatch();
      }
      // 파일 미리보기/다운로드도 인증이 필요함 (permitAll 제거)
      if (path.startsWith("/api/")) {
        log.debug("JwtAuthFilter requiresAuthenticationMatcher: Path {} requires authentication", path);
        return ServerWebExchangeMatcher.MatchResult.match();
      }
      log.debug("JwtAuthFilter requiresAuthenticationMatcher: Path {} does not match /api/ pattern", path);
      return ServerWebExchangeMatcher.MatchResult.notMatch();
    });

    http.csrf(ServerHttpSecurity.CsrfSpec::disable)
        .authorizeExchange(exchanges -> exchanges
            .pathMatchers("/api/auth/login", "/api/auth/refresh", "/api/auth/logout", "/api/auth/reset-password", "/api/auth/change-initial-password",
                "/api/auth/resources/**", "/api/system/language/**", "/api/system/pgm/lang/label/translations/**",
                "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**", "/webjars/**",
                "/api/auth/v3/api-docs", "/api/system/v3/api-docs", "/api/fcm/v3/api-docs", "/api/appr/v3/api-docs",
                "/actuator/**", "/favicon.ico")
            .permitAll()
            .anyExchange().authenticated())
        .exceptionHandling(
            exceptions -> exceptions.authenticationEntryPoint(unauthorizedAuthenticationEntryPoint))
        .addFilterBefore(corsWebFilter, SecurityWebFiltersOrder.AUTHENTICATION)
        .addFilterAt(jwtAuthFilter, SecurityWebFiltersOrder.AUTHENTICATION)
        .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
        .formLogin(formLoginSpec -> formLoginSpec.disable())
        .logout(ServerHttpSecurity.LogoutSpec::disable);

    return http.build();
  }
}

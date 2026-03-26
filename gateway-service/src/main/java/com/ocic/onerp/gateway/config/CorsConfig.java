/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorsConfig.java (gateway-service)
 * 설명        : Gateway 서비스의 CORS(Cross-Origin Resource Sharing) 설정
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.11.18 : 환경별 CORS 설정 지원 추가
 */
package com.ocic.onerp.gateway.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

@Configuration
@ConfigurationProperties(prefix = "cors")
public class CorsConfig {

  private List<String> allowedOrigins;

  /**
   * <pre>
   * 1. MethodName : corsWebFilter
   * 2. Description: CORS(Cross-Origin Resource Sharing) 설정을 위한 WebFilter를 생성합니다.
   *                 프론트엔드에서 Gateway로의 요청을 허용하기 위한 설정입니다.
   *                 application.yml 또는 application-{profile}.yml에서 cors.allowed-origins 설정을 읽어옵니다.
   * </pre>
   * 
   * @return CORS 설정이 적용된 CorsWebFilter
   */
  @Bean
  public CorsWebFilter corsWebFilter() {
    CorsConfiguration corsConfiguration = new CorsConfiguration();
    
    // CORS 허용할 오리진(Origin) 설정 (환경별 설정에서 읽어옴)
    if (allowedOrigins != null && !allowedOrigins.isEmpty()) {
      corsConfiguration.setAllowedOrigins(allowedOrigins);
    } else {
      // 기본값 설정 (설정이 없는 경우)
      corsConfiguration.setAllowedOrigins(Arrays.asList("http://localhost:5173"));
    }

    // CORS 허용할 HTTP 메서드 설정 (GET, POST, PUT, DELETE 등)
    corsConfiguration
        .setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD", "PATCH"));

    // CORS 허용할 HTTP 헤더 설정
    // 특히 인증(JWT) 관련 헤더(Authorization)를 포함해야 합니다.
    corsConfiguration.setAllowedHeaders(
        Arrays.asList("Authorization", "Content-Type", "Accept", "X-Requested-With",
            "Cache-Control", "X-Custom-Header", "Accept-Language", "X-User-Locale"));

    // Credential (쿠키, HTTP 인증 등) 허용 여부
    corsConfiguration.setAllowCredentials(true);

    // Pre-flight 요청(OPTIONS 메서드)의 캐시 유효 시간 설정 (초 단위)
    corsConfiguration.setMaxAge(3600L); // 1시간

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    // 모든 경로에 CORS 설정 적용
    source.registerCorsConfiguration("/**", corsConfiguration);

    return new CorsWebFilter(source);
  }

  /**
   * CORS 허용 Origin 목록 설정
   * 
   * @param allowedOrigins 허용할 Origin 목록
   */
  public void setAllowedOrigins(List<String> allowedOrigins) {
    this.allowedOrigins = allowedOrigins;
  }
}

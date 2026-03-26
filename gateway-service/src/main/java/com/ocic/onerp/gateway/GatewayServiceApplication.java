/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GatewayServiceApplication.java
 * 설명        : gateway-service 마이크로서비스의 메인 애플리케이션 클래스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.gateway;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Import;

import com.ocic.onerp.common.config.CacheConfig;
import com.ocic.onerp.gateway.config.CorsConfig;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class // 서블릿 기반 Spring Security 자동 구성 제외
}, scanBasePackages = {
    "com.ocic.onerp.gateway", // gateway-service 패키지
    "com.ocic.onerp.common" // common-lib 패키지 (MessageService, JwtTokenProvider, SecurityContextUtils)
})
@MapperScan(basePackages = {
    "com.ocic.onerp.common.message.mapper" // CommonMessageMapper만 스캔(CommonMessageService를 위해 필요)
})
@EnableConfigurationProperties(CorsConfig.class)
@Import({CacheConfig.class})
public class GatewayServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(GatewayServiceApplication.class, args);
  }
}

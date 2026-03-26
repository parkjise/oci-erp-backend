/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AuthServiceApplication.java
 * 설명        : auth-service 마이크로서비스의 메인 애플리케이션 클래스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.ocic.onerp.common.config.CacheConfig;

@SpringBootApplication(scanBasePackages = {"com.ocic.onerp.auth", "com.ocic.onerp.common"})
@MapperScan(basePackages = {
    "com.ocic.onerp.auth.mapper"
    , "com.ocic.onerp.common.message.mapper"
    , "com.ocic.onerp.common.security.mapper"})
@Import({CacheConfig.class // CacheConfig가 @Configuration이므로, 이 import를 통해 설정이 적용됩니다.
    // ApiRegistryConfig는 @ConditionalOnProperty로 조건부 생성되므로 자동 스캔에 맡김
})
public class AuthServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(AuthServiceApplication.class, args);
  }
}

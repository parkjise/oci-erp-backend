/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FcmServiceApplication.java
 * 설명        : fcm-service 마이크로서비스의 메인 애플리케이션 클래스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.fcm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.ocic.onerp.common.config.CacheConfig;

@SpringBootApplication(scanBasePackages = {
    "com.ocic.onerp.fcm",
    "com.ocic.onerp.common",
    "com.ocic.onerp.main",
    "com.ocic.onerp.po",
    "com.ocic.onerp.hr",
    "com.ocic.onerp.com",
    "com.ocic.onerp.ma",
    "com.ocic.onerp.tr"
})
// MyBatis 매퍼 인터페이스가 있는 패키지를 스캔하도록 설정
@MapperScan(basePackages = {
    "com.ocic.onerp.fcm",
    "com.ocic.onerp.common.message.mapper",
    "com.ocic.onerp.common.security.mapper",
    "com.ocic.onerp.main",
    "com.ocic.onerp.po",
    "com.ocic.onerp.hr",
    "com.ocic.onerp.com",
    "com.ocic.onerp.ma",
    "com.ocic.onerp.tr"
})
@Import({CacheConfig.class
    // ApiRegistryConfig는 @ConditionalOnProperty로 조건부 생성되므로 자동 스캔에 맡김
})
public class FcmServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(FcmServiceApplication.class, args);
  }
}

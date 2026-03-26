package com.ocic.onerp.common.config;

import java.time.Duration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : RestTemplateConfig.java (common-lib)
 * 설명 : 내부 서비스 간 통신 시 공통으로 사용하는 RestTemplate 빈 설정
 *       Micrometer Tracing의 RestTemplateBuilder를 사용하여 
 *       Baggage(헤더) 자동 전파 기능 지원
 */
@Configuration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder
                .setConnectTimeout(Duration.ofSeconds(3))
                .setReadTimeout(Duration.ofSeconds(10))
                // Micrometer의 관련 Interceptor들이 자동 추가됨
                .build();
    }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiRegistryConfig.java (common-lib)
 * 설명        : ApiRegistry 빈 수동 등록 설정
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.config;

import com.ocic.onerp.common.security.mapper.ApiPermissionMapper;
import com.ocic.onerp.common.security.registry.ApiRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@ConditionalOnProperty(name = "api.auto-register.enabled", havingValue = "true",
    matchIfMissing = false)
public class ApiRegistryConfig {

  /**
   * ApiRegistry 빈 등록 ApiPermissionMapper가 존재하는 경우에만 생성됩니다.
   */
  @Bean
  public ApiRegistry apiRegistry(ApplicationContext applicationContext) {
    try {
      ApiPermissionMapper apiPermissionMapper =
          applicationContext.getBean(ApiPermissionMapper.class);
      return new ApiRegistry(apiPermissionMapper, applicationContext);
    } catch (Exception e) {
      log.warn("ApiRegistry creation skipped: ApiPermissionMapper not found");
      return null;
    }
  }
}


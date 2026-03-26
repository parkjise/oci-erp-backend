/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RedisConfig.java (system-service)
 * 설명        : RedisTemplate 빈을 설정합니다. (local 프로파일에서는 비활성화)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

  /**
   * <pre>
   * 1. MethodName : redisTemplate
   * 2. Description: Redis 데이터 작업을 위한 {@link RedisTemplate} 빈을 설정합니다.
   *                 키와 값은 문자열로 직렬화됩니다.
   * </pre>
   * 
   * @param connectionFactory Redis 연결 팩토리
   * @return RedisTemplate 인스턴스
   */
  @Bean
  public RedisTemplate<String, String> redisTemplate(RedisConnectionFactory connectionFactory) {
    RedisTemplate<String, String> redisTemplate = new RedisTemplate<>();
    redisTemplate.setConnectionFactory(connectionFactory);
    redisTemplate.setKeySerializer(new StringRedisSerializer());
    redisTemplate.setValueSerializer(new StringRedisSerializer());
    redisTemplate.setHashKeySerializer(new StringRedisSerializer());
    redisTemplate.setHashValueSerializer(new StringRedisSerializer());
    return redisTemplate;
  }
}

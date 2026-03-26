/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CacheConfig.java (common-lib)
 * 설명        : Redis 캐싱을 위한 공통 설정 클래스.
 *              로컬 개발 환경과 개발 서버 환경에서 동일한 Redis 서버를 사용하되,
 *              application.yml/application-{profile}.yml에 정의된 DB Index를 따르도록 구성합니다.
 *              객체 직렬화/역직렬화를 위한 Jackson2JsonRedisSerializer와 ObjectMapper를 설정합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.config;

import java.time.Duration;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@EnableCaching
@ConditionalOnProperty(name = "spring.data.redis.host")
public class CacheConfig {

  @Value("${spring.data.redis.host}")
  private String redisHost;

  @Value("${spring.data.redis.port:6379}")
  private int redisPort;

  @Value("${spring.data.redis.database:0}")
  private int redisDatabase;

  @Value("${spring.data.redis.password:#{null}}") // 비밀번호가 없을 경우 null 주입
  private String redisPassword;

  @Bean
  @ConditionalOnProperty(name = "spring.data.redis.host")
  public RedisConnectionFactory redisConnectionFactory() {
    RedisStandaloneConfiguration redisStandaloneConfiguration = new RedisStandaloneConfiguration();
    redisStandaloneConfiguration.setHostName(redisHost);
    redisStandaloneConfiguration.setPort(redisPort);
    redisStandaloneConfiguration.setDatabase(redisDatabase);

    Optional.ofNullable(redisPassword).filter(pwd -> !pwd.isEmpty()) // 비밀번호가 빈 문자열이 아닌 경우에만 설정
        .ifPresent(redisStandaloneConfiguration::setPassword);

    log.info("Redis 연결 정보: {}:{} (DB Index: {})", redisHost, redisPort, redisDatabase);
    return new LettuceConnectionFactory(redisStandaloneConfiguration);
  }

  @Bean
  @ConditionalOnProperty(name = "spring.data.redis.host")
  public CacheManager redisCacheManager(RedisConnectionFactory redisConnectionFactory) {
    log.info("RedisCacheManager (Redis 캐시)를 사용합니다.");

    Jackson2JsonRedisSerializer<Object> jackson2JsonRedisSerializer =
        new Jackson2JsonRedisSerializer<>(Object.class);

    ObjectMapper objectMapper = new ObjectMapper();
    PolymorphicTypeValidator ptv =
        BasicPolymorphicTypeValidator.builder().allowIfBaseType(Object.class).build();
    objectMapper.activateDefaultTyping(ptv, ObjectMapper.DefaultTyping.NON_FINAL,
        JsonTypeInfo.As.PROPERTY);

    RedisCacheConfiguration cacheConfiguration = RedisCacheConfiguration.defaultCacheConfig()
        .entryTtl(Duration.ofMinutes(120)) // 기본 캐시 만료 시간 120분 (2시간)
        .disableCachingNullValues() // null 값을 캐싱하지 않음
        .serializeKeysWith(
            RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer())) // 키는
                                                                                                     // String으로
                                                                                                     // 직렬화
        .serializeValuesWith(RedisSerializationContext.SerializationPair
            .fromSerializer(jackson2JsonRedisSerializer)); // 값은 커스텀 Jackson2JsonRedisSerializer로
                                                           // 직렬화

    return RedisCacheManager.RedisCacheManagerBuilder.fromConnectionFactory(redisConnectionFactory)
        .cacheDefaults(cacheConfiguration).build();
  }
}

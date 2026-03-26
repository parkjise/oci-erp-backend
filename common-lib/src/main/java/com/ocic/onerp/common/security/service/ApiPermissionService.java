/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiPermissionService.java (common-lib)
 * 설명        : API 권한 체크 서비스
 *              DB에 등록된 역할-API 매핑 정보를 기반으로 권한을 확인하며, Redis 캐시를 사용합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.service;

import com.ocic.onerp.common.security.mapper.ApiPermissionMapper;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ApiPermissionService {

  @Autowired(required = false)
  private ApiPermissionMapper apiPermissionMapper;

  @Autowired(required = false)
  private RedisTemplate<String, String> redisTemplate;
  private static final String CACHE_PREFIX = "API_PERM:";
  private static final Duration CACHE_TTL = Duration.ofMinutes(10);

  /** 슈퍼 유저 역할 코드 (이 역할을 가진 사용자는 모든 API에 접근 가능) */
  private static final String SUPER_USER_ROLE_NO = "0000000001";

  /**
   * 역할 목록과 API 경로, HTTP 메서드로 권한 체크
   * 
   * @param roles 역할 목록 (쉼표로 구분된 문자열, DB의 ROLE_NO 형식)
   * @param apiPath API 경로 (Gateway 형식: /api/system/...)
   * @param httpMethod HTTP 메서드 코드
   * @return 권한 있음: true, 없음: false
   */
  public boolean hasPermission(String roles, String apiPath, String httpMethod) {
    if (apiPermissionMapper == null || roles == null || roles.isEmpty()) {
      return false;
    }

    List<String> roleList =
        Arrays.stream(roles.split(",")).map(String::trim).collect(Collectors.toList());

    // 슈퍼 유저 역할 체크
    if (roleList.contains(SUPER_USER_ROLE_NO)) {
      return true;
    }

    // Redis 캐시 확인
    if (redisTemplate != null) {
      String cacheKey = buildCacheKey(roleList, apiPath, httpMethod);
      String cached = redisTemplate.opsForValue().get(cacheKey);
      if (cached != null) {
        return "Y".equals(cached);
      }
    }

    // DB 조회
    boolean hasPermission = apiPermissionMapper.hasPermission(roleList, apiPath, httpMethod);

    // 캐시 저장
    if (redisTemplate != null) {
      String cacheKey = buildCacheKey(roleList, apiPath, httpMethod);
      redisTemplate.opsForValue().set(cacheKey, hasPermission ? "Y" : "N", CACHE_TTL);
    }

    return hasPermission;
  }

  /**
   * 권한 캐시 무효화 (특정 역할 또는 API의 권한 캐시 삭제)
   * 
   * @param roleNo 역할 코드 (null이면 무시)
   * @param apiId API ID (null이면 무시)
   */
  public void invalidatePermissionCache(String roleNo, String apiId) {
    if (redisTemplate == null) {
      return;
    }

    if (roleNo != null) {
      Set<String> keys = redisTemplate.keys(CACHE_PREFIX + roleNo + ":*");
      if (keys != null && !keys.isEmpty()) {
        redisTemplate.delete(keys);
      }
    }

    if (apiId != null) {
      Set<String> keys = redisTemplate.keys(CACHE_PREFIX + "*:*:" + apiId);
      if (keys != null && !keys.isEmpty()) {
        redisTemplate.delete(keys);
      }
    }

    if (roleNo == null && apiId == null) {
      invalidateAllPermissionCache();
    }
  }

  /**
   * 전체 권한 캐시 무효화
   */
  public void invalidateAllPermissionCache() {
    if (redisTemplate == null) {
      return;
    }
    Set<String> keys = redisTemplate.keys(CACHE_PREFIX + "*");
    if (keys != null && !keys.isEmpty()) {
      redisTemplate.delete(keys);
    }
  }
  

  /**
   * 캐시 키 생성
   */
  private String buildCacheKey(List<String> roles, String apiPath, String httpMethod) {
    String rolesHash =
        String.valueOf(roles.stream().sorted().collect(Collectors.joining(",")).hashCode());
    return CACHE_PREFIX + rolesHash + ":" + apiPath + ":" + httpMethod;
  }
}


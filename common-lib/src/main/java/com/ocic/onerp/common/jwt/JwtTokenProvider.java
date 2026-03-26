/*
 * 프로젝트 명  : ONERP
 * 파일 명     : JwtTokenProvider.java
 * 설명        : JWT(JSON Web Token) 생성, 파싱, 검증 및 Refresh Token 관리 (Redis)를 담당하는 클래스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.jwt;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.redis.core.RedisTemplate; // RedisTemplate 인터페이스만 임포트
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@ConditionalOnProperty(name = "jwt.secret")
public class JwtTokenProvider {

  /** JWT 비밀 키 */
  @Value("${jwt.secret:}")
  private String secretKey;

  /** Access Token 만료 시간 (밀리초) - 기본값: 1시간 */
  @Value("${jwt.accessTokenExpiration:3600000}")
  private long accessTokenExpiration;

  /** Refresh Token 만료 시간 (밀리초) - 기본값: 30일 */
  @Getter
  @Value("${jwt.refreshTokenExpiration:2592000000}")
  private long refreshTokenExpiration;

  /**
   * Redis 작업을 위한 {@link RedisTemplate} 선택적 주입: Redis가 없어도 JWT 토큰 생성/검증은 가능하도록 함
   */
  @Autowired(required = false)
  private RedisTemplate<String, String> redisTemplate;

  /**
   * <pre>
   * 1. MethodName : getSigningKey
   * 2. Description: JWT 서명에 사용할 SecretKey를 생성합니다.
   *                 {@code
   * secretKey
   * } 값을 Base64 디코딩하여 HMAC-SHA 키를 생성합니다.
   * </pre>
   * 
   * @return 서명에 사용될 SecretKey 객체
   */
  private SecretKey getSigningKey() {
    if (secretKey == null || secretKey.isBlank()) {
      throw new IllegalStateException(
          "JWT secret is not configured (property 'jwt.secret' is missing or empty)");
    }
    byte[] keyBytes = Decoders.BASE64.decode(secretKey);
    return Keys.hmacShaKeyFor(keyBytes);
  }

  /**
   * <pre>
   * 1. MethodName : extractAllClaims
   * 2. Description: 주어진 JWT 토큰에서 모든 클레임을 추출합니다.
   * </pre>
   * 
   * @param token JWT 토큰 문자열
   * @return 토큰에서 추출된 모든 클레임 (Claims)
   */
  public Claims extractAllClaims(String token) {
    return Jwts.parser().verifyWith(getSigningKey()) // 토큰 서명 검증
        .build().parseSignedClaims(token).getPayload(); // 클레임 페이로드 반환
  }

  /**
   * <pre>
   * 1. MethodName : extractClaim
   * 2. Description: 주어진 JWT 토큰에서 특정 클레임을 추출합니다.
   * </pre>
   * 
   * @param token          JWT 토큰 문자열
   * @param claimsResolver 클레임 객체에서 특정 값을 추출하는 Function
   * @param <T>            추출할 클레임의 타입
   * @return 추출된 클레임 값
   */
  public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = extractAllClaims(token);
    return claimsResolver.apply(claims);
  }

  /**
   * <pre>
   * 1. MethodName : extractUserId
   * 2. Description: JWT 토큰에서 사용자 ID (userId) 클레임을 추출합니다.
   * </pre>
   * 
   * @param token JWT 토큰 문자열
   * @return 추출된 사용자 ID 문자열
   */
  public String extractUserId(String token) {
    return extractClaim(token, claims -> claims.get("userId", String.class));
  }

  /**
   * <pre>
   * 1. MethodName : extractLocale
   * 2. Description: JWT 토큰에서 로케일 (locale) 클레임을 추출합니다.
   * </pre>
   * 
   * @param token JWT 토큰 문자열
   * @return 추출된 로케일 문자열
   */
  public String extractLocale(String token) {
    return extractClaim(token, claims -> claims.get("locale", String.class));
  }

  /**
   * <pre>
   * 1. MethodName : extractRoles
   * 2. Description: JWT 토큰에서 사용자 역할(roles) 클레임을 추출합니다.
   *                 쉼표로 구분된 문자열로 반환됩니다.
   * </pre>
   * 
   * @param token JWT 토큰 문자열
   * @return 추출된 역할 목록 문자열 (쉼표로 구분)
   */
  public String extractRoles(String token) {
    return extractClaim(token, claims -> claims.get("roles", String.class)); // <<--- roles 추출 메서드
                                                                             // 추가
  }

  /**
   * <pre>
   * 1. MethodName : isTokenExpired
   * 2. Description: 주어진 JWT 토큰이 만료되었는지 확인합니다.
   * </pre>
   * 
   * @param token JWT 토큰 문자열
   * @return 토큰이 만료되었으면 true, 아니면 false
   */
  public Boolean isTokenExpired(String token) {
    return extractClaim(token, Claims::getExpiration).before(new Date());
  }

  /**
   * <pre>
   * 1. MethodName : generateAccessToken
   * 2. Description: 사용자 ID, 이름, 부서 코드, 로케일, 역할 정보를 포함하는 Access Token을 생성합니다.
   * </pre>
   * 
   * @param userId   사용자 ID
   * @param userName 사용자 이름
   * @param deptCode 부서 코드
   * @param roles    사용자 역할 (쉼표로 구분된 문자열, 예: "ROLE_ADMIN,ROLE_USER")
   * @return 생성된 Access Token 문자열
   */
  public String generateAccessToken(String userId, String userName, String deptCode, String officeId, String roles) { // locale
    // removed
    Map<String, Object> claims = new HashMap<>();
    claims.put("userId", userId);
    claims.put("userName", userName);
    claims.put("deptCode", deptCode);
    claims.put("officeId", officeId); // officeId 추가
    claims.put("roles", roles); // 역할 정보 포함
    return createToken(claims, userId, accessTokenExpiration);
  }

  /**
   * <pre>
   * 1. MethodName : generateRefreshToken
   * 2. Description: 사용자 ID를 포함하는 Refresh Token을 생성하고, Redis 저장소에 저장합니다.
   * </pre>
   * 
   * @param userId 사용자 ID
   * @return 생성된 Refresh Token 문자열
   */
  public String generateRefreshToken(String userId) {
    String refreshTokenId = UUID.randomUUID().toString();

    Map<String, Object> claims = new HashMap<>();
    claims.put("userId", userId);
    claims.put("jti", refreshTokenId); // Refresh Token의 고유 식별자

    String refreshToken = createToken(claims, userId, refreshTokenExpiration);

    if (redisTemplate != null) {
      redisTemplate.opsForValue().set("RT:" + userId, refreshToken, refreshTokenExpiration,
          TimeUnit.MILLISECONDS);
      log.info("Refresh Token for user {} saved to Redis. Key: RT:{}, Expiration: {}ms", userId,
          userId, refreshTokenExpiration);
    } else {
      log.warn("RedisTemplate is not available. Refresh Token will not be persisted: {}",
          refreshToken);
    }

    return refreshToken;
  }

  /**
   * <pre>
   * 1. MethodName : createToken
   * 2. Description: 주어진 클레임, 주제, 만료 시간으로 JWT 토큰을 생성합니다.
   * </pre>
   * 
   * @param claims         토큰에 포함될 클레임 맵
   * @param subject        토큰 주제 (주로 사용자 ID)
   * @param expirationTime 토큰 만료 시간 (밀리초)
   * @return 생성된 JWT 토큰 문자열
   */
  private String createToken(Map<String, Object> claims, String subject, long expirationTime) {
    return Jwts.builder().claims(claims).subject(subject)
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(new Date(System.currentTimeMillis() + expirationTime)).signWith(getSigningKey())
        .compact();
  }

  /**
   * <pre>
   * 1. MethodName : validateToken
   * 2. Description: 주어진 JWT 토큰의 유효성을 검사합니다.
   *                 서명, 만료 여부 등을 확인합니다.
   * </pre>
   * 
   * @param token JWT 토큰 문자열
   * @return 토큰이 유효하면 true, 아니면 false
   */
  public Boolean validateToken(String token) {
    try {
      Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token);
      return true;
    } catch (Exception e) {
      log.warn("JWT Token validation failed: {}", e.getMessage());
      return false;
    }
  }

  /**
   * <pre>
   * 1. MethodName : getRefreshToken
   * 2. Description: Redis 저장소에서 특정 사용자의 Refresh Token을 조회합니다.
   * </pre>
   * 
   * @param userId 사용자 ID
   * @return 저장된 Refresh Token 문자열. 없으면 null 반환.
   */
  public String getRefreshToken(String userId) {
    if (redisTemplate == null) {
      log.warn("RedisTemplate is not available. Cannot retrieve refresh token for user: {}",
          userId);
      return null;
    }
    return redisTemplate.opsForValue().get("RT:" + userId);
  }

  /**
   * <pre>
   * 1. MethodName : deleteRefreshToken
   * 2. Description: Redis 저장소에서 특정 사용자의 Refresh Token을 삭제합니다.
   * </pre>
   * 
   * @param userId 사용자 ID
   */
  public void deleteRefreshToken(String userId) {
    if (redisTemplate != null) {
      redisTemplate.delete("RT:" + userId);
    } else {
      log.warn("RedisTemplate is not available. Cannot delete refresh token for user: {}", userId);
    }
  }
}

# Gateway Service - AI Agent Context

## Module Context

Gateway Service는 모든 API 요청의 진입점 역할을 하는 API Gateway이다. Spring Cloud Gateway 기반의 WebFlux (리액티브) 스택으로 구현되어 있으며, JWT 토큰 검증, 라우팅, CORS 처리 등을 담당한다.

---

## Tech Stack

- Spring Boot 3.3.1 (WebFlux - Reactive Stack)
- Spring Cloud Gateway 2023.0.3
- Spring Security WebFlux
- Redis Reactive (토큰 검증용)
- MyBatis + Oracle JDBC (메시지 조회용)

---

## Package Structure

```
gateway-service/src/main/java/com/ocic/onerp/gateway/
├── config/
│   ├── CorsConfig.java                        # CORS 설정
│   ├── GlobalExceptionHandler.java            # 전역 예외 처리
│   ├── RedisConfig.java                       # Redis 설정
│   ├── SecurityConfig.java                    # WebFlux Security 설정
│   └── UnauthorizedAuthenticationEntryPoint.java  # 인증 실패 처리
└── filter/
    ├── AuthorizationFilter.java               # 권한 검증 필터
    ├── JwtAuthenticationWebFilter.java        # JWT 인증 WebFilter
    └── JwtTokenValidationFilter.java          # JWT 토큰 유효성 검증
```

---

## Key Features

### 라우팅 규칙

모든 백엔드 서비스로의 요청은 Gateway를 통해 라우팅됨:

```
/api/v1/auth/**     -> auth-service
/api/v1/fcm/**      -> fcm-service
/api/v1/system/**   -> system-service
```

### 필터 체인

1. `JwtAuthenticationWebFilter` - JWT 토큰 추출 및 인증
2. `JwtTokenValidationFilter` - 토큰 유효성 검증
3. `AuthorizationFilter` - API 권한 검증

---

## Build Commands

```bash
./gradlew :gateway-service:build      # 빌드
./gradlew :gateway-service:bootRun    # 실행
./gradlew :gateway-service:test       # 테스트
```

---

## Local Golden Rules

### Do's

- 모든 필터는 WebFlux의 `WebFilter` 또는 `GatewayFilter` 인터페이스 구현.
- 비동기 처리를 위해 `Mono`/`Flux` 반환 타입 사용.
- 새로운 서비스 라우팅 추가 시 `application.yml`에 정의.
- Redis Reactive 클라이언트 사용 (`spring-boot-starter-data-redis-reactive`).

### Don'ts

- 블로킹 코드 사용 금지 (`block()` 호출 금지).
- 동기 방식의 JDBC/MyBatis 직접 호출 주의 (필요시 Scheduler 래핑).
- Gateway에서 비즈니스 로직 처리 금지 (단순 라우팅/필터만).
- Mapper 파라미터 및 결과 매핑 시 `Map` 사용 금지 (전용 DTO 활용).
- 서블릿 기반 라이브러리 사용 금지 (WebFlux 전용 사용).

---

## WebFlux vs Servlet 주의사항

이 서비스는 **WebFlux (리액티브) 스택**이므로:

| 서블릿 방식 | WebFlux 방식 |
|-------------|-------------|
| `@RestController` | `@RestController` (동일) |
| `HttpServletRequest` | `ServerWebExchange` |
| `Filter` | `WebFilter` |
| `ResponseEntity<T>` | `Mono<ResponseEntity<T>>` |
| 동기 처리 | `Mono`/`Flux` 비동기 처리 |

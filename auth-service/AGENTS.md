# Auth Service - AI Agent Context

## Module Context

Auth Service는 사용자 인증 및 인가를 담당하는 서비스이다. JWT 토큰 발급, 로그인/로그아웃, 비밀번호 관리 등 보안 관련 핵심 기능을 제공한다.

---

## Tech Stack

- Spring Boot 3.3.1 (Servlet Stack)
- Spring Security
- Redis (Refresh Token 저장, 캐시)
- MyBatis + Oracle JDBC
- Springdoc OpenAPI (Swagger)

---

## Package Structure

```
auth-service/src/main/java/com/ocic/onerp/auth/
├── config/
│   ├── GlobalExceptionHandler.java   # 전역 예외 처리
│   ├── RedisConfig.java              # Redis 설정
│   ├── SecurityConfig.java           # Spring Security 설정
│   └── SwaggerConfig.java            # Swagger 설정
├── controller/
│   └── AuthController.java           # 인증 API 엔드포인트
├── service/
│   └── AuthService.java              # 인증 비즈니스 로직
├── mapper/
│   └── EmployeeMapper.java           # 사용자 정보 조회
├── dto/
│   ├── LoginRequest.java             # 로그인 요청
│   ├── LoginResponse.java            # 로그인 응답
│   ├── LoginResult.java              # 로그인 결과
│   ├── PasswordChangeRequest.java    # 비밀번호 변경
│   ├── PasswordResetRequest.java     # 비밀번호 초기화
│   └── UserEnvUpdateRequest.java     # 사용자 환경 설정
└── model/
    └── Employee.java                 # 사용자 엔티티
```

---

## API Endpoints

```
POST /api/v1/auth/login          # 로그인
POST /api/v1/auth/logout         # 로그아웃
POST /api/v1/auth/refresh        # 토큰 갱신
POST /api/v1/auth/password/change  # 비밀번호 변경
POST /api/v1/auth/password/reset   # 비밀번호 초기화
PUT  /api/v1/auth/user/env       # 사용자 환경 설정 업데이트
```

---

## Build Commands

```bash
./gradlew :auth-service:build      # 빌드
./gradlew :auth-service:bootRun    # 실행
./gradlew :auth-service:test       # 테스트
```

---

## Local Golden Rules

### Do's

- JWT 토큰은 common-lib의 공통 유틸 사용.
- Refresh Token은 Redis에 저장하여 관리.
- 비밀번호는 BCrypt로 암호화.
- Service는 인터페이스 없이 직접 클래스로 구현.
- 로그인 실패 횟수 제한 및 계정 잠금 기능 구현.

### Don'ts

- 평문 비밀번호 로깅 금지.
- 토큰 정보를 응답 본문에 직접 노출 금지 (HttpOnly 쿠키 권장).
- 인증 관련 예외 메시지에 상세 정보 포함 금지 (보안상 이유).
- Mapper 파라미터 및 결과 매핑 시 `Map` 사용 금지 (전용 DTO 활용).
- 하드코딩된 Secret Key 사용 금지.

---

## Security Considerations

- 모든 인증 실패는 동일한 오류 메시지 반환 (타이밍 공격 방지).
- Rate Limiting 적용하여 Brute Force 공격 방어.
- HTTPS 필수 (프로덕션 환경).

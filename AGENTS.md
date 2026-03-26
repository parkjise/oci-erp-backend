# Backend Project - AI Agent Context

## Module Context

Spring Boot 3.3.1 기반 마이크로서비스 아키텍처. Gradle 멀티모듈 구조로 구성되어 있으며, 각 서비스는 독립적으로 빌드/배포 가능하다.

### Service Architecture

```
backend-project/
├── gateway-service    # API Gateway
├── auth-service       # 인증/인가
├── fcm-service        # 재무회계 (FCM: Financial & Cost Management)
├── system-service     # 시스템 관리
└── common-lib         # 공통 라이브러리
```

---

## Tech Stack & Constraints

- **JDK:** 21
- **Framework:** Spring Boot 3.3.1
- **Build Tool:** Gradle 8.x
- **Encoding:** UTF-8
- **Lombok:** 전역 사용

### Build Commands

```bash
./gradlew build                    # 전체 빌드
./gradlew :fcm-service:build       # FCM 서비스 빌드
./gradlew :fcm-service:bootRun     # FCM 서비스 실행
./gradlew test                     # 전체 테스트
./gradlew :fcm-service:test        # FCM 서비스 테스트
```

---

## Implementation Patterns

### 패키지 구조 (Service 기준)

```
[service]/src/main/java/com/ocic/onerp/[service]/
├── config/           # 설정 클래스
├── controller/       # REST Controller
├── service/          # 비즈니스 로직
├── repository/       # MyBatis Mapper Interface
├── domain/           # Entity, DTO
└── exception/        # 커스텀 예외
```

### Mapper XML 위치

```
[service]/src/main/resources/mapper/[module]/[ScreenId]_mapper.xml
```

### Controller 패턴

```java
@RestController
@RequestMapping("/[service]/[module]")
@RequiredArgsConstructor
public class SampleController {
    private final SampleService sampleService;

    // 일반 조회 API: GET 방식 사용
    @GetMapping("/list")
    public ResponseEntity<List<SampleDto>> getList(@ModelAttribute SearchDto dto) {
        return ResponseEntity.ok(sampleService.getList(dto));
    }

    // 복잡한 조건을 가진 검색 API: POST 방식 허용
    @PostMapping("/search")
    public ResponseEntity<List<SampleDto>> search(@RequestBody ComplexSearchDto dto) {
        return ResponseEntity.ok(sampleService.search(dto));
    }

    // 저장 API: POST 방식 사용
    @PostMapping("/save")
    public ResponseEntity<Void> save(@RequestBody SampleDto dto) {
        sampleService.save(dto);
        return ResponseEntity.ok().build();
    }
}
```

### Service 패턴

Service는 인터페이스를 정의하지 않고 `@Service` 어노테이션을 사용하여 직접 구현한다.

```java
@Service
@RequiredArgsConstructor
public class SampleService {
    private final SampleMapper sampleMapper;

    public List<SampleDto> getList(SearchDto dto) {
        return sampleMapper.selectList(dto);
    }
}
```

---

## Testing Strategy

```bash
./gradlew test                      # 전체 테스트
./gradlew :fcm-service:test         # 특정 서비스 테스트
```

JUnit 5 + Spring Boot Test 사용.

---

## Local Golden Rules

### Do's

- Lombok `@RequiredArgsConstructor` 사용한 생성자 주입.
- Controller는 `@RestController` + `@RequestMapping` 조합.
- DTO는 `@Data` 또는 `record` 사용.
- 예외는 커스텀 Exception + `@ControllerAdvice` 처리.
- **조회성 API는 원칙상 GET 방식을 사용** (단, 검색 조건이 복잡하여 `@RequestBody`가 필요한 경우에 한해 `POST` 허용).
- Service 레이어 구현 시 Interface를 별도로 정의하지 않고 클래스에 직접 로직 구현.
- 저장/수정/삭제 등 상태 변경 API는 `POST`, `PUT`, `DELETE` 등 RESTful Method 사용.
- RequestMapping URL은 dash-case(kebab-case)를 사용하고, Method 명은 camelCase를 사용.

### Don'ts

- Field Injection (`@Autowired`) 사용 금지.
- 비즈니스 로직을 Controller에 직접 작성 금지.
- 하드코딩된 SQL 쿼리 사용 금지 (MyBatis Mapper XML 사용).
- Mapper 인터페이스 및 XML 구현 시 파라미터나 결과 타입으로 `Map` 사용 금지 (전용 DTO 사용 권장).
- 트랜잭션 경계 미설정 상태로 데이터 수정 금지.

---

## Context Map (Service Routing)

- **[FCM Service](./fcm-service/AGENTS.md)** - 재무회계 도메인 (전표, 원가, 결산).
- **[System Service](./system-service/AGENTS.md)** - 시스템 관리 (사용자, 메뉴, 권한).
- **[Auth Service](./auth-service/AGENTS.md)** - 인증/인가 처리.
- **[Gateway Service](./gateway-service/AGENTS.md)** - API 라우팅, 보안 필터.
- **[Common Lib](./common-lib/AGENTS.md)** - 공통 유틸, 기본 클래스.

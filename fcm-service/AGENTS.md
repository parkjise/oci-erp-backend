# FCM Service - AI Agent Context

## Module Context

FCM (Financial & Cost Management) 서비스는 재무회계 도메인을 담당한다. 전표 관리, 원가 계산, 결산 처리 등 핵심 회계 기능을 제공한다.

이 서비스의 구현은 상위 [백엔드 공통 규칙](../../AGENTS.md)을 기반으로 하며, 도메인 특화 규칙은 본 문서의 내용을 우선한다.

---

## Tech Stack

- Spring Boot 3.3.1
- MyBatis (Mapper XML)
- Oracle Database (추정)

---

## Package Structure

```
fcm-service/src/main/java/com/ocic/onerp/fcm/
├── config/           # FCM 서비스 설정
├── controller/       # REST Controllers
│   ├── ap/          # 매입 (Accounts Payable)
│   ├── ar/          # 매출 (Accounts Receivable)
│   ├── gl/          # 총계정원장 (General Ledger)
│   └── co/          # 원가 (Cost)
├── service/          # 비즈니스 로직
├── repository/       # MyBatis Mapper Interfaces
├── domain/           # Entity, DTO
└── exception/        # 예외 처리
```

### Mapper XML 위치

```
src/main/resources/mapper/
├── ap/              # 매입 쿼리
├── ar/              # 매출 쿼리
├── gl/              # 전표/원장 쿼리
└── co/              # 원가 쿼리
```

---

## Implementation Patterns

### Controller 예시

```java
@RestController
@RequestMapping("/fcm/gl/slip")
@RequiredArgsConstructor
public class SlipController {
    private final SlipService slipService;

    @GetMapping("/list")
    public ResponseEntity<List<SlipDto>> getSlipList(
            @ModelAttribute SlipSearchDto searchDto) {
        return ResponseEntity.ok(slipService.getSlipList(searchDto));
    }

    @PostMapping("/save")
    public ResponseEntity<Void> saveSlip(@RequestBody SlipDto slipDto) {
        slipService.saveSlip(slipDto);
        return ResponseEntity.ok().build();
    }
}
```

### Mapper XML 네이밍

- 파일명: `[ScreenId]_mapper.xml` (예: `GLAD103P0_mapper.xml`)
- Namespace: `com.ocic.onerp.fcm.repository.[Module]Mapper`

---

## URL Path Convention

```
/api/v1/fcm/[module]/[resource]
```

예시:
- `/fcm/gl/slip/list` - 전표 목록
- `/fcm/gl/slip/{slipNo}` - 전표 상세
- `/fcm/ap/voucher/list` - 매입전표 목록

**API 설계 원칙:**
- HTTP Method, RequestMapping 등 공통 API 컨벤션은 상위 [백엔드 공통 규칙](../../AGENTS.md)을 엄격히 준수한다.

---

## Local Golden Rules

### Do's

- 트랜잭션 경계는 Service 레이어에서 `@Transactional` 설정.
- Service 구현 시 Interface를 만들지 않고 직접 클래스로 구현.
- 복잡한 쿼리는 Mapper XML에 작성.
- DTO 변환은 Service에서 처리.

### Don'ts

- Controller에 비즈니스 로직 작성 금지.
- Native Query 직접 사용 금지 (MyBatis Mapper 사용).
- Mapper 파라미터 및 결과 매핑 시 `Map` 사용 금지 (전용 DTO 활용).
- 금액 계산 시 double 사용 금지 (BigDecimal 사용).

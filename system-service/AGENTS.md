# System Service - AI Agent Context

## Module Context

System Service는 ERP 시스템의 기반 기능을 담당하는 서비스이다. 사용자 관리, 메뉴/권한 관리, 조직 관리, 공통 코드, 파일 관리 등 시스템 운영에 필요한 핵심 기능을 제공한다.

---

## Tech Stack

- Spring Boot 3.3.1 (Servlet Stack)
- Spring Security
- Redis (캐시)
- MyBatis + Oracle JDBC
- PageHelper (페이징 처리)
- Springdoc OpenAPI (Swagger)

---

## Package Structure

```
system-service/src/main/java/com/ocic/onerp/system/
├── config/
│   ├── GlobalExceptionHandler.java    # 전역 예외 처리
│   ├── RedisConfig.java               # Redis 설정
│   ├── SecurityConfig.java            # Security 설정
│   └── SwaggerConfig.java             # Swagger 설정
├── api/
│   └── controller/
│       └── ApiPermissionController.java  # API 권한 관리
├── common/
│   ├── file/                          # 파일 관리
│   │   ├── controller/FileController.java
│   │   ├── dto/
│   │   ├── mapper/FileMapper.java
│   │   └── service/FileService.java
│   └── list/                          # 공통 리스트 (팝업용)
│       ├── controller/ListController.java
│       ├── dto/                       # 다양한 요청 DTO
│       ├── mapper/ListMapper.java
│       └── service/ListService.java
├── main/                              # 메인 화면
│   ├── controller/MainController.java
│   ├── dto/MainInitResponse.java
│   └── service/MainService.java
├── org/
│   └── company/                       # 회사 관리
│       ├── controller/CompanyController.java
│       ├── dto/
│       ├── mapper/CompanyMapper.java
│       └── service/CompanyService.java
└── user/                              # 사용자 관리
    ├── controller/
    ├── dto/
    ├── mapper/
    └── service/
```

---

## API Endpoints

### 공통 리스트 (팝업)
```
GET /api/v1/system/list/dept       # 부서 목록
GET /api/v1/system/list/employee   # 사원 목록
GET /api/v1/system/list/org        # 조직 목록
GET /api/v1/system/list/cost       # 코스트센터 목록
GET /api/v1/system/list/project    # 프로젝트 목록
GET /api/v1/system/list/lookup     # Lookup 코드
```

### 파일 관리
```
POST   /api/v1/system/file/upload   # 파일 업로드
GET    /api/v1/system/file/download # 파일 다운로드
DELETE /api/v1/system/file/{id}     # 파일 삭제
```

### 조직 관리
```
GET  /api/v1/system/company/list    # 회사 목록
POST /api/v1/system/company/save    # 회사 저장
```

---

## Build Commands

```bash
./gradlew :system-service:build      # 빌드
./gradlew :system-service:bootRun    # 실행
./gradlew :system-service:test       # 테스트
```

---

## Implementation Patterns

### 공통 리스트 DTO 패턴

```java
// XxxRequest.java - 검색 조건
@Data
public class DeptRequest {
    private String companyCode;
    private String deptName;
    private String useYn;
}

// ListResponse.java - 공통 응답 래퍼
@Data
public class ListResponse<T> {
    private List<T> items;
    private int totalCount;
}
```

### 페이징 처리 (PageHelper)

```java
public PageInfo<CompanyDto> getCompanyList(CompanySearchRequest request) {
    PageHelper.startPage(request.getPageNum(), request.getPageSize());
    List<CompanyDto> list = companyMapper.selectList(request);
    return new PageInfo<>(list);
}
```

---

## Local Golden Rules

### Do's

- 공통 코드/리스트는 Redis 캐시 적용.
- 파일 업로드 시 확장자/크기 제한 검증.
- 페이징은 PageHelper 사용.
- Service는 인터페이스 없이 직접 클래스로 구현.
- 모든 목록 API는 BaseSearchRequest 상속.

### Don'ts

- 시스템 설정 하드코딩 금지 (DB 또는 설정 파일 사용).
- Mapper 파라미터 및 결과 매핑 시 `Map` 사용 금지 (전용 DTO 활용).
- 파일 저장 경로 직접 지정 금지 (설정으로 관리).
- 권한 체크 누락 금지 (특히 삭제/수정 API).

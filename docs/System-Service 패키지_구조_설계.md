# System-Service 패키지 구조 설계

## 개요

system-service는 제공된 메뉴 구조도를 기반으로 패키지 구조를 설계합니다.
실제 ERP 메뉴 구조와 1:1 매핑되도록 구성합니다.

**도메인 분리 원칙:**
- **시스템관리 (System)**: `com.ocic.onerp.system.*` 하위에 위치 (프로그램관리, 메뉴관리, 권한관리, 다국어, 코드관리, 회사/사업장/사용자관리)
- 각 도메인은 독립적인 최상위 패키지로 분리하여 명확한 경계 유지

**패키지 구조 원칙:**
- 시스템관리 도메인은 `com.ocic.onerp.system.*` 하위에 위치
- 1Depth → 최상위 패키지 (약어 사용)
- 2Depth → 중간 패키지 (메뉴 그룹)
- 3Depth → 최종 기능 패키지 (세부 메뉴)
- 첫 번째 패키지명은 업계 표준 약어 사용 (`pgm`, `org`)
- 메뉴 구조와 정확히 일치하도록 설계

**프로시저 변환 원칙:**
- AS-IS PL/SQL 프로시저를 Java Service + Mapper 형태로 변환
- 각 프로시저는 Service 클래스로 변환 (인터페이스/구현체 분리 없음)
- Mapper 인터페이스와 XML로 SQL 로직 변환
- 기존 패키지 구조 준수 및 3Depth까지의 패키지 구조 유지

---

## 1. 전체 패키지 구조 (메뉴 구조도 기반)

```
com.ocic.onerp
└── system            (System Management - 시스템관리)
    ├── pgm           (Program Management - 프로그램관리)
    │   ├── access    (Access Control - 접근 관리)
    │   │   ├── menu          (메뉴관리)
    │   │   └── permission   (권한관리)
    │   │
    │   ├── lang     (Multilingual - 다국어)
    │   │   ├── label     (다국어 등록)
    │   │   └── message   (메세지 등록)
    │   │
    │   └── code     (Code Management - 코드관리)
    │
    └── org           (Company/Business Site/User Management - 회사/사업장/사용자관리)
        ├── user          (사용자 등록)
        ├── company       (법인관리)
        ├── workplace     (사업장등록)
        ├── workplaceuser (사업장사용자등록)
        └── companyuser  (회사사용자등록)
```

---

## 2. 상세 패키지 구조 (도메인별)

### 2.1 프로그램관리 - 접근 관리 (Program Management - Access Control)

```
com.ocic.onerp.system.pgm.access
├── menu/                  (메뉴관리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
└── permission/           (권한관리)
    ├── controller/
    ├── service/
    ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.2 프로그램관리 - 다국어 (Program Management - Multilingual)

```
com.ocic.onerp.system.pgm.lang
├── label/                (다국어 등록)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
└── message/              (메세지 등록)
    ├── controller/
    ├── service/
    ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.3 프로그램관리 - 코드관리 (Program Management - Code Management)

```
com.ocic.onerp.system.pgm.code
    ├── controller/
    ├── service/
    ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.4 회사/사업장/사용자관리 (Company/Business Site/User Management)

```
com.ocic.onerp.system.org
    ├── user/             (사용자 등록)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   └── validator/
    │
    ├── company/          (법인관리)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   └── validator/
    │
    ├── workplace/        (사업장등록)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   └── validator/
    │
    ├── workplaceuser/    (사업장사용자등록)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   └── validator/
    │
    └── companyuser/      (회사사용자등록)
        ├── controller/
        ├── service/
        ├── mapper/
        ├── dto/
        │   ├── request/
        │   └── response/
        └── validator/
```

---

## 3. Mapper XML 구조

```
src/main/resources/mapper/
└── system/
    ├── pgm/
    │   ├── access/
    │   │   ├── menu/
    │   │   │   └── MenuMapper.xml
    │   │   └── permission/
    │   │       └── PermissionMapper.xml
    │   │
    │   ├── lang/
    │   │   ├── label/
    │   │   │   └── LabelMapper.xml
    │   │   └── message/
    │   │       └── MessageMapper.xml
    │   │
    │   └── code/
    │       └── CodeMapper.xml
    │
    └── org/
        ├── user/
        │   └── UserMapper.xml
        ├── company/
        │   └── CompanyMapper.xml
        ├── workplace/
        │   └── WorkplaceMapper.xml
        ├── workplaceuser/
        │   └── WorkplaceUserMapper.xml
        └── companyuser/
            └── CompanyUserMapper.xml
```

---

## 4. REST API 경로 예시

### 4.1 프로그램관리 - 접근 관리 (Program Management - Access Control)

#### 메뉴관리 (Menu Management)
```
GET    /system/pgm/access/menu              메뉴 조회
POST   /system/pgm/access/menu              메뉴 등록
PUT    /system/pgm/access/menu/{id}         메뉴 수정
DELETE /system/pgm/access/menu/{id}        메뉴 삭제
```

#### 권한관리 (Permission Management)
```
GET    /system/pgm/access/permission/auth-types   권한 타입 코드 조회
GET    /system/pgm/access/permission/roles         권한 목록 조회
POST   /system/pgm/access/permission/roles         권한 등록
PUT    /system/pgm/access/permission/roles/{roleNo}/name  권한명 수정
DELETE /system/pgm/access/permission/roles/{roleNo}       권한 삭제
POST   /system/pgm/access/permission/roles/{roleNo}/copy  권한 복사
GET    /system/pgm/access/permission/roles/{roleNo}/users 권한 사용자 조회
POST   /system/pgm/access/permission/roles/{roleNo}/users 권한 사용자 저장
GET    /system/pgm/access/permission/roles/{roleNo}/menus 권한 메뉴 조회
POST   /system/pgm/access/permission/roles/{roleNo}/menus  권한 메뉴 저장
```

### 4.2 프로그램관리 - 다국어 (Program Management - Multilingual)

#### 다국어 등록 (Label Management)
```
GET    /system/pgm/lang/label        다국어 라벨 조회
POST   /system/pgm/lang/label        다국어 라벨 저장 (추가/수정/삭제)
GET    /system/pgm/lang/label/all    전체 다국어 라벨 조회 (Frontend 배포용)
GET    /system/pgm/lang/label/messages 전체 다국어 메시지 조회 (Frontend 배포용)
```

#### 메시지 등록 (Message Management)
```
GET    /system/pgm/lang/message                    메시지 목록 조회 (페이징)
GET    /system/pgm/lang/message/{lang}/{msgKey}    메시지 상세 조회
POST   /system/pgm/lang/message                    메시지 저장 (추가/수정/삭제)
```

### 4.3 프로그램관리 - 코드관리 (Program Management - Code Management)

```
GET    /system/pgm/code             공통 코드 조회
POST   /system/pgm/code             공통 코드 등록
PUT    /system/pgm/code/{id}        공통 코드 수정
DELETE /system/pgm/code/{id}        공통 코드 삭제
```

### 4.4 회사/사업장/사용자관리 (Company/Business Site/User Management)

```
GET    /system/org/user              사용자 조회
POST   /system/org/user              사용자 등록
PUT    /system/org/user/{id}         사용자 수정
DELETE /system/org/user/{id}         사용자 삭제

GET    /system/org/company            법인 조회
POST   /system/org/company           법인 등록
PUT    /system/org/company/{id}      법인 수정
DELETE /system/org/company/{id}      법인 삭제

GET    /system/org/workplace         사업장 조회
POST   /system/org/workplace         사업장 등록
PUT    /system/org/workplace/{id}    사업장 수정
DELETE /system/org/workplace/{id}    사업장 삭제

GET    /system/org/workplaceuser     사업장사용자 조회
POST   /system/org/workplaceuser      사업장사용자 등록
PUT    /system/org/workplaceuser/{id} 사업장사용자 수정
DELETE /system/org/workplaceuser/{id} 사업장사용자 삭제

GET    /system/org/companyuser       회사사용자 조회
POST   /system/org/companyuser       회사사용자 등록
PUT    /system/org/companyuser/{id}  회사사용자 수정
DELETE /system/org/companyuser/{id}  회사사용자 삭제
```

---
---

## 5. 명명 규칙

### 5.1 명명 규칙

#### Controller 클래스
- 패턴: `{PackageName}Controller.java`
- 위치: `controller/` 하위
- 예: 
  - `MenuController.java` (`com.ocic.onerp.system.pgm.access.menu.controller`)
  - `PermissionController.java` (`com.ocic.onerp.system.pgm.access.permission.controller`)
  - `CodeController.java` (`com.ocic.onerp.system.pgm.code.controller`)
  - `LabelController.java` (`com.ocic.onerp.system.pgm.lang.label.controller`)
  - `MessageController.java` (`com.ocic.onerp.system.pgm.lang.message.controller`)
- 어노테이션: `@RestController`, `@RequestMapping`, `@RequiredArgsConstructor` 사용

#### Controller 클래스
- 패턴: `{PackageName}Controller.java`
- 위치: `controller/` 하위
- 예: `MenuController.java`, `PermissionController.java`, `CodeController.java`, `LabelController.java`, `MessageController.java`
- 어노테이션: `@RestController`, `@RequestMapping`, `@RequiredArgsConstructor` 사용

#### Service 클래스
- 패턴: `{PackageName}Service.java`
- 위치: `service/` 하위 (인터페이스/구현체 분리 없음)
- 예: `MenuService.java`, `PermissionService.java`, `CodeService.java`, `LabelService.java`, `MessageService.java`
- 어노테이션: `@Service`, `@RequiredArgsConstructor` 사용
- 구조: backend-project의 기존 Service 구조와 동일 (단일 클래스로 구현)

#### Mapper 인터페이스
- 패턴: `{PackageName}Mapper.java`
- 예: `MenuMapper.java`, `PermissionMapper.java`, `CodeMapper.java`, `LabelMapper.java`, `MessageMapper.java`

#### Mapper XML
- 패턴: `{PackageName}Mapper.xml`
- 위치: `src/main/resources/mapper/` 하위의 패키지 구조와 동일한 경로

#### DTO
- Request: `{FunctionName}Request.java`
- Response: `{FunctionName}Response.java`
- 위치: `dto/request/`, `dto/response/` 하위

#### Validator 클래스
- 패턴: `{PackageName}Validator.java`
- 위치: `validator/` 하위
- 예: `MenuValidator.java`, `PermissionValidator.java`
- 용도: 복잡한 비즈니스 검증 로직 처리
- 어노테이션: `@Component` 또는 `@Service` 사용
- 구조: Jakarta Bean Validation(`@Valid`, `@NotBlank` 등)과 함께 사용하거나, 커스텀 검증 로직 구현


### 5.2 표준 Controller 클래스 구조 예시

backend-project의 기존 구조를 따르는 Controller 클래스 예시:

```java
package com.ocic.onerp.system.pgm.lang.label.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.lang.label.service.LabelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "다국어 관리", description = "다국어 라벨 및 메시지 관리 API")
@Slf4j
@RestController
@RequestMapping("/system/pgm/lang/label")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class LabelController {

    private final LabelService labelService;

    @Operation(summary = "다국어 라벨 조회", description = "검색 조건에 따른 다국어 라벨 목록을 조회합니다.")
    @GetMapping
    public ResponseEntity<ApiResponse<LabelSearchResponse>> searchLabels(
            @RequestParam(value = "lang", required = false) String lang) {
        // 비즈니스 로직 호출
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
```

**주요 특징:**
- `@RestController`: REST API 컨트롤러로 등록
- `@RequestMapping`: 기본 경로 설정
- `@RequiredArgsConstructor`: Lombok을 사용한 생성자 주입
- `@Slf4j`: 로깅 지원
- `@Tag`, `@Operation`: Swagger 문서화
- `@SecurityRequirement`: 보안 요구사항 명시

### 5.3 표준 Service 클래스 구조 예시

backend-project의 기존 구조를 따르는 Service 클래스 예시:

```java
package com.ocic.onerp.system.pgm.lang.label.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.ocic.onerp.system.pgm.lang.label.mapper.LabelMapper;
import com.ocic.onerp.system.pgm.lang.label.dto.request.LabelSearchRequest;
import com.ocic.onerp.system.pgm.lang.label.dto.response.LabelSearchResponse;

@Slf4j
@Service
@RequiredArgsConstructor
public class LabelService {

    private final LabelMapper labelMapper;

    @Transactional(readOnly = true)
    public LabelSearchResponse searchLabelList(LabelSearchRequest request) {
        // 비즈니스 로직 구현
        // Mapper 호출
        return response;
    }
}
```

**주요 특징:**
- `@Service`: Spring Service 빈으로 등록
- `@RequiredArgsConstructor`: Lombok을 사용한 생성자 주입
- `@Slf4j`: 로깅 지원
- `@Transactional`: 트랜잭션 관리 (필요시 `readOnly = true` 사용)
- 인터페이스 없이 단일 클래스로 구현

### 5.4 표준 Mapper 인터페이스 구조 예시

```java
package com.ocic.onerp.system.pgm.lang.label.mapper;

import com.ocic.onerp.system.pgm.lang.label.dto.LabelDto;
import com.ocic.onerp.system.pgm.lang.label.dto.request.LabelSearchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LabelMapper {

    List<LabelDto> selectLabelList(LabelSearchRequest request);
    
    LabelDto selectLabelByKey(@Param("locable") String locable, @Param("lKey") String lKey);
    
    int insertLabel(LabelDto labelDto);
    
    int updateLabel(LabelDto labelDto);
    
    int deleteLabel(@Param("locable") String locable, @Param("lKey") String lKey);
}
```

**주요 특징:**
- `@Mapper`: MyBatis Mapper 인터페이스로 등록
- `@Param`: 파라미터 이름 명시 (필요시)
- 메서드명은 동사로 시작 (select, insert, update, delete)

### 5.5 표준 Validator 클래스 구조 예시

복잡한 비즈니스 검증 로직을 처리하는 Validator 클래스 예시:

```java
package com.ocic.onerp.system.pgm.access.menu.validator;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.ocic.onerp.system.pgm.access.menu.dto.request.MenuSaveRequest;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.exception.ErrorCode;

@Slf4j
@Component
@RequiredArgsConstructor
public class MenuValidator {

    public void validateSaveRequest(MenuSaveRequest request) {
        // 복잡한 비즈니스 검증 로직
        if (request.getPgmNo() == null || request.getPgmNo().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Program number is required");
        }
        
        // 추가 검증 로직...
    }
}
```

**주요 특징:**
- `@Component`: Spring 컴포넌트로 등록
- `@RequiredArgsConstructor`: Lombok을 사용한 생성자 주입
- `@Slf4j`: 로깅 지원
- 비즈니스 검증 실패 시 `OnerpBizException` 발생
- Jakarta Bean Validation으로 처리하기 어려운 복잡한 검증 로직 처리

---

## 6. 주요 변경 사항 (기존 구조 대비)

### 6.1 개선된 부분
1. **메뉴 구조와 정확히 일치**: 제공된 메뉴 구조도와 1:1 매핑
2. **패키지 구조 명확화**: 메뉴 구조에 맞춰 3Depth까지 명확하게 구조화
3. **도메인 분리**: 시스템관리 도메인을 `com.ocic.onerp.system.*` 하위에 위치
4. **약어 사용**: `program` → `pgm` 약어 사용
5. **레벨 구조 정리**: `org` 레벨을 `pgm`과 동일한 레벨로 구성
6. **REST API 경로 최적화**: 중복 패턴 제거로 URL 간소화
   - `/system/pgm/access/menu` - 메뉴관리
   - `/system/pgm/access/permission` - 권한관리
   - `/system/pgm/lang/label` - 다국어 등록
   - `/system/pgm/lang/message` - 메시지 등록
   - `/system/pgm/code` - 코드관리
   - `/system/org/user` - 사용자 등록
   - `/system/org/company` - 법인관리
   - `/system/org/workplace` - 사업장등록
   - `/system/org/workplaceuser` - 사업장사용자등록
   - `/system/org/companyuser` - 회사사용자등록
7. **명명 규칙 개선**: 
   - `LanguageController` → `LabelController` (다국어 라벨 관리)
   - `LanguageService` → `LabelService`
   - `LanguageMapper` → `LabelMapper`
   - `LanguageMessageController` → `MessageController` (다국어 메시지 관리)
   - `LanguageMessageService` → `MessageService`
   - `LanguageMessageMapper` → `MessageMapper`
8. **Validator 패키지 추가**: 복잡한 비즈니스 검증 로직을 처리하기 위한 Validator 패키지 추가
   - 각 도메인별 패키지에 `validator/` 폴더 추가
   - Jakarta Bean Validation으로 처리하기 어려운 복잡한 검증 로직 처리
   - Service에서 Validator를 주입받아 사용

### 6.2 유지된 부분
1. **레이어 구조**: controller/service/mapper/dto/validator 일관성 유지
2. **명명 규칙**: 기존 명명 규칙 준수
3. **시스템관리 도메인**: system 패키지 하위에 유지

---

## 7. 패키지 구조 요약

### 7.1 3Depth 구조 매핑
- **1Depth (최상위)**: `com.ocic.onerp.system` (시스템관리)
- **2Depth (중간)**: `com.ocic.onerp.system.{메뉴그룹}` (예: `pgm`, `org`)
- **3Depth (최종)**: `com.ocic.onerp.system.{메뉴그룹}.{세부메뉴}` (예: `pgm.access.menu`, `pgm.access.permission`, `pgm.lang.label`, `pgm.lang.message`, `pgm.code`, `org.user`, `org.company`, `org.workplace`, `org.workplaceuser`, `org.companyuser`)

### 7.2 도메인별 패키지 및 주요 클래스
**시스템관리 (System)**:
- `com.ocic.onerp.system.pgm.access.menu` - 메뉴관리
  - `MenuController`, `MenuService`, `MenuMapper`
- `com.ocic.onerp.system.pgm.access.permission` - 권한관리
  - `PermissionController`, `PermissionService`, `PermissionMapper`
- `com.ocic.onerp.system.pgm.lang.label` - 다국어 등록
  - `LabelController`, `LabelService`, `LabelMapper`
- `com.ocic.onerp.system.pgm.lang.message` - 메시지 등록
  - `MessageController`, `MessageService`, `MessageMapper`
- `com.ocic.onerp.system.pgm.code` - 공통 코드관리
  - `CodeController`, `CodeService`, `CodeMapper`
- `com.ocic.onerp.system.org.user` - 사용자 등록
  - `UserController`, `UserService`, `UserMapper`
- `com.ocic.onerp.system.org.company` - 법인관리
  - `CompanyController`, `CompanyService`, `CompanyMapper`
- `com.ocic.onerp.system.org.workplace` - 사업장등록
  - `WorkplaceController`, `WorkplaceService`, `WorkplaceMapper`
- `com.ocic.onerp.system.org.workplaceuser` - 사업장사용자등록
  - `WorkplaceUserController`, `WorkplaceUserService`, `WorkplaceUserMapper`
- `com.ocic.onerp.system.org.companyuser` - 회사사용자등록
  - `CompanyUserController`, `CompanyUserService`, `CompanyUserMapper`

### 7.3 주요 특징
1. **메뉴 구조 기반**: 제공된 메뉴 구조도에 정확히 맞춰 설계
2. **약어 사용**: 첫 번째 패키지명은 업계 표준 약어 사용 (`pgm`, `org`)
3. **의미있는 하위 패키지**: 실제 메뉴 기능명을 패키지명으로 사용
4. **확장 용이성**: 각 도메인 내에서 기능 추가가 쉬움
5. **표준 레이어**: Controller, Service, Mapper, DTO, Validator로 일관된 구조
6. **메뉴 매핑**: 패키지 구조가 실제 ERP 메뉴 구조와 1:1 매핑
7. **확장성**: 향후 마이크로서비스 분리 시 유리한 구조
8. **검증 로직 분리**: Validator 패키지를 통한 비즈니스 검증 로직 분리
9. **REST API 최적화**: 중복 패턴 제거로 간결하고 일관된 URL 구조

---

## 8. 애플리케이션 설정

### 8.1 SystemServiceApplication 설정

시스템관리 도메인을 `com.ocic.onerp.system.*` 하위에 위치했으므로, 애플리케이션 설정은 다음과 같습니다:

```java
@SpringBootApplication(scanBasePackages = {
    "com.ocic.onerp.system",  // 시스템관리
    "com.ocic.onerp.common"
})
@MapperScan(basePackages = {
    "com.ocic.onerp.system",
    "com.ocic.onerp.common.message.mapper",
    "com.ocic.onerp.common.security.mapper"
})
```

---

## 9. 참고사항

- **시스템관리 패키지**: `com.ocic.onerp.system.*` 하위에 위치
- 각 도메인은 독립적으로 개발 가능
- **REST API 경로 정책**: 시스템관리 도메인은 `/system/{domain}/{function}` 형식 사용
  - 프로그램관리 - 접근 관리: `/system/pgm/access/{function}` (예: `/system/pgm/access/menu`, `/system/pgm/access/permission`)
  - 프로그램관리 - 다국어: `/system/pgm/lang/{function}` (예: `/system/pgm/lang/label`, `/system/pgm/lang/message`)
  - 프로그램관리 - 코드관리: `/system/pgm/code`
  - 회사/사업장/사용자관리: `/system/org/{function}` (예: `/system/org/user`, `/system/org/company`, `/system/org/workplace`)
- **명명 규칙**: 
  - Controller: `{PackageName}Controller` (예: `LabelController`, `MessageController`)
  - Service: `{PackageName}Service` (예: `LabelService`, `MessageService`)
  - Mapper: `{PackageName}Mapper` (예: `LabelMapper`, `MessageMapper`)
- Mapper XML은 패키지 구조와 동일한 경로에 위치
- 3Depth까지의 구조로 세분화하여 관리
- 프로시저 변환 시 기존 패키지 구조를 준수하여 일관성 유지
- 도메인별 명확한 분리로 향후 마이크로서비스 분리 시 유리
- **약어 사용**: `program` → `pgm` 약어 사용
- **레벨 구조**: `pgm`과 `org`는 동일한 레벨 (2Depth)


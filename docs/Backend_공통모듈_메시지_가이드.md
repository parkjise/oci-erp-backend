# Backend 공통모듈 메시지 가이드

## 개요

본 문서는 ONERP 백엔드 프로젝트에서 비즈니스 예외 메시지를 처리하는 방법에 대한 개발자 가이드를 제공합니다. 통일된 방식으로 행 번호를 포함한 오류 메시지와 복수 메시지를 조합하는 방법을 다룹니다.

## 목차

1. [메시지 코드 포맷](#메시지-코드-포맷)
2. [기본 메시지 처리](#기본-메시지-처리)
3. [통일된 메시지 조합 방식](#통일된-메시지-조합-방식)
4. [프리픽스 메시지 키](#프리픽스-메시지-키)
5. [사용 예시](#사용-예시)
6. [메시지 처리 흐름도](#메시지-처리-흐름도)

---

## 메시지 코드 포맷

ONERP 프로젝트에서는 모듈별로 메시지 코드를 구분하여 사용합니다. 메시지 코드는 다음 포맷을 따릅니다:

```
MSG_{모듈코드}_{4자리번호}
```

### 모듈별 메시지 코드

| 모듈     | 코드 | 예시          |
| -------- | ---- | ------------- |
| 공통     | `CM` | `MSG_CM_0001` |
| 재무회계 | `FC` | `MSG_FC_0001` |
| 시스템   | `SY` | `MSG_SY_0001` |
| 전자결재 | `EA` | `MSG_EA_0001` |

### 모듈별 프리픽스 코드

프리픽스 메시지 키는 `MSG_{모듈코드}_PFX_****`

### 사용 예시

```java
// 공통 모듈 메시지
throw new OnerpBizException("MSG_CM_0001");

// 재무회계 모듈 메시지
throw new OnerpBizException("MSG_FC_0001", arg1, arg2);

// 시스템 모듈 메시지
throw new OnerpBizException("MSG_SY_0001");

// 전자결재 모듈 메시지
throw new OnerpBizException("MSG_EA_0001", arg1);
```

**주의사항:**

- 모든 메시지 코드는 `ONERP_LANG_MESSAGE` 테이블에 등록되어 있어야 합니다.
- 메시지 코드는 대문자로 작성하며, 모듈 코드는 2자리 영문 대문자입니다.
- 번호는 4자리 숫자로 구성됩니다 (예: `0001`, `0126`, `1173`).

---

## 기본 메시지 처리

### 1. ErrorCode를 사용한 예외 처리

가장 기본적인 방법으로, `ErrorCode` enum에 정의된 메시지 키를 사용합니다.

```java
// ErrorCode만 사용
throw new OnerpBizException(ErrorCode.INVALID_INPUT);

// ErrorCode와 메시지 인자 사용
throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, userId);
```

**특징:**

- `ErrorCode` enum에 정의된 메시지 키를 사용
- HTTP 상태 코드가 자동으로 설정됨
- 다국어 메시지 지원

### 2. 메시지 키를 직접 사용한 예외 처리

프론트엔드에서 직접 처리할 메시지 키를 사용할 때 유용합니다.

```java
// 메시지 키만 사용
throw new OnerpBizException("MSG_CM_0088");

// 메시지 키와 인자 사용
throw new OnerpBizException("MSG_CM_0088", arg1, arg2);
```

**특징:**

- `ErrorCode.DEFAULT_BIZ_ERROR`를 기본으로 사용
- HTTP 상태 코드: 400 Bad Request
- 메시지 키는 DB에 등록되어 있어야 함

---

## 행 번호 포함 메시지 처리

배치 처리나 파일 업로드 등에서 행 단위로 오류를 처리할 때 사용합니다.

**중요:** 프리픽스 메시지 키는 반드시 명시적으로 전달해야 합니다. 기본 프리픽스 자동 사용은 지원하지 않습니다.

### 사용법

```java
// 기본 프리픽스 사용 (MSG_CM_PFX_0001)
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_PFX_0001",        // 프리픽스 키 (명시적으로 전달)
    "MSG_CM_0088",            // 메시지 키
    new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
    null                      // 실제 메시지키의 인자
);

// 메시지 인자 포함
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_PFX_0001",        // 프리픽스 키
    "MSG_CM_0088",            // 메시지 키
    new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
    new Object[] {arg1, arg2} // 실제 메시지키의 인자
);

// 커스텀 프리픽스 사용
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_PFX_0002",        // 커스텀 프리픽스 키
    "MSG_CM_0126",            // 메시지 키
    new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
    null                      // 실제 메시지키의 인자
);
```

**결과 메시지:**

- 기본 프리픽스 (MSG_CM_PFX_0001): `"3번째 행에 계정코드를 입력하세요."`
- 커스텀 프리픽스 (MSG_CM_PFX_0002): `"3번째 행에 계정코드를 더블클릭하여 관리항목을 선택하세요."`

**예시:**

```java
for (int i = 0; i < detailList.size(); i++) {
    int rowNum = i + 1;

            // 계정코드 필수 입력 체크 (기본 프리픽스 사용)
            if (!StringUtils.hasText(detail.getAccCode())) {
                throw OnerpBizException.withCombinedMessages(
                    "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                    "MSG_CM_0088",            // 실제 메시지키
                    new Object[] {rowNum},     // 프리픽스 메시지키의 인자 (행 번호)
                    null                      // 실제 메시지키의 인자
                );
            }

            // 화폐단위 필수 입력 체크 (기본 프리픽스 사용)
            if (!StringUtils.hasText(detail.getCurr())) {
                throw OnerpBizException.withCombinedMessages(
                    "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                    "MSG_CM_1173",            // 실제 메시지키
                    new Object[] {rowNum},     // 프리픽스 메시지키의 인자 (행 번호)
                    null                      // 실제 메시지키의 인자
                );
            }

            // 관리항목1 체크 (커스텀 프리픽스 사용)
            if ("1".equals(detail.getAccMgmtNbr1Opt())
                && detail.getAccMgmtNbr1Type() != null
                && !"00".equals(detail.getAccMgmtNbr1Type())
                && !StringUtils.hasText(detail.getAccMgmtNbr1())) {
                throw OnerpBizException.withCombinedMessages(
                    "MSG_CM_PFX_0002",        // 커스텀 프리픽스 메시지키
                    "MSG_CM_0126",            // 실제 메시지키
                    new Object[] {rowNum},     // 프리픽스 메시지키의 인자 (행 번호)
                    null                      // 실제 메시지키의 인자
                );
            }
}
```

---

## 순수 메시지 조합

플레이스홀더가 필요 없고, 단순히 두 개의 메시지를 조합만 하고 싶은 경우 사용합니다.

### 사용법

```java
// 두 메시지 조합 (인자 없음)
throw OnerpBizException.withCombinedMessages("MSG_CM_0088", "MSG_CM_0126");

// 두 메시지 조합 (인자 포함)
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_0088",           // 첫 번째 메시지 키
    "MSG_CM_0126",           // 두 번째 메시지 키
    new Object[] {arg1},     // 첫 번째 메시지 인자
    new Object[] {arg2}      // 두 번째 메시지 인자
);
```

**결과 메시지:**

- 한국어: `"계정코드를 입력하세요. 관리항목을 선택하세요."`
- 영어: `"Please enter account code. Please select management item."`

**예시:**

```java
// 복합 검증 오류
if (!StringUtils.hasText(detail.getAccCode())
    && !StringUtils.hasText(detail.getAccMgmtNbr1())) {
    throw OnerpBizException.withCombinedMessages(
        "MSG_CM_0088",  // 계정코드를 입력하세요
        "MSG_CM_0126"   // 관리항목을 선택하세요
    );
}

// 인자 포함 예시
if (amount < minAmount && amount > maxAmount) {
    throw OnerpBizException.withCombinedMessages(
        "MSG_CM_0100",                    // 최소 금액은 {0}원입니다
        "MSG_CM_0101",                    // 최대 금액은 {0}원입니다
        new Object[] {minAmount},         // 첫 번째 메시지 인자
        new Object[] {maxAmount}           // 두 번째 메시지 인자
    );
}
```

**특징:**

- 플레이스홀더 불필요: 행 번호나 다른 동적 값이 필요 없는 경우 사용
- 간단한 조합: 두 메시지를 공백으로 구분하여 결합
- 각 메시지 독립 처리: 각 메시지가 독립적으로 다국어 처리됨

---

## 공통 메시지 키 등록

행 번호 오류 메시지를 사용하기 전에 다음 메시지 키들을 DB에 등록해야 합니다.

### 필수 메시지 키

#### 1. 기본 프리픽스 (권장)

| 메시지 키         | 한국어          | 영어        |
| ----------------- | --------------- | ----------- |
| `MSG_CM_PFX_0001` | `{0}번째 행에 ` | `Row {0}: ` |

**참고:** `MSG_CM_PFX_0001`은 가장 일반적으로 사용되는 기본 프리픽스입니다. 하지만 자동으로 적용되지 않으므로 명시적으로 전달해야 합니다.

#### 2. 커스텀 프리픽스 (선택)

| 메시지 키         | 한국어                                  | 영어                                         |
| ----------------- | --------------------------------------- | -------------------------------------------- |
| `MSG_CM_PFX_0002` | `{0}번째 행에 계정코드를 더블클릭하여 ` | `Row {0}: Double-click the account code to ` |
| `MSG_CM_PFX_0003` | `{0}번째 행에 파일을 업로드하여 `       | `Row {0}: Upload file to `                   |

**주의:** 프리픽스 메시지 키는 `ONERP_LANG_MESSAGE` 테이블에 등록되어 있어야 합니다.

---

## 사용 예시

### 예시 1: 전표 등록 서비스 (프리픽스 사용)

```java
@Slf4j
@Service
@RequiredArgsConstructor
public class SlipRegistService {

    private void validateDetailList(List<SlipRegistDetailRequest> detailList) {
        if (detailList == null || detailList.isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        for (int i = 0; i < detailList.size(); i++) {
            SlipRegistDetailRequest detail = detailList.get(i);
            int rowNum = i + 1; // 행번호는 1부터 시작

            // 계정코드 필수 입력 체크 (프리픽스 사용)
            if (!StringUtils.hasText(detail.getAccCode())) {
                throw OnerpBizException.withCombinedMessages(
                    "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                    "MSG_CM_0088",            // 실제 메시지키
                    new Object[] {rowNum},    // 프리픽스 메시지키의 인자 (행 번호)
                    null                      // 실제 메시지키의 인자
                );
            }

            // 관리항목1 체크 (커스텀 프리픽스 사용)
            if ("1".equals(detail.getAccMgmtNbr1Opt())
                && detail.getAccMgmtNbr1Type() != null
                && !"00".equals(detail.getAccMgmtNbr1Type())
                && !StringUtils.hasText(detail.getAccMgmtNbr1())) {
                throw OnerpBizException.withCombinedMessages(
                    "MSG_CM_PFX_0002",        // 커스텀 프리픽스 메시지키
                    "MSG_CM_0126",            // 실제 메시지키
                    new Object[] {rowNum},    // 프리픽스 메시지키의 인자 (행 번호)
                    null                      // 실제 메시지키의 인자
                );
            }

            // 차변/대변 금액 체크 (프리픽스 + 인자)
            BigDecimal occurAmt = parseBigDecimal(detail.getOccurAmt());
            if (occurAmt == null || occurAmt.compareTo(BigDecimal.ZERO) == 0) {
                throw OnerpBizException.withCombinedMessages(
                    "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                    "MSG_CM_0091",            // 실제 메시지키
                    new Object[] {rowNum},    // 프리픽스 메시지키의 인자 (행 번호)
                    null                      // 실제 메시지키의 인자
                );
            }
        }
    }
}
```

### 예시 2: 파일 업로드 서비스 (프리픽스 사용)

```java
@Slf4j
@Service
@RequiredArgsConstructor
public class FileUploadService {

    public void validateUploadFile(MultipartFile file, int rowNumber) {
        // 파일명 체크
        if (file.getOriginalFilename() == null || file.getOriginalFilename().isEmpty()) {
            throw OnerpBizException.withCombinedMessages(
                "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                "MSG_FILE_001",           // 실제 메시지키
                new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
                null                      // 실제 메시지키의 인자
            );
        }

        // 파일 크기 체크 (프리픽스 + 메시지 인자)
        if (file.getSize() > MAX_FILE_SIZE) {
            throw OnerpBizException.withCombinedMessages(
                "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                "MSG_FILE_002",           // 실제 메시지키
                new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
                new Object[] {MAX_FILE_SIZE} // 실제 메시지키의 인자
            );
        }

        // 파일 형식 체크 (커스텀 프리픽스 + 메시지 인자)
        String extension = getFileExtension(file.getOriginalFilename());
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw OnerpBizException.withCombinedMessages(
                "MSG_CM_PFX_0003",        // 커스텀 프리픽스 메시지키
                "MSG_FILE_003",           // 실제 메시지키
                new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
                new Object[] {extension}  // 실제 메시지키의 인자
            );
        }
    }
}
```

### 예시 3: 배치 처리 서비스 (프리픽스 사용)

```java
@Slf4j
@Service
@RequiredArgsConstructor
public class BatchProcessService {

    public void processBatchData(List<BatchDataRequest> dataList) {
        for (int i = 0; i < dataList.size(); i++) {
            BatchDataRequest data = dataList.get(i);
            int rowNum = i + 1;

            try {
                validateData(data, rowNum);
                processData(data);
            } catch (OnerpBizException e) {
                // 행 번호가 포함된 예외는 그대로 전파
                throw e;
            }
        }
    }

    private void validateData(BatchDataRequest data, int rowNumber) {
        // 필수 필드 체크
        if (data.getCode() == null || data.getCode().isEmpty()) {
            throw OnerpBizException.withCombinedMessages(
                "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                "MSG_BATCH_001",          // 실제 메시지키
                new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
                null                      // 실제 메시지키의 인자
            );
        }

        // 중복 체크 (프리픽스 + 메시지 인자)
        if (isDuplicate(data.getCode())) {
            throw OnerpBizException.withCombinedMessages(
                "MSG_CM_PFX_0001",        // 프리픽스 메시지키
                "MSG_BATCH_002",           // 실제 메시지키
                new Object[] {rowNumber}, // 프리픽스 메시지키의 인자 (행 번호)
                new Object[] {data.getCode()} // 실제 메시지키의 인자
            );
        }
    }
}
```

### 예시 4: 순수 메시지 조합 (프리픽스 없음)

```java
@Slf4j
@Service
@RequiredArgsConstructor
public class ValidationService {

    public void validateComplexRule(ValidationRequest request) {
        // 복합 검증: 여러 조건을 동시에 체크하여 하나의 메시지로 조합
        if (!StringUtils.hasText(request.getAccountCode())
            && !StringUtils.hasText(request.getDeptCode())) {
            // 두 개의 오류를 하나의 메시지로 조합
            throw OnerpBizException.withCombinedMessages(
                "MSG_CM_0088",  // 계정코드를 입력하세요
                "MSG_CM_0105"   // 부서코드를 입력하세요
            );
        }

        // 금액 범위 검증 (인자 포함)
        if (request.getAmount() < 1000 && request.getAmount() > 1000000) {
            throw OnerpBizException.withCombinedMessages(
                "MSG_CM_0100",                    // 최소 금액은 {0}원입니다
                "MSG_CM_0101",                    // 최대 금액은 {0}원입니다
                new Object[] {1000},              // 첫 번째 메시지 인자
                new Object[] {1000000}            // 두 번째 메시지 인자
            );
        }
    }
}
```

---

## 메시지 처리 흐름도

### 통일된 메시지 조합 처리

```
[서비스 코드]
    ↓
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_PFX_0001",        // 프리픽스 메시지키
    "MSG_CM_0088",            // 실제 메시지키
    new Object[] {3},         // 프리픽스 메시지키의 인자 (행 번호)
    null                      // 실제 메시지키의 인자
)
    ↓
[OnerpBizException]
생성: "@COMBINE:MSG_CM_PFX_0001:MSG_CM_0088"
인자: [new Object[] {3}, null]
    ↓
[GlobalExceptionHandler]
@ExceptionHandler(OnerpBizException.class)
    ↓
[CommonExceptionProcessor]
handleOnerpBizExceptionAsApiResponse()
    ↓
processCombinedMessages()
    ↓
[CommonMessageService]
1. "MSG_CM_PFX_0001" 조회 (인자: [3]) → "3번째 행에 "
2. "MSG_CM_0088" 조회 (인자: null) → "계정코드를 입력하세요."
    ↓
결합: "3번째 행에 계정코드를 입력하세요."
    ↓
[ApiResponse]
반환: { code: "4004", message: "3번째 행에 계정코드를 입력하세요." }
```

### 프리픽스 없음 메시지 조합 처리

```
[서비스 코드]
    ↓
throw OnerpBizException.withCombinedMessages("MSG_CM_0088", "MSG_CM_0126", null, null)
    ↓
[OnerpBizException]
생성: "@COMBINE:MSG_CM_0088:MSG_CM_0126"
인자: [null, null]
    ↓
[GlobalExceptionHandler]
@ExceptionHandler(OnerpBizException.class)
    ↓
[CommonExceptionProcessor]
handleOnerpBizExceptionAsApiResponse()
    ↓
processCombinedMessages()
    ↓
[CommonMessageService]
1. "MSG_CM_0088" 조회 → "계정코드를 입력하세요."
2. "MSG_CM_0126" 조회 → "관리항목을 선택하세요."
    ↓
결합: "계정코드를 입력하세요. 관리항목을 선택하세요."
    ↓
[ApiResponse]
반환: { code: "4004", message: "계정코드를 입력하세요. 관리항목을 선택하세요." }
```

---

## 주의사항

### 1. 행 번호는 1부터 시작

행 번호는 사용자에게 표시되는 번호이므로 1부터 시작해야 합니다.

```java
// 올바른 예
for (int i = 0; i < list.size(); i++) {
    int rowNum = i + 1; // 1부터 시작
    throw OnerpBizException.withCombinedMessages(
        "MSG_CM_PFX_0001",
        "MSG_CM_0088",
        new Object[] {rowNum},
        null
    );
}

// 잘못된 예
for (int i = 0; i < list.size(); i++) {
    int rowNum = i; // 0부터 시작 (잘못됨)
    throw OnerpBizException.withCombinedMessages(
        "MSG_CM_PFX_0001",
        "MSG_CM_0088",
        new Object[] {rowNum},
        null
    );
}
```

### 2. 프리픽스 메시지 키는 반드시 등록

프리픽스 메시지 키가 DB에 등록되지 않으면 메시지 키 자체가 반환됩니다.

```java
// 프리픽스가 등록되지 않은 경우
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_PFX_9999",  // DB에 없음
    "MSG_CM_0088",
    new Object[] {3},
    null
);
// 결과: "MSG_CM_PFX_9999계정코드를 입력하세요." (의도하지 않은 결과)
```

### 3. 메시지 키는 DB에 등록되어 있어야 함

모든 메시지 키는 `ONERP_LANG_MESSAGE` 테이블에 등록되어 있어야 합니다.

### 4. 통일된 방식 사용

모든 메시지 처리는 `withCombinedMessages` 하나의 메서드로 통일되어 있습니다. 프리픽스가 필요하면 `messageKey1`에 프리픽스 메시지키를 넣고, `messageArgs1`에 행 번호를 넣으면 됩니다.

---

## 마이그레이션 가이드

기존 코드를 새로운 통일된 방식으로 마이그레이션하는 방법입니다.

```java
// 통일된 방식: withCombinedMessages 하나로 통일
// 프리픽스 사용
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_PFX_0001",        // 프리픽스 메시지키
    "MSG_CM_0088",            // 실제 메시지키
    new Object[] {rowNum},    // 프리픽스 메시지키의 인자 (행 번호)
    null                      // 실제 메시지키의 인자
);

// 커스텀 프리픽스 사용
throw OnerpBizException.withCombinedMessages(
    "MSG_CM_PFX_0002",        // 커스텀 프리픽스 메시지키
    "MSG_CM_0126",            // 실제 메시지키
    new Object[] {rowNum},    // 프리픽스 메시지키의 인자 (행 번호)
    null                      // 실제 메시지키의 인자
);

// 프리픽스 없음
throw OnerpBizException.withCombinedMessages("MSG_CM_0088", "MSG_CM_0126");
```

**장점:**

- **통일된 API**: 모든 메시지 처리를 하나의 메서드로 처리
- **간결함**: 프리픽스가 필요하면 `messageKey1`에 프리픽스 메시지키를 넣고, `messageArgs1`에 행 번호를 넣으면 됨
- **유연함**: 메시지 1개, 2개, 인자 포함 등 모든 케이스 지원
- 메시지 키를 통한 다국어 지원
- 재사용 가능한 프리픽스
- 유지보수 용이

---

## 참고 자료

- [ErrorCode.java](../common-lib/src/main/java/com/ocic/onerp/common/exception/ErrorCode.java)
- [OnerpBizException.java](../common-lib/src/main/java/com/ocic/onerp/common/exception/OnerpBizException.java)
- [CommonExceptionProcessor.java](../common-lib/src/main/java/com/ocic/onerp/common/exception/CommonExceptionProcessor.java)
- [CommonMessageService.java](../common-lib/src/main/java/com/ocic/onerp/common/message/CommonMessageService.java)

---

## 문의

본 가이드에 대한 문의사항이나 개선 제안이 있으시면 개발팀에 문의해주세요.


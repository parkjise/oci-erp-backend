# 마감 체크(chkGlDate) 적용 개발 가이드

## 개요
전표 저장, 수정, 삭제 등 회계 기한 내의 업무 처리가 가능한지 확인하기 위해 마감 체크(`chkGlDate`)를 수행해야 합니다.

## 백엔드 적용 방법 (Java/Spring)

### 1. 서비스 주입
`ClosingCheckService`를 주입받아 사용합니다.

```java
private final ClosingCheckService closingCheckService;
```

### 2. 마감 체크 호출
비즈니스 로직 실행 전 또는 실행 중에 마감 체크를 수행합니다. 마감 기한이 지난 경우 `OnerpBizException`이 발생하며 업무 에러 메시지가 사용자에게 전달됩니다.

```java
// 사무소ID, 업무일자, 업무구분(GL/SL/...)
closingCheckService.chkGlDate(officeId, glDate, "GL");
```

## 프론트엔드 적용 방법 (TypeScript/React)

### 1. 서비스 임포트
`closingService`를 임포트하여 사용합니다.

```typescript
import { closingService } from '@/pages/com/biz/closingService';
```

### 2. 마감 체크 호출 (Compoent/Store)
데이터 저장 전 await 문을 사용하여 체크 결과를 확인합니다.

```typescript
const isClose = await closingService.chkGlDate(officeId, bizDate, bizType);
if (isClose) return; // 마감되었으면 중단 (에러 메시지는 서비스 내에서 Alert으로 표시됨)
```

## 비고
- 마감 체크 로직은 구시스템의 `FCM_CHK_GL_DATE` 함수를 기반으로 동작합니다.
- 마감 체크 실패 시 사용자에게 즉시 피드백을 주어야 하므로 저장 로직 최상단에 배치하는 것이 좋습니다.

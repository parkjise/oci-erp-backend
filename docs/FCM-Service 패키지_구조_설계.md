# FCM-Service 패키지 구조 설계

## 개요

fcm-service는 제공된 메뉴 구조도를 기반으로 패키지 구조를 설계합니다.
실제 ERP 메뉴 구조와 1:1 매핑되도록 구성합니다.

**도메인 분리 원칙:**
- **재무회계 (FCM)**: `com.ocic.onerp.fcm.*` 하위에 위치 (총계정원장, 매입채무, 매출채권, 고정자산, 기준정보)
- **기타 도메인**: `com.ocic.onerp.{domain}.*` 하위에 위치 (관리회계, 구매재고, 인사급여, 자금관리)
- 각 도메인은 독립적인 최상위 패키지로 분리하여 명확한 경계 유지

**패키지 구조 원칙:**
- 재무회계 도메인은 `com.ocic.onerp.fcm.*` 하위에 위치
- 관리회계, 구매재고, 인사급여, 자금관리는 `com.ocic.onerp.{domain}.*` 하위에 위치
- 1Depth → 최상위 패키지 (약어 사용)
- 2Depth → 중간 패키지 (메뉴 그룹)
- 3Depth → 최종 기능 패키지 (세부 메뉴)
- 첫 번째 패키지명은 업계 표준 약어 사용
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
├── fcm             (Financial & Cost Management - 재무회계)
│   ├── gl          (General Ledger - 총계정원장)
│   │   ├── slip        (전표관리)
│   │   ├── settlement  (결산관리)
│   │   └── closing     (월마감관리)
│   │
│   ├── ap          (Accounts Payable - 매입채무)
│   │   ├── evidence    (증빙관리)
│   │   ├── expense     (지출결의)
│   │   └── payment     (지급처리)
│   │
│   ├── ar          (Accounts Receivable - 매출채권)
│   │   ├── sales       (매출처리)
│   │   ├── receipt     (수금처리)
│   │   └── taxinvoice  (매출세금계산서)
│   │
│   ├── fa          (Fixed Assets - 고정자산)
│   │   ├── asset       (고정자산관리)
│   │   └── master      (기준정보)
│   │
│   └── md          (Master Data - 기준정보)
│       ├── partner     (거래처관리)
│       ├── account     (계정코드관리)
│       └── other       (기타관리)
│
├── ma              (Management Accounting - 관리회계)
│   └── budget      (예산)
│       ├── master  (기준정보)
│       └── allocation (예산배정)
│
├── po              (Purchase & Inventory - 구매재고)
│   ├── purchase    (구매)
│   │   ├── requisition (구매요청)
│   │   └── approval    (구매결의)
│   └── receipt     (구매입고)
│       └── detail   (구매입고)
│
├── hr              (Human Resources & Payroll - 인사급여)
│   └── management  (인사관리)
│       ├── organization (조직관리)
│       └── basic   (인사기본)
│
└── tr              (Treasury - 자금관리)
    ├── master      (기준정보)
    │   └── detail   (기준정보)
    ├── billsreceivable (받을어음)
    │   └── detail   (받을어음)
    ├── billspayable (지급어음)
    │   └── detail   (지급어음)
    ├── epayment    (전자결제)
    │   └── issuance (발행)
    ├── deposit     (예적금)
    │   └── detail   (예적금)
    ├── borrowing   (차입금)
    │   └── detail   (차입금)
    ├── settlement  (자금결산)
    │   └── slip    (자금전표)
    └── cashflow    (자금수지)
        └── detail   (자금수지)
```

---

## 2. 상세 패키지 구조 (도메인별)

### 2.1 총계정원장 (GL - General Ledger)

```
com.ocic.onerp.fcm.gl
├── slip/                  (전표관리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
├── settlement/           (결산관리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
└── closing/              (월마감관리)
    ├── controller/
    ├── service/
    ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.2 매입채무 (AP - Accounts Payable)

```
com.ocic.onerp.fcm.ap
├── evidence/            (증빙관리)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
├── expense/             (지출결의)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
└── payment/             (지급처리)
        ├── controller/
        ├── service/
        ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.3 매출채권 (AR - Accounts Receivable)

```
com.ocic.onerp.fcm.ar
├── sales/               (매출처리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
├── receipt/             (수금처리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
└── taxinvoice/          (매출세금계산서)
    ├── controller/
    ├── service/
    ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.4 고정자산 (FA - Fixed Assets)

```
com.ocic.onerp.fcm.fa
├── asset/               (고정자산관리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
└── master/              (기준정보)
    ├── controller/
    ├── service/
    ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.5 기준정보 (MD - Master Data)

```
com.ocic.onerp.fcm.md
├── partner/             (거래처관리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
├── account/             (계정코드관리)
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   └── validator/
│
└── other/               (기타관리)
    ├── controller/
    ├── service/
    ├── mapper/
    ├── dto/
    │   ├── request/
    │   └── response/
    └── validator/
```

### 2.6 관리회계 (MA - Management Accounting)

```
com.ocic.onerp.ma
└── budget/              (예산)
    ├── master/          (기준정보)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   └── validator/
    │
    └── allocation/      (예산배정)
        ├── controller/
        ├── service/
        ├── mapper/
        ├── dto/
        │   ├── request/
        │   └── response/
        └── validator/
```

### 2.7 구매재고 (PO - Purchase & Inventory)

```
com.ocic.onerp.po
├── purchase/            (구매)
│   ├── requisition/     (구매요청)
│   │   ├── controller/
│   │   ├── service/
│   │   ├── mapper/
│   │   ├── dto/
│   │   │   ├── request/
│   │   │   └── response/
│   │   └── validator/
│   │
│   └── approval/        (구매결의)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
└── receipt/             (구매입고)
    └── detail/          (구매입고)
        ├── controller/
        ├── service/
        ├── mapper/
        ├── dto/
        │   ├── request/
        │   └── response/
        └── validator/
```

### 2.8 인사급여 (HR - Human Resources & Payroll)

```
com.ocic.onerp.hr
└── management/          (인사관리)
    ├── organization/    (조직관리)
    │   ├── controller/
    │   ├── service/
    │   ├── mapper/
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   └── validator/
    │
    └── basic/           (인사기본)
        ├── controller/
        ├── service/
        ├── mapper/
        ├── dto/
        │   ├── request/
        │   └── response/
        └── validator/
```

### 2.9 자금관리 (TR - Treasury)

```
com.ocic.onerp.tr
├── master/              (기준정보)
│   └── detail/          (기준정보)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
├── billsreceivable/     (받을어음)
│   └── detail/          (받을어음)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
├── billspayable/        (지급어음)
│   └── detail/          (지급어음)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
├── epayment/            (전자결제)
│   └── issuance/        (발행)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
├── deposit/             (예적금)
│   └── detail/          (예적금)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
├── borrowing/           (차입금)
│   └── detail/          (차입금)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
├── settlement/          (자금결산)
│   └── slip/           (자금전표)
│       ├── controller/
│       ├── service/
│       ├── mapper/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       └── validator/
│
└── cashflow/            (자금수지)
    └── detail/          (자금수지)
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
├── fcm/
│   ├── gl/
│   │   ├── slip/
│   │   ├── settlement/
│   │   └── closing/
│   │
│   ├── ap/
│   │   ├── evidence/
│   │   ├── expense/
│   │   └── payment/
│   │
│   ├── ar/
│   │   ├── sales/
│   │   ├── receipt/
│   │   └── taxinvoice/
│   │
│   ├── fa/
│   │   ├── asset/
│   │   └── master/
│   │
│   └── md/
│       ├── partner/
│       ├── account/
│       └── other/
│
├── ma/
│   └── budget/
│       ├── master/
│       └── allocation/
│
├── po/
│   ├── purchase/
│   │   ├── requisition/
│   │   └── approval/
│   └── receipt/
│       └── detail/
│
├── hr/
│   └── management/
│       ├── organization/
│       └── basic/
│
└── tr/
    ├── master/
    │   └── detail/
    ├── billsreceivable/
    │   └── detail/
    ├── billspayable/
    │   └── detail/
    ├── epayment/
    │   └── issuance/
    ├── deposit/
    │   └── detail/
    ├── borrowing/
    │   └── detail/
    ├── settlement/
    │   └── slip/
    └── cashflow/
        └── detail/
```

---

## 4. REST API 경로 예시

### 4.1 총계정원장 (GL)
```
POST   /fcm/gl/slip                 전표 생성
GET    /fcm/gl/slip/{id}            전표 조회
PUT    /fcm/gl/slip/{id}            전표 수정
DELETE /fcm/gl/slip/{id}            전표 삭제

POST   /fcm/gl/settlement            결산 처리
GET    /fcm/gl/settlement            결산 내역 조회

POST   /fcm/gl/closing               월마감 처리
GET    /fcm/gl/closing               월마감 내역 조회
```

### 4.2 매입채무 (AP)
```
GET    /fcm/ap/evidence              증빙 조회
POST   /fcm/ap/evidence              증빙 등록
PUT    /fcm/ap/evidence/{id}         증빙 수정

GET    /fcm/ap/expense               지출결의 조회
POST   /fcm/ap/expense               지출결의 등록
POST   /fcm/ap/expense/{id}/approve 지출결의 승인

POST   /fcm/ap/payment               지급처리
GET    /fcm/ap/payment               지급 내역 조회
POST   /fcm/ap/payment/batch         지급 일괄처리
```

### 4.3 매출채권 (AR)
```
POST   /fcm/ar/sales                 매출처리
GET    /fcm/ar/sales                 매출 내역 조회
PUT    /fcm/ar/sales/{id}            매출 수정

POST   /fcm/ar/receipt               수금처리
GET    /fcm/ar/receipt               수금 내역 조회
POST   /fcm/ar/receipt/apply         수금 Apply

POST   /fcm/ar/taxinvoice            매출세금계산서 발행
GET    /fcm/ar/taxinvoice            매출세금계산서 조회
```

### 4.4 고정자산 (FA)
```
GET    /fcm/fa/asset                 고정자산 조회
POST   /fcm/fa/asset                 고정자산 등록
PUT    /fcm/fa/asset/{id}            고정자산 수정

GET    /fcm/fa/master                기준정보 조회
POST   /fcm/fa/master                기준정보 등록
PUT    /fcm/fa/master/{id}           기준정보 수정
```

### 4.5 기준정보 (MD)
```
GET    /fcm/md/partner               거래처 조회
POST   /fcm/md/partner               거래처 등록
PUT    /fcm/md/partner/{id}          거래처 수정

GET    /fcm/md/account               계정코드 조회
POST   /fcm/md/account               계정코드 등록
PUT    /fcm/md/account/{id}         계정코드 수정

GET    /fcm/md/other                 기타정보 조회
POST   /fcm/md/other                 기타정보 등록
```

### 4.6 관리회계 (MA)
```
GET    /ma/budget/master         예산 기준정보 조회
POST   /ma/budget/master         예산 기준정보 등록

GET    /ma/budget/allocation     예산배정 조회
POST   /ma/budget/allocation     예산배정 처리
PUT    /ma/budget/allocation/{id} 예산배정 수정
```

### 4.7 구매재고 (PO)
```
GET    /po/purchase/requisition  구매요청 조회
POST   /po/purchase/requisition  구매요청 생성

GET    /po/purchase/approval    구매결의 조회
POST   /po/purchase/approval    구매결의 승인

POST   /po/receipt/detail      구매입고 처리
GET    /po/receipt/detail      구매입고 내역 조회
```

### 4.8 인사급여 (HR)
```
GET    /hr/management/organization 조직 조회
POST   /hr/management/organization 조직 등록

GET    /hr/management/basic      인사기본 조회
POST   /hr/management/basic      인사기본 등록
```

### 4.9 자금관리 (TR)
```
GET    /tr/master/detail        기준정보 조회
POST   /tr/master/detail       기준정보 등록

GET    /tr/billsreceivable/detail 받을어음 조회
POST   /tr/billsreceivable/detail 받을어음 등록

GET    /tr/billspayable/detail 지급어음 조회
POST   /tr/billspayable/detail 지급어음 등록

POST   /tr/epayment/issuance    전자결제 발행
GET    /tr/epayment/issuance    전자결제 조회

GET    /tr/deposit/detail       예적금 조회
POST   /tr/deposit/detail       예적금 등록

GET    /tr/borrowing/detail     차입금 조회
POST   /tr/borrowing/detail     차입금 등록

POST   /tr/settlement/slip      자금전표 생성
GET    /tr/settlement/slip      자금전표 조회

GET    /tr/cashflow/detail      자금수지 조회
POST   /tr/cashflow/detail      자금수지 등록
```

---

## 5. 프로시저 → 패키지 매핑 가이드

### 5.1 매입채무 (AP - Accounts Payable)

#### AP_INV_APPROVE_PKG (매입전표 승인)
```
com.ocic.onerp.fcm.ap.evidence.approve
├── service/
│   └── ApInvApproveService.java
├── mapper/
│   └── ApInvApproveMapper.java
├── dto/
│   ├── request/
│   │   ├── CreateApInvSlipRequest.java
│   │   ├── CreateApInvSlipImportRequest.java
│   │   ├── UpdateApInvSlipRequest.java
│   │   └── DeleteApInvSlipRequest.java
│   └── response/
│       └── ApInvSlipResponse.java
└── validator/
    └── ApInvApproveValidator.java
```

**프로시저 매핑:**
- `P_CRT_AP_INV_SLIP` → `createApInvSlip()`
- `P_CRT_AP_INV_SLIP_IMPORT` → `createApInvSlipImport()`
- `P_UPT_AP_INV_SLIP` → `updateApInvSlip()`
- `P_DEL_AP_INV_SLIP` → `deleteApInvSlip()`

#### AP_INV_CANCEL_PKG (매입전표 취소)
```
com.ocic.onerp.fcm.ap.evidence.cancel
├── service/
│   └── ApInvCancelService.java
├── mapper/
│   └── ApInvCancelMapper.java
└── dto/
    ├── request/
    │   ├── CancelApInvRequest.java
    │   ├── CancelMatchRequest.java
    │   └── CheckStatusApInvRequest.java
    └── response/
        └── ApInvCancelResponse.java
```

**프로시저 매핑:**
- `P_CANCEL_AP_INV` → `cancelApInv()`
- `P_CANCEL_MATCH_APPLY` → `cancelMatchApply()`
- `P_CANCEL_MATCH_CN` → `cancelMatchCn()`
- `P_CANCEL_MATCH_EXPORT_EXP` → `cancelMatchExportExp()`
- `P_CANCEL_MATCH_OM_FREIGHT` → `cancelMatchOmFreight()`
- `P_CANCEL_MATCH_PO` → `cancelMatchPo()`
- `P_CANCEL_MATCH_PO_EXP` → `cancelMatchPoExp()`
- `P_CANCEL_MATCH_RC` → `cancelMatchRc()`
- `P_CANCEL_MATCH_USANCE_EXP` → `cancelMatchUsanceExp()`
- `P_CANCEL_MATCH_VAT` → `cancelMatchVat()`
- `P_CHK_STATUS_AP_INV` → `checkStatusApInv()`
- `P_GET_AP_INV` → `getApInv()`
- `P_INS_MINUS_AP_INV` → `insertMinusApInv()`
- `P_INS_MINUS_AP_INV_LINE` → `insertMinusApInvLine()`
- `P_INS_MINUS_AP_INV_VAT` → `insertMinusApInvVat()`
- `P_UPDATE_AP_INV` → `updateApInv()`

#### AP_INV_ELEC_TAX (매입전자세금계산서)
```
com.ocic.onerp.fcm.ap.evidence.electax
├── service/
│   └── ApInvElecTaxService.java
├── mapper/
│   └── ApInvElecTaxMapper.java
└── dto/
    ├── request/
    │   ├── CreateElecTaxRequest.java
    │   └── DeleteElecTaxRequest.java
    └── response/
        └── ElecTaxResponse.java
```

**프로시저 매핑:**
- `P_CRT` → `createElecTax()`
- `P_DEL` → `deleteElecTax()`

#### AP_INVOICE_INTERFACE_PKG (매입전표 인터페이스)
```
com.ocic.onerp.fcm.ap.evidence.interface
├── service/
│   └── ApInvoiceInterfaceService.java
├── mapper/
│   └── ApInvoiceInterfaceMapper.java
└── dto/
    ├── request/
    │   ├── ApInvoiceImportRequest.java
    │   ├── EmptyIfTableRequest.java
    │   ├── JrnlImportValidationRequest.java
    │   └── UpdateStatusRequest.java
    └── response/
        └── ApInvoiceInterfaceResponse.java
```

**프로시저 매핑:**
- `AP_INVOICE_IMPORT` → `apInvoiceImport()`
- `EMPTY_IF_TABLE` → `emptyIfTable()`
- `JRNL_IMPORT_VALIDATION` → `jrnlImportValidation()`
- `UPDATE_STATUS` → `updateStatus()`

#### AP_PAYMENT (매입지급)
```
com.ocic.onerp.fcm.ap.payment
├── service/
│   └── ApPaymentService.java
├── mapper/
│   └── ApPaymentMapper.java
└── dto/
    ├── request/
    │   ├── CreateBatchPayRequest.java
    │   ├── CreateNotePayableRequest.java
    │   ├── DeleteBatchPayTRequest.java
    │   ├── InvStatusRequest.java
    │   └── UpdateApInvRequest.java
    └── response/
        └── ApPaymentResponse.java
```

**프로시저 매핑:**
- `P_CRT_BATCH_PAY` → `createBatchPay()`
- `P_CRT_BATCH_PAY_T` → `createBatchPayT()`
- `P_CRT_NOTE_PAYABLE` → `createNotePayable()`
- `P_DEL_BATCH_PAY_T` → `deleteBatchPayT()`
- `P_INV_STATUS` → `getInvStatus()`
- `P_UPT_AP_INV` → `updateApInv()`

### 5.2 매출채권 (AR - Accounts Receivable)

#### AR_RECEIPTS (매출수금)
```
com.ocic.onerp.fcm.ar.receipt
├── service/
│   └── ArReceiptsService.java
├── mapper/
│   └── ArReceiptsMapper.java
└── dto/
    ├── request/
    │   ├── CopyReceiptsInvRequest.java
    │   ├── CreateApplySlipRequest.java
    │   ├── CreateAutoApplyRequest.java
    │   ├── CreateOnacctApplySlipRequest.java
    │   ├── CreateReceiptsSlipRequest.java
    │   ├── DeleteReceiptsSlipRequest.java
    │   └── UnapplyAdjRequest.java
    └── response/
        └── ArReceiptsResponse.java
```

**프로시저 매핑:**
- `P_COPY_RECEIPTS_INV` → `copyReceiptsInv()`
- `P_CRT_APPLY_SLIP` → `createApplySlip()`
- `P_CRT_AUTO_APPLY` → `createAutoApply()`
- `P_CRT_ONACCT_APPLY_SLIP` → `createOnacctApplySlip()`
- `P_CRT_RECEIPTS_SLIP` → `createReceiptsSlip()`
- `P_DEL_RECEIPTS_SLIP` → `deleteReceiptsSlip()`
- `P_UNAPPLY_ADJ` → `unapplyAdj()`

#### AR_SALES (매출)
```
com.ocic.onerp.fcm.ar.sales
├── service/
│   └── ArSalesService.java
├── mapper/
│   └── ArSalesMapper.java
└── dto/
    ├── request/
    │   ├── CopySalesInvRequest.java
    │   ├── CreditSalesInvRequest.java
    │   ├── CreateSalesInvRequest.java
    │   ├── CreateSalesSlipRequest.java
    │   ├── DeleteCreditSlipRequest.java
    │   ├── DeleteSalesInvRequest.java
    │   └── DeleteSalesSlipRequest.java
    └── response/
        └── ArSalesResponse.java
```

**프로시저 매핑:**
- `P_COPY_SALES_INV` → `copySalesInv()`
- `P_CREDIT_SALES_INV` → `creditSalesInv()`
- `P_CRT_SALES_INV` → `createSalesInv()`
- `P_CRT_SALES_SLIP` → `createSalesSlip()`
- `P_DEL_CREDIT_SLIP` → `deleteCreditSlip()`
- `P_DEL_SALES_INV` → `deleteSalesInv()`
- `P_DEL_SALES_SLIP` → `deleteSalesSlip()`

### 5.3 총계정원장 (GL - General Ledger)

#### GL_CALENDAR (총계정원장 달력)
```
com.ocic.onerp.fcm.gl.calendar
├── service/
│   └── GlCalendarService.java
├── mapper/
│   └── GlCalendarMapper.java
└── dto/
```

#### GL_INTERFACE_PKG (총계정원장 인터페이스)
```
com.ocic.onerp.fcm.gl.interface
├── service/
│   └── GlInterfaceService.java
├── mapper/
│   └── GlInterfaceMapper.java
└── dto/
```

#### P_ACCT_* (회계 관련 프로시저)
```
com.ocic.onerp.fcm.gl.accounting
├── service/
│   └── GlAccountingService.java
├── mapper/
│   └── GlAccountingMapper.java
└── dto/
```

**프로시저 매핑:**
- `P_ACCT_MTH_CLOSE_NEW` → `monthCloseNew()`
- `P_ACCT_MTH_SLG_GLG_NEW` → `monthSlgGlgNew()`
- `P_ACCT_MTH_SLG2` → `monthSlg2()`
- `P_ACCT_SUM_HIGH_GLG_NEW` → `sumHighGlgNew()`
- `P_ACCT_SUM_HIGH_SLG_NEW` → `sumHighSlgNew()`
- `P_ACCT_YEAR_MOVE_GLG` → `yearMoveGlg()`
- `P_ACCT_YEAR_MOVE_NEW` → `yearMoveNew()`
- `P_ACCT_ACVAT_AR` → `acvatAr()`
- `P_ACCT_ACVAT_AR_AMEND` → `acvatArAmend()`
- `P_ACCT_UNITAX_PKG` → `unitaxPkg()`

#### P_GL_ERV_PKG (총계정원장 ERV)
```
com.ocic.onerp.fcm.gl.erv
├── service/
│   └── GlErvService.java
├── mapper/
│   └── GlErvMapper.java
└── dto/
```

### 5.4 고정자산 (FA - Fixed Assets)

#### FA_TRANS (고정자산 전송)
```
com.ocic.onerp.fcm.fa.trans
├── service/
│   └── FaTransService.java
├── mapper/
│   └── FaTransMapper.java
└── dto/
```

#### CAC_BATCH_PKG_FOR_FA (고정자산 원가배치)
```
com.ocic.onerp.fcm.fa.costbatch
├── service/
│   └── FaCostBatchService.java
├── mapper/
│   └── FaCostBatchMapper.java
└── dto/
```

**프로시저 매핑:**
- `CAC_BATCH` → `cacBatch()`

#### FABA103E0_PKG (고정자산 인터페이스)
```
com.ocic.onerp.fcm.fa.interface
├── service/
│   └── FaInterfaceService.java
├── mapper/
│   └── FaInterfaceMapper.java
└── dto/
    ├── request/
    │   ├── CreateInterfaceRequest.java
    │   ├── DeleteInterfaceRequest.java
    │   └── UpdateSourceRequest.java
    └── response/
        └── FaInterfaceResponse.java
```

**프로시저 매핑:**
- `CRT_INTERFACE` → `createInterface()`
- `DEL_INTERFACE` → `deleteInterface()`
- `UPT_SRC` → `updateSource()`

### 5.5 관리회계 (MA - Management Accounting)

#### BUDGET (예산)
```
com.ocic.onerp.ma.budget.check
├── service/
│   └── BudgetCheckService.java
├── mapper/
│   └── BudgetCheckMapper.java
└── dto/
```

**프로시저 매핑:**
- `P_CHK_BG_AMT` → `checkBgAmt()`
- `P_CHK_BG_AMT_PB2` → `checkBgAmtPb2()`
- `P_START_CTL` → `startCtl()`

#### CACG_PKG, CACT_PKG (원가 관련)
```
com.ocic.onerp.ma.cost
├── cacg/
│   ├── service/
│   │   └── CacgService.java
│   ├── mapper/
│   │   └── CacgMapper.java
│   └── dto/
└── cact/
    ├── service/
    │   └── CactService.java
    ├── mapper/
    │   └── CactMapper.java
    └── dto/
```

### 5.6 자금관리 (TR - Treasury)

#### P_TR_REVERSE (자금 역분개)
```
com.ocic.onerp.tr.reverse
├── service/
│   └── TrReverseService.java
├── mapper/
│   └── TrReverseMapper.java
└── dto/
```

#### P_TREASURY_TRSLIP_PKG (자금 전표)
```
com.ocic.onerp.tr.slip
├── service/
│   └── TrSlipService.java
├── mapper/
│   └── TrSlipMapper.java
└── dto/
```

#### TR_INTERFACE_PKG (자금 인터페이스)
```
com.ocic.onerp.tr.interface
├── service/
│   └── TrInterfaceService.java
├── mapper/
│   └── TrInterfaceMapper.java
└── dto/
```

#### CTRV402E0_1 (차입금 스케줄 생성)
```
com.ocic.onerp.tr.borrowing.schedule
├── service/
│   └── TrBorrowingScheduleService.java
├── mapper/
│   └── TrBorrowingScheduleMapper.java
└── dto/
    ├── request/
    │   └── CreateBorrowingScheduleRequest.java
    └── response/
        └── BorrowingScheduleResponse.java
```

**프로시저 매핑:**
- `CTRV402E0_1` → `createBorrowingSchedule()`

### 5.7 공통/기타

#### P_ACCRD_APPROVE (승인 관련)
```
com.ocic.onerp.fcm.common.approval
├── service/
│   └── ApprovalService.java
├── mapper/
│   └── ApprovalMapper.java
└── dto/
```

**프로시저 매핑:**
- `P_ACCRD_APPROVE` → `approve()`
- `P_ACCRD_APPROVE_DEL` → `approveDelete()`
- `P_ACCRD_CAL_TAX` → `calculateTax()`

#### P_ONERP_APPROVAL_PKG (ONERP 승인)
```
com.ocic.onerp.fcm.common.onerp.approval
├── service/
│   └── OnerpApprovalService.java
├── mapper/
│   └── OnerpApprovalMapper.java
└── dto/
```

#### P_ONERP_SENDMAIL_PKG (메일 발송)
```
com.ocic.onerp.fcm.common.onerp.mail
├── service/
│   └── OnerpMailService.java
├── mapper/
│   └── OnerpMailMapper.java
└── dto/
```

#### P_INSA_SUNLUN (인사 관련)
```
com.ocic.onerp.hr.sunlun
├── service/
│   └── HrSunlunService.java
├── mapper/
│   └── HrSunlunMapper.java
└── dto/
```

#### P_CRT_MTGTAG (관리 태그 생성)
```
com.ocic.onerp.fcm.common.mtgtag
├── service/
│   └── MtgTagService.java
├── mapper/
│   └── MtgTagMapper.java
└── dto/
```

---

## 6. 명명 규칙 및 변환 가이드

### 6.1 명명 규칙

#### Service 클래스
- 패턴: `{PackageName}Service.java`
- 위치: `service/` 하위 (인터페이스/구현체 분리 없음)
- 예: `ApInvApproveService.java`, `ArReceiptsService.java`
- 어노테이션: `@Service`, `@RequiredArgsConstructor` 사용
- 구조: backend-project의 기존 Service 구조와 동일 (단일 클래스로 구현)

#### Mapper 인터페이스
- 패턴: `{PackageName}Mapper.java`
- 예: `ApInvApproveMapper.java`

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
- 예: `ApInvApproveValidator.java`, `ArReceiptsValidator.java`
- 용도: 복잡한 비즈니스 검증 로직 처리
- 어노테이션: `@Component` 또는 `@Service` 사용
- 구조: Jakarta Bean Validation(`@Valid`, `@NotBlank` 등)과 함께 사용하거나, 커스텀 검증 로직 구현

### 6.2 변환 가이드

#### 1단계: 프로시저 분석
- 프로시저명에서 기능 파악
- 입력/출력 파라미터 분석
- 비즈니스 로직 파악

#### 2단계: 패키지 결정
- 프로시저 패키지명을 기반으로 도메인 결정
- 기능에 따라 하위 패키지 결정
- 3Depth까지의 구조 유지
- 도메인 분리 고려 (ma, po, hr, tr은 독립 도메인)

#### 3단계: Service 설계
- 프로시저 → Service 메서드 매핑
- Service 클래스는 단일 클래스로 구현 (인터페이스/구현체 분리 없음)
- `@Service`, `@RequiredArgsConstructor` 어노테이션 사용
- 트랜잭션 경계 결정 (`@Transactional`)
- 예외 처리 설계

#### 4단계: Mapper 설계
- 프로시저 내부 SQL → Mapper XML
- 동적 SQL 처리
- 결과 매핑 설계

#### 5단계: DTO 설계
- 프로시저 파라미터 → Request DTO
- 프로시저 결과 → Response DTO
- Jakarta Bean Validation 어노테이션 추가 (`@NotBlank`, `@NotNull`, `@Size` 등)

#### 6단계: Validator 설계 (필요시)
- 복잡한 비즈니스 검증 로직 → Validator 클래스
- 커스텀 검증 규칙 구현
- Validator는 Service에서 호출하여 사용

### 6.3 주의사항

1. **프로시저명 변환**
   - PL/SQL 프로시저명은 대문자와 언더스코어 사용
   - Java 메서드명은 camelCase 사용
   - 예: `P_CRT_AP_INV_SLIP` → `createApInvSlip()`

2. **패키지명 변환**
   - PL/SQL 패키지명은 대문자와 언더스코어 사용
   - Java 패키지명은 소문자 사용
   - 예: `AP_INV_APPROVE_PKG` → `ap.evidence.approve`
   - 도메인 분리: `MA_*` → `com.ocic.onerp.ma.*`, `TR_*` → `com.ocic.onerp.tr.*`

3. **INOUT 파라미터 처리**
   - PL/SQL의 INOUT 파라미터는 Java에서 배열이나 래퍼 클래스로 처리
   - 예: `Long[] result` 또는 `AtomicReference<Long>`

4. **트랜잭션 관리**
   - 프로시저 내부의 트랜잭션은 `@Transactional`로 관리
   - 여러 프로시저 호출 시 트랜잭션 전파 고려

5. **예외 처리**
   - PL/SQL 예외는 Java 예외로 변환
   - 비즈니스 예외와 시스템 예외 구분

6. **검증 로직 분리**
   - 단순 필드 검증: Jakarta Bean Validation 어노테이션 사용 (`@NotBlank`, `@NotNull` 등)
   - 복잡한 비즈니스 검증: Validator 클래스로 분리
   - Validator는 Service에서 호출하여 사용

### 6.4 표준 Service 클래스 구조 예시

backend-project의 기존 구조를 따르는 Service 클래스 예시:

```java
package com.ocic.onerp.fcm.ap.evidence.approve.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.ocic.onerp.fcm.ap.evidence.approve.mapper.ApInvApproveMapper;
import com.ocic.onerp.fcm.ap.evidence.approve.validator.ApInvApproveValidator;
import com.ocic.onerp.fcm.ap.evidence.approve.dto.request.CreateApInvSlipRequest;
import com.ocic.onerp.fcm.ap.evidence.approve.dto.response.ApInvSlipResponse;

@Slf4j
@Service
@RequiredArgsConstructor
public class ApInvApproveService {

    private final ApInvApproveMapper apInvApproveMapper;
    private final ApInvApproveValidator apInvApproveValidator;

    @Transactional
    public ApInvSlipResponse createApInvSlip(CreateApInvSlipRequest request) {
        // Validator를 통한 비즈니스 검증
        apInvApproveValidator.validateCreateRequest(request);
        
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
- `@Transactional`: 트랜잭션 관리 (필요시)
- 인터페이스 없이 단일 클래스로 구현
- Validator를 통한 비즈니스 검증 로직 분리

### 6.5 표준 Validator 클래스 구조 예시

복잡한 비즈니스 검증 로직을 처리하는 Validator 클래스 예시:

```java
package com.ocic.onerp.fcm.ap.evidence.approve.validator;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.ocic.onerp.fcm.ap.evidence.approve.dto.request.CreateApInvSlipRequest;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.exception.ErrorCode;

@Slf4j
@Component
@RequiredArgsConstructor
public class ApInvApproveValidator {

    public void validateCreateRequest(CreateApInvSlipRequest request) {
        // 복잡한 비즈니스 검증 로직
        if (request.getInvoiceNo() == null || request.getInvoiceNo().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Invoice number is required");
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

## 7. 주요 변경 사항 (기존 구조 대비)

### 7.1 개선된 부분
1. **메뉴 구조와 정확히 일치**: 제공된 메뉴 구조도와 1:1 매핑
2. **고정자산 기준정보 추가**: `fa.master` 패키지 추가
3. **구매재고 구조 명확화**: `po.purchase`와 `po.receipt`로 구분
4. **자금관리 구조 상세화**: 모든 하위 메뉴 반영
5. **도메인 분리**: 관리회계, 구매재고, 인사급여, 자금관리를 fcm 패키지 상위로 분리
   - `com.ocic.onerp.fcm.ma` → `com.ocic.onerp.ma`
   - `com.ocic.onerp.fcm.po` → `com.ocic.onerp.po`
   - `com.ocic.onerp.fcm.hr` → `com.ocic.onerp.hr`
   - `com.ocic.onerp.fcm.tr` → `com.ocic.onerp.tr`
6. **패키지 이름 중복 해결**: 의미 있는 3Depth 이름으로 변경하여 중복 제거
   - `tr.master.master` → `tr.master.detail` (기준정보)
   - `tr.billsreceivable.billsreceivable` → `tr.billsreceivable.detail` (받을어음)
   - `tr.billspayable.billspayable` → `tr.billspayable.detail` (지급어음)
   - `tr.deposit.deposit` → `tr.deposit.detail` (예적금)
   - `tr.borrowing.borrowing` → `tr.borrowing.detail` (차입금)
   - `tr.cashflow.cashflow` → `tr.cashflow.detail` (자금수지)
   - `po.receipt.receipt` → `po.receipt.detail` (구매입고)
7. **클래스명 복원**: 프로시저 매핑 가이드에 클래스명이 모두 포함되어 구현 가이드로 활용 가능
8. **REST API 경로 도메인별 분리**: 도메인 분리에 맞춰 REST API 경로도 분리
   - 재무회계: `/fcm/{domain}/{function}` 유지
   - 관리회계: `/fcm/ma/...` → `/ma/...`
   - 구매재고: `/fcm/po/...` → `/po/...`
   - 인사급여: `/fcm/hr/...` → `/hr/...`
   - 자금관리: `/fcm/tr/...` → `/tr/...`
9. **Validator 패키지 추가**: 복잡한 비즈니스 검증 로직을 처리하기 위한 Validator 패키지 추가
   - 각 도메인별 패키지에 `validator/` 폴더 추가
   - Jakarta Bean Validation으로 처리하기 어려운 복잡한 검증 로직 처리
   - Service에서 Validator를 주입받아 사용

### 7.2 유지된 부분
1. **도메인 약어**: gl, ap, ar, fa, md, ma, po, hr, tr 유지
2. **레이어 구조**: controller/service/mapper/dto/validator 일관성 유지
3. **명명 규칙**: 기존 명명 규칙 준수
4. **재무회계 도메인**: fcm 패키지 하위에 유지 (gl, ap, ar, fa, md)

---

## 8. 패키지 구조 요약

### 8.1 3Depth 구조 매핑
- **1Depth (최상위)**: `com.ocic.onerp.{도메인}` (예: `fcm`, `ma`, `po`, `hr`, `tr`)
- **2Depth (중간)**: `com.ocic.onerp.{도메인}.{메뉴그룹}` (예: `fcm.gl`, `fcm.ap`, `ma.budget`, `po.purchase`)
- **3Depth (최종)**: `com.ocic.onerp.{도메인}.{메뉴그룹}.{세부메뉴}` (예: `fcm.gl.slip`, `po.purchase.requisition`, `tr.epayment.issuance`, `tr.master.detail`, `tr.billsreceivable.detail`)

**중복 패키지명 해결 원칙:**
- 메뉴 구조에서 동일한 이름이 반복되는 경우, 의미 있는 3Depth 이름으로 변경
- 모든 중복 패키지명은 `detail`로 통일하여 일관성 유지
- 예: `tr.master.master` → `tr.master.detail` (기준정보)
- 예: `tr.billsreceivable.billsreceivable` → `tr.billsreceivable.detail` (받을어음)
- 예: `po.receipt.receipt` → `po.receipt.detail` (구매입고)

### 8.2 도메인별 패키지
**재무회계 (FCM)**:
- `com.ocic.onerp.fcm.gl` - 총계정원장
- `com.ocic.onerp.fcm.ap` - 매입채무
- `com.ocic.onerp.fcm.ar` - 매출채권
- `com.ocic.onerp.fcm.fa` - 고정자산
- `com.ocic.onerp.fcm.md` - 기준정보

**기타 도메인**:
- `com.ocic.onerp.ma` - 관리회계
- `com.ocic.onerp.po` - 구매재고
- `com.ocic.onerp.hr` - 인사급여
- `com.ocic.onerp.tr` - 자금관리

### 8.3 주요 특징
1. **메뉴 구조 기반**: 제공된 메뉴 구조도에 정확히 맞춰 설계
2. **약어 사용**: 첫 번째 패키지명은 업계 표준 약어 사용
3. **의미있는 하위 패키지**: 실제 메뉴 기능명을 패키지명으로 사용
4. **확장 용이성**: 각 도메인 내에서 기능 추가가 쉬움
5. **표준 레이어**: Controller, Service, Mapper, DTO, Validator로 일관된 구조
6. **메뉴 매핑**: 패키지 구조가 실제 ERP 메뉴 구조와 1:1 매핑
7. **도메인 분리**: 재무회계(fcm)와 기타 도메인(ma, po, hr, tr)을 명확히 분리
8. **확장성**: 향후 마이크로서비스 분리 시 유리한 구조
9. **명확한 패키지명**: 중복된 패키지명을 의미 있는 이름으로 변경하여 가독성 향상
10. **검증 로직 분리**: Validator 패키지를 통한 비즈니스 검증 로직 분리

---

## 9. 애플리케이션 설정

### 9.1 FcmServiceApplication 설정

관리회계, 구매재고, 인사급여, 자금관리를 fcm 패키지 상위로 분리했으므로, 애플리케이션 설정을 다음과 같이 변경해야 합니다:

```java
@SpringBootApplication(scanBasePackages = {
    "com.ocic.onerp.fcm",  // 재무회계
    "com.ocic.onerp.ma",   // 관리회계
    "com.ocic.onerp.po",   // 구매재고
    "com.ocic.onerp.hr",   // 인사급여
    "com.ocic.onerp.tr",   // 자금관리
    "com.ocic.onerp.common"
})
@MapperScan(basePackages = {
    "com.ocic.onerp.fcm",
    "com.ocic.onerp.ma",
    "com.ocic.onerp.po",
    "com.ocic.onerp.hr",
    "com.ocic.onerp.tr",
    "com.ocic.onerp.common.message.mapper",
    "com.ocic.onerp.common.security.mapper"
})
```

---

## 10. 참고사항

- **재무회계 패키지**: `com.ocic.onerp.fcm.*` 하위에 위치 (gl, ap, ar, fa, md)
- **기타 도메인 패키지**: `com.ocic.onerp.{domain}.*` 하위에 위치 (ma, po, hr, tr)
- 각 도메인은 독립적으로 개발 가능
- **REST API 경로 정책**: 도메인별로 분리된 경로 사용
  - 재무회계 (FCM): `/fcm/{domain}/{function}` (예: `/fcm/gl/slip`)
  - 관리회계 (MA): `/ma/{function}` (예: `/ma/budget/master`)
  - 구매재고 (PO): `/po/{function}` (예: `/po/purchase/requisition`)
  - 인사급여 (HR): `/hr/{function}` (예: `/hr/management/organization`)
  - 자금관리 (TR): `/tr/{function}` (예: `/tr/master/detail`)
- Mapper XML은 패키지 구조와 동일한 경로에 위치
- 3Depth까지의 구조로 세분화하여 관리
- 프로시저 변환 시 기존 패키지 구조를 준수하여 일관성 유지
- 도메인별 명확한 분리로 향후 마이크로서비스 분리 시 유리


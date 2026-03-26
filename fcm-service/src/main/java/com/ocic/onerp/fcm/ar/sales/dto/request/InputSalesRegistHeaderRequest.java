/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistHeaderRequest.java (fcm-service)
 * 설명        : 입력매출 등록 헤더 요청 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 등록 헤더 요청")
public class InputSalesRegistHeaderRequest {

    @Schema(description = "매출 마스터 ID")
    private Long slsMstId;

    @Schema(description = "매출 전 마스터 ID")
    private Long slsMstPreId;

    @Schema(description = "법인코드")
    private String officeId;

    @NotBlank(message = "사업장은 필수입니다")
    @Schema(description = "사업장 ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private String orgId;

    @Schema(description = "매출번호")
    private String salesNo;

    @NotBlank(message = "매출일자는 필수입니다")
    @Schema(description = "매출일자 (YYYYMMDD)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String salesDate;

    @Schema(description = "Source (Manual/Interface)")
    private String salesType;

    @NotBlank(message = "Invoice Type은 필수입니다")
    @Schema(description = "Invoice Type (Invoice/Credit)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String invoiceType;

    @NotBlank(message = "매출처는 필수입니다")
    @Schema(description = "매출처 코드", requiredMode = Schema.RequiredMode.REQUIRED)
    private String custno;

    @Schema(description = "매출처명")
    private String custname;

    @Schema(description = "매출처 사업자등록번호")
    private String regtno;

    @NotBlank(message = "Bill To는 필수입니다")
    @Schema(description = "Bill To 코드", requiredMode = Schema.RequiredMode.REQUIRED)
    private String billCustno;

    @Schema(description = "Bill To명")
    private String billCustname;

    @Schema(description = "Bill To 대표자명")
    private String billPname;

    @Schema(description = "Bill To 사업자등록번호")
    private String billRegtno;

    @Schema(description = "Bill To 종사업장번호")
    private String billBinNo;

    @Schema(description = "Pay 코드")
    private String payCustno;

    @Schema(description = "Pay명")
    private String payCustname;

    @Schema(description = "Pay 사업자등록번호")
    private String payRegtno;

    @Schema(description = "배송처 코드")
    private String shipCustno;

    @Schema(description = "배송처 ID")
    private String shipId;

    @Schema(description = "배송처 주소")
    private String shipAddr;

    @NotBlank(message = "영업사원은 필수입니다")
    @Schema(description = "영업사원 코드", requiredMode = Schema.RequiredMode.REQUIRED)
    private String salesPerson;

    @Schema(description = "영업사원명")
    private String salesPersonName;

    @NotBlank(message = "귀속부서는 필수입니다")
    @Schema(description = "귀속부서 코드", requiredMode = Schema.RequiredMode.REQUIRED)
    private String salesDept;

    @Schema(description = "귀속부서명")
    private String salesDeptName;

    @Schema(description = "영업사원 부서 코드")
    private String userDept;

    @Schema(description = "영업사원 부서명")
    private String userDeptName;

    @NotBlank(message = "통화는 필수입니다")
    @Schema(description = "통화", requiredMode = Schema.RequiredMode.REQUIRED)
    private String curr;

    @Schema(description = "환율구분")
    private String exRateType;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "매출금액 (통화)")
    private BigDecimal revenueAmt;

    @Schema(description = "부가세액 (통화)")
    private BigDecimal vatAmt;

    @Schema(description = "채권금액 (통화)")
    private BigDecimal receivableAmt;

    @Schema(description = "매출금액 (원화)")
    private BigDecimal revenueAmtKr;

    @Schema(description = "부가세액 (원화)")
    private BigDecimal vatAmtKr;

    @Schema(description = "채권금액 (원화)")
    private BigDecimal receivableAmtKr;

    @Schema(description = "수금금액 (통화)")
    private BigDecimal receiptAmt;

    @Schema(description = "수금금액 (원화)")
    private BigDecimal receiptAmtKr;

    @Schema(description = "잔액 (통화)")
    private BigDecimal janAmt;

    @Schema(description = "잔액 (원화)")
    private BigDecimal janKrAmt;

    @Schema(description = "오더타입")
    private String ordType;

    @Schema(description = "오더타입명")
    private String ordTypeNme;

    @Schema(description = "오더종류")
    private String ordKind;

    @Schema(description = "오더종류명")
    private String ordKindNme;

    @NotBlank(message = "결제조건은 필수입니다")
    @Schema(description = "결제조건", requiredMode = Schema.RequiredMode.REQUIRED)
    private String paymentTerms;

    @NotBlank(message = "수금예정일은 필수입니다")
    @Schema(description = "수금예정일 (YYYYMMDD)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String dueDate;

    @Schema(description = "분할여부")
    private String splitYn;

    @Schema(description = "회계전표 ID")
    private Long accSlpId;

    @Schema(description = "부가세코드")
    private String vatCode;

    @NotBlank(message = "회계일자는 필수입니다")
    @Schema(description = "회계일자 (YYYYMMDD)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String glDate;

    @Schema(description = "회계전표번호")
    private String glSlipNo;

    @Schema(description = "전기여부")
    private String postYn;

    @Schema(description = "세금계산서 번호")
    private String vatNumber;

    @Schema(description = "세금계산서 발행여부")
    private String taxTransYn;

    @NotBlank(message = "매출유형은 필수입니다")
    @Schema(description = "매출유형 (거래유형)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String transType;

    @Schema(description = "매출유형명")
    private String transName;

    @Schema(description = "매출유형명2")
    private String transName2;

    @Schema(description = "매출계정코드")
    private String transAccCode;

    @Schema(description = "매출계정명")
    private String transAccName;

    @NotBlank(message = "채권계정은 필수입니다")
    @Schema(description = "채권계정코드", requiredMode = Schema.RequiredMode.REQUIRED)
    private String recAccCode;

    @Schema(description = "채권계정명")
    private String recAccName;

    @Schema(description = "부가세율")
    private BigDecimal vatRate;

    @Schema(description = "부가세 계정코드")
    private String vatAcctCode;

    @Schema(description = "부가세 계정명")
    private String vatAcctName;

    @NotBlank(message = "종사업장은 필수입니다")
    @Schema(description = "종사업장 ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private String disposalOrgId;

    @Schema(description = "채널")
    private String channel;

    @Schema(description = "채널1")
    private String channel1;

    @Schema(description = "채널2")
    private String channel2;

    @Schema(description = "채널3")
    private String channel3;

    @Schema(description = "국가명")
    private String countryName;

    @Schema(description = "자산코드")
    private String assetCode;

    @Schema(description = "자산코드명")
    private String assetName;

    @Schema(description = "품목구분")
    private String itemKindCode;

    @Schema(description = "적요")
    @NotBlank(message = "적요는 필수입니다")
    private String description;

    @Schema(description = "선적일 (YYYYMMDD)")
    private String shipDate;

    @Schema(description = "예비1 (청구/영수)")
    private String attribute1;

    @Schema(description = "예비2 (계약번호)")
    private String attribute2;

    @Schema(description = "예비3 (수출번호)")
    private String attribute3;

    @Schema(description = "예비4")
    private String attribute4;

    @Schema(description = "예비5")
    private String attribute5;

    @Schema(description = "예비6 (면장번호)")
    private String attribute6;

    @Schema(description = "예비7")
    private String attribute7;

    @Schema(description = "예비8")
    private String attribute8;

    @Schema(description = "예비9")
    private String attribute9;

    @Schema(description = "예비10")
    private String attribute10;

    @Schema(description = "오더번호")
    private String ordNo;

    @Schema(description = "오더순번")
    private String ordSeq;

    @Schema(description = "구분")
    private String dvs;

    @Schema(description = "관련 값 (REL_VALUE)")
    private String relValue;

    @Schema(description = "헤지 여부 (HEDGE_YN)")
    private String hedgeYn;

    @Schema(description = "사용자 ID (USER_ID)")
    private String userId;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "완료여부")
    private String complete;

    @Schema(description = "전자결재 문서 ID")
    private String docId;

    @Schema(description = "EAT KEY")
    private String eatKey;

    @Schema(description = "결재상태 (1:미상신,2:결재중,3:완료,4:반려)")
    private String appStatus;

    @Schema(description = "결재상태명")
    private String appStatusName;

    @Schema(description = "재무상품그룹옵션")
    private String finGdsGrpOpt;

    @Schema(description = "평가")
    private String exEvalu;

    @Schema(description = "잔액")
    private String balance;

    @Schema(description = "통화 소수점")
    private Integer eCurrDeci;

    @Schema(description = "통화 포맷")
    private String eCurrFormat;

    @Schema(description = "기준통화")
    private String gCurr;

    @Schema(description = "기준통화 소수점")
    private Integer gCurrDeci;

    @Schema(description = "기준통화 포맷")
    private String gCurrFormat;

    @Schema(description = "행 상태 (C:생성, U:수정, D:삭제)")
    private String rowStatus;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "수정자")
    private String lastUpdatedBy;

    @Schema(description = "수정자명")
    private String lastUpdatedByName;

    @Schema(description = "수정자부서명")
    private String lastUpdatedByDeptName;

    @Schema(description = "수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "터미널 ID")
    private String terminalId;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmListResponse.java (fcm-service)
 * 설명        : 매출 확정 리스트 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "매출 확정 리스트 조회 응답")
public class SalesConfirmListResponse {

    @Schema(description = "매출 마스터 ID")
    private Long slsMstId;
    
    @Schema(description = "매출 마스터 Pre ID")
    private Long slsMstPreId;
    
    @Schema(description = "법인코드")
    private String officeId;
    
    @Schema(description = "사업장 코드")
    private String orgId;
    
    @Schema(description = "매출번호")
    private String salesNo;
    
    @Schema(description = "매출 타입")
    private String salesType;
    
    @Schema(description = "매출 타입명")
    private String salesTypeName;
    
    @Schema(description = "Invoice Type")
    private String invoiceType;
    
    @Schema(description = "매출일자 (YYYYMMDD)")
    private String salesDate;
    
    @Schema(description = "회계일자 (YYYYMMDD)")
    private String glDate;
    
    @Schema(description = "거래처 코드")
    private String custno;
    
    @Schema(description = "거래처명")
    private String custname;
    
    @Schema(description = "대표자명")
    private String pname;
    
    @Schema(description = "사업자번호")
    private String regtno;
    
    @Schema(description = "세금계산서 발행처 코드")
    private String billCustno;
    
    @Schema(description = "세금계산서 발행처명")
    private String billCustname;
    
    @Schema(description = "세금계산서 발행처 대표자명")
    private String billPname;
    
    @Schema(description = "세금계산서 발행처 사업자번호")
    private String billRegtno;
    
    @Schema(description = "세금계산서 발행처 사업자번호 (BIN)")
    private String billBinNo;
    
    @Schema(description = "지급처 코드")
    private String payCustno;
    
    @Schema(description = "지급처명")
    private String payCustname;
    
    @Schema(description = "지급처 사업자번호")
    private String payRegtno;
    
    @Schema(description = "확정 여부")
    private String complete;
    
    @Schema(description = "영업사원")
    private String salesPerson;
    
    @Schema(description = "통화")
    private String curr;
    
    @Schema(description = "환율 타입")
    private String exRateType;
    
    @Schema(description = "환율")
    private BigDecimal exRate;
    
    @Schema(description = "공급가액")
    private BigDecimal revenueAmt;
    
    @Schema(description = "부가세액")
    private BigDecimal vatAmt;
    
    @Schema(description = "매출채권액")
    private BigDecimal receivableAmt;
    
    @Schema(description = "공급가액 (원화)")
    private BigDecimal revenueAmtKr;
    
    @Schema(description = "부가세액 (원화)")
    private BigDecimal vatAmtKr;
    
    @Schema(description = "매출채권액 (원화)")
    private BigDecimal receivableAmtKr;
    
    @Schema(description = "주문 유형")
    private String ordType;
    
    @Schema(description = "주문 유형명")
    private String ordTypeNme;
    
    @Schema(description = "주문 구분")
    private String ordKind;
    
    @Schema(description = "주문 구분명")
    private String ordKindNme;
    
    @Schema(description = "결제조건")
    private String paymentTerms;
    
    @Schema(description = "분할 여부")
    private String splitYn;
    
    @Schema(description = "전표 헤더 ID")
    private Long accSlpId;
    
    @Schema(description = "부가세 코드")
    private String vatCode;
    
    @Schema(description = "부가세명")
    private String vatName;
    
    @Schema(description = "수금액")
    private BigDecimal receiptAmt;
    
    @Schema(description = "수금액 (원화)")
    private BigDecimal receiptAmtKr;
    
    @Schema(description = "미수액")
    private BigDecimal remainAmt;
    
    @Schema(description = "미수액 (원화)")
    private BigDecimal remainAmtKr;
    
    @Schema(description = "수금예정일")
    private String dueDate;
    
    @Schema(description = "배송처 코드")
    private String shipCustno;
    
    @Schema(description = "배송처명")
    private String shipCustname;
    
    @Schema(description = "전표번호")
    private String glSlipNo;
    
    @Schema(description = "전기 여부")
    private String postedYn;
    
    @Schema(description = "적요")
    private String description;
    
    @Schema(description = "부가세 번호")
    private Long vatNumber;
    
    @Schema(description = "채권 계정 코드")
    private String recAccCde;
    
    @Schema(description = "채권 계정명")
    private String recAccNme;
    
    @Schema(description = "속성1")
    private String attribute1;
    
    @Schema(description = "속성2")
    private String attribute2;
    
    @Schema(description = "속성3")
    private String attribute3;
    
    @Schema(description = "속성6")
    private String attribute6;
    
    @Schema(description = "속성7")
    private String attribute7;
    
    @Schema(description = "채널1")
    private String channel1;
    
    @Schema(description = "채널2")
    private String channel2;
    
    @Schema(description = "채널3")
    private String channel3;
    
    @Schema(description = "채널1명")
    private String channel1Nme;
    
    @Schema(description = "채널2명")
    private String channel2Nme;
    
    @Schema(description = "채널3명")
    private String channel3Nme;
    
    @Schema(description = "종사업장 거래처 코드")
    private String parCustno;
    
    @Schema(description = "종사업장 거래처명")
    private String parCustname;
    
    @Schema(description = "매출부서")
    private String salesDept;
    
    @Schema(description = "매출부서명")
    private String salesDeptName;
    
    @Schema(description = "세금계산서 사업장")
    private String disposalOrgId;
    
    @Schema(description = "주문번호")
    private String ordNo;
    
    @Schema(description = "거래 유형")
    private String transType;
    
    @Schema(description = "거래 유형명")
    private String typeName;
    
    @Schema(description = "거래처 설명")
    private String custDesc;
    
    @Schema(description = "수정 가능 여부")
    private String possibleEditYn;
    
    @Schema(description = "외화 포맷")
    private String eCurrFormat;
    
    @Schema(description = "외화 소수점")
    private Integer eCurrDeci;
    
    @Schema(description = "기준통화")
    private String gCurr;
    
    @Schema(description = "기준통화 소수점")
    private Integer gCurrDeci;
    
    @Schema(description = "기준통화 포맷")
    private String gCurrFormat;
    
    @Schema(description = "선택 체크")
    private String selChk;
    
    @Schema(description = "문서 ID")
    private Long docId;
}

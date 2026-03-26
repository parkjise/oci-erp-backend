/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SelngInqireListResponse.java (fcm-service)
 * 설명        : 매출내역 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.15 : 고은서 (최초 작성)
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
@Schema(description = "매출내역 조회 응답 DTO")
public class SelngInqireListResponse {

    @Schema(description = "매출번호")
    private String slsMstId;

    @Schema(description = "조직명")
    private String orgNme;

    @Schema(description = "매출번호")
    private String salesNo;
    
    @Schema(description = "매출구분")
    private String salesType;

    @Schema(description = "Invoice Type")
    private String invoiceType;

    @Schema(description = "매출일자")
    private String salesDate;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "거래처 코드")
    private String custno;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "사업자 번호")
    private String regtno;

    @Schema(description = "세금계산서 발행처 코드")
    private String billCustno;

    @Schema(description = "세금계산서 발행처명")
    private String billCustname;

    @Schema(description = "세금계산서 발행처 사업자 번호")
    private String billRegtno;

    @Schema(description = "지급처 코드")
    private String payCustno;

    @Schema(description = "지급처명")
    private String payCustname;

    @Schema(description = "이관 여부")
    private String complete;

    @Schema(description = "영업 사원")
    private String salesPerson;

    @Schema(description = "화폐단위")
    private String curr;

    @Schema(description = "환율 타입")
    private String exchgType;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    @Schema(description = "공급가액")
    private BigDecimal revenueAmt;

    @Schema(description = "부가세액")
    private BigDecimal vatAmt;

    @Schema(description = "매출채권액")
    private BigDecimal receivableAmt;

    @Schema(description = "공급가액 (원화)")
    private BigDecimal revenueAmtKrw;

    @Schema(description = "부가세액 (원화)")
    private BigDecimal vatAmtKrw;

    @Schema(description = "채권액 (원화)")
    private BigDecimal receivableAmtKrw;

    @Schema(description = "주문 유형")
    private String ordType;

    @Schema(description = "분할 여부")
    private String splitYn;

    @Schema(description = "부가세명")
    private String vatName;

    @Schema(description = "수금액")
    private BigDecimal receiptAmt;

    @Schema(description = "미수액")
    private BigDecimal remainAmt;

    @Schema(description = "수금예정일자")
    private String dueDate;

    @Schema(description = "배송처명")
    private String shipCustname;

    @Schema(description = "전표번호")
    private String glSlipNo;

    @Schema(description = "비고")
    private String description;

    @Schema(description = "부가세 번호")
    private String vatNumber;

    @Schema(description = "채권계정명")
    private String recAccNme;

    @Schema(description = "계약번호")
    private String attribute2;

    @Schema(description = "수출면장번호")
    private String attribute6;

    @Schema(description = "선적일")
    private String attribute7;

    @Schema(description = "채널1명")
    private String channel1Nme;

    @Schema(description = "채널2명")
    private String channel2Nme;

    @Schema(description = "채널3명")
    private String channel3Nme;

    @Schema(description = "지역1명")
    private String terr1Nme;

    @Schema(description = "지역2명")
    private String terr2Nme;

    @Schema(description = "지역3명")
    private String terr3Nme;

    @Schema(description = "지역4명")
    private String terr4Nme;

    @Schema(description = "종사업장 코드")
    private String parCustno;

    @Schema(description = "종사업장명")
    private String parCustname;

    @Schema(description = "매출부서 코드")
    private String salesDept;

    @Schema(description = "매출부서명")
    private String salesDeptName;

    @Schema(description = "세금계산서 사업장")
    private String disposalOrgNm;

    @Schema(description = "매출년월")
    private String salesYm;

    @Schema(description = "주문번호")
    private String ordNo;

    @Schema(description = "국가명")
    private String countryNme;

    @Schema(description = "전자결재 문서ID")
    private String docId;

    @Schema(description = "전자결재 상태")
    private String cdStatus;

    @Schema(description = "전자결재 상태명")
    private String appStatusName;

    @Schema(description = "전기 여부")
    private String postYn;

    @Schema(description = "매출 유형")
    private String transName;
}

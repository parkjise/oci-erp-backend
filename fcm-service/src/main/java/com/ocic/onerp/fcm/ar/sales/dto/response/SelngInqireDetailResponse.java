/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SelngInqireDetailResponse.java (fcm-service)
 * 설명        : 매출내역 상세 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.15 : 고은서 (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@Schema(description = "매출내역 상세 조회 응답 DTO")
public class SelngInqireDetailResponse {

    @Schema(description = "매출상세 ID")
    private Long slsDtlId;

    @Schema(description = "매출마스터 ID")
    private Long slsMstId;

    @Schema(description = "품목코드")
    private String matcode;

    @Schema(description = "부모 품목코드")
    private String pMatcode;

    @Schema(description = "품목명")
    private String matName;

    @Schema(description = "단위")
    private String itemUnit;

    @Schema(description = "수량")
    private BigDecimal itemQty;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "환율 타입")
    private String exRateType;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "단가")
    private BigDecimal itemPrice;

    @Schema(description = "금액")
    private BigDecimal itemAmt;

    @Schema(description = "부가세 코드")
    private String vatCode;

    @Schema(description = "부모 부가세 코드")
    private String pVatCode;

    @Schema(description = "부가세명")
    private String vatName;

    @Schema(description = "부가세율")
    private BigDecimal vatRate;

    @Schema(description = "부가세액")
    private BigDecimal vatAmt;

    @Schema(description = "금액 (원화)")
    private BigDecimal itemAmtKr;

    @Schema(description = "부가세액 (원화)")
    private BigDecimal vatAmtKr;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "작업일자")
    private LocalDateTime wrkDate;

    @Schema(description = "품목 계정 코드")
    private String itemAcctCode;

    @Schema(description = "품목 계정명")
    private String itemAcctName;

    @Schema(description = "부가세 계정 코드")
    private String vatAcctCode;

    @Schema(description = "부가세 계정명")
    private String vatAcctName;

    @Schema(description = "비고")
    private String description;

    @Schema(description = "완료 여부")
    private String complete;

    @Schema(description = "할인")
    private BigDecimal discount;

    @Schema(description = "할인 (원화)")
    private BigDecimal discountKr;

    @Schema(description = "차변/대변 구분")
    private String drCrType;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "속성3")
    private String attribute3;

    @Schema(description = "속성4")
    private String attribute4;

    @Schema(description = "속성5")
    private String attribute5;

    @Schema(description = "속성6")
    private String attribute6;

    @Schema(description = "속성7")
    private String attribute7;

    @Schema(description = "속성8")
    private String attribute8;

    @Schema(description = "속성9")
    private String attribute9;

    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "주문번호")
    private String ordNo;

    @Schema(description = "주문 순번")
    private Integer ordSeq;

    @Schema(description = "채널1")
    private String channel1;

    @Schema(description = "채널2")
    private String channel2;

    @Schema(description = "채널3")
    private String channel3;

    @Schema(description = "지용")
    private String jiyong;

    @Schema(description = "예정일자")
    private String scheduleDate;

    @Schema(description = "원화 통화 포맷")
    private String eCurrFormat;

    @Schema(description = "원화 통화 소수점")
    private Integer eCurrDeci;

//    @Schema(description = "기준 통화")
//    private String gCurr;
//
//    @Schema(description = "기준 통화 소수점")
//    private Integer gCurrDeci;
//
//    @Schema(description = "기준 통화 포맷")
//    private String gCurrFormat;
}


/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLedgerInqireResponse.java (fcm-service)
 * 설명        : 매입처원장 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.24 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 매입처원장 조회 응답 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "매입처원장 조회 응답 DTO")
public class VendorLedgerInqireResponse {

    /** 사용자 ID */
    @Schema(description = "사용자 ID")
    private String userId;

    /** 거래처번호 */
    @Schema(description = "거래처번호")
    private String custNo;

    /** 거래일자 */
    @Schema(description = "거래일자")
    private String trsDate;

    /** 적요 */
    @Schema(description = "적요")
    private String rem;

    /** 자재코드 */
    @Schema(description = "자재코드")
    private String matCode;

    /** 자재명 */
    @Schema(description = "자재명")
    private String matName;

    /** 자재규격 */
    @Schema(description = "자재규격")
    private String matSpec;

    /** 단위 */
    @Schema(description = "단위")
    private String itemUnit;

    /** 수량 */
    @Schema(description = "수량")
    private BigDecimal itemQty;

    /** 단가 */
    @Schema(description = "단가")
    private BigDecimal itemPrice;

    /** 공급가액 */
    @Schema(description = "공급가액")
    private BigDecimal itemAmtKr;

    /** 부가세액 */
    @Schema(description = "부가세액")
    private BigDecimal vatAmtKr;

    /** 합계금액 */
    @Schema(description = "합계금액")
    private BigDecimal amtKr;

    /** 입금금액 */
    @Schema(description = "입금금액")
    private BigDecimal receiptAmtKr;

    /** 잔액 */
    @Schema(description = "잔액")
    private BigDecimal balance;

    /** 출처 */
    @Schema(description = "출처")
    private String srcFrom;

    /** 이월잔액 */
    @Schema(description = "이월잔액")
    private BigDecimal preBalance;

    /** 정렬순서 */
    @Schema(description = "정렬순서")
    private Integer orderSeq;

    /** 통화 */
    @Schema(description = "통화")
    private String gCurr;

    /** 통화 소수점 자릿수 */
    @Schema(description = "통화 소수점 자릿수")
    private Integer gCurrDeci;

    /** 통화 형식 */
    @Schema(description = "통화 형식")
    private String gCurrFormat;
}

/*
 * Project     : ONERP
 * File Name   : ErnCalcInputListResponse.java
 * Description : 수익률재계산 입력 - 목록 조회 응답 DTO
 * AS-IS Ref   : W_TR_BA204E0 (dw_1 SELECT)
 * History     :
 * - 2026.03.19 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "수익률재계산 입력 - 목록 조회 응답")
public class ErnCalcInputListResponse {

    /* === PK === */
    @Schema(description = "예금 ID")
    private Long depositId;

    /* === 은행 정보 (예치금) === */
    @Schema(description = "은행코드")
    private String bankCode;

    @Schema(description = "은행명")
    private String bankName;

    @Schema(description = "지점명")
    private String bankRgnName;

    @Schema(description = "계좌번호")
    private String accNbrCode;

    @Schema(description = "계좌명")
    private String accNbrName;

    @Schema(description = "상품구분")
    private String bkGubun;

    @Schema(description = "입출구분")
    private String terms;

    /* === 일자 === */
    @Schema(description = "가입일 (YYYYMMDD)")
    private String depositDate;

    @Schema(description = "인출일 (YYYYMMDD)")
    private String withdrawalDate;

    /* === 금액 === */
    @Schema(description = "원금")
    private BigDecimal originAmt;

    @Schema(description = "원금환산")
    private BigDecimal acctedOriginAmt;

    /* === 수익 === */
    @Schema(description = "일수")
    private Integer days;

    @Schema(description = "적수")
    private BigDecimal mnumber;

    @Schema(description = "수입이자")
    private BigDecimal profitAmt;

    @Schema(description = "계산수익률(%)")
    private BigDecimal calProfitRate;

    @Schema(description = "제시수익률(%)")
    private BigDecimal standardProfitRate;

    @Schema(description = "제시이자")
    private BigDecimal standardProfitAmt;

    /* === 세금 === */
    @Schema(description = "선급법인세")
    private BigDecimal taxAmt;

    @Schema(description = "선급지방소득세")
    private BigDecimal localTaxAmt;

    /* === 상태 === */
    @Schema(description = "완료 여부")
    private String completeYn;

    /* === 전표 === */
    @JsonProperty("dSlipId")
    @Schema(description = "입금전표 ID")
    private Long dSlipId;

    @JsonProperty("wSlipId")
    @Schema(description = "출금전표 ID")
    private Long wSlipId;

    /* === 통화/환율 === */
    @Schema(description = "통화")
    private String currUnit;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    /* === 출금 은행 === */
    @Schema(description = "출금계좌명")
    private String accNbrNameD;

    @Schema(description = "출금계정코드")
    private String accCodeD;

    /* === 첨부파일 === */
    @Schema(description = "첨부파일키")
    private Long eatKey;
}

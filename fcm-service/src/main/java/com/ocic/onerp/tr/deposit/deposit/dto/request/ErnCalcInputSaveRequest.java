/*
 * Project     : ONERP
 * File Name   : ErnCalcInputSaveRequest.java
 * Description : 수익률재계산 입력 - 저장 요청 DTO
 * AS-IS Ref   : W_TR_BA204E0 (dw_2 update=yes 컬럼)
 * History     :
 * - 2026.03.19 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "수익률재계산 입력 - 저장 요청")
public class ErnCalcInputSaveRequest {

    @Schema(description = "예금 ID (PK)", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long depositId;

    @Schema(description = "인출일 (YYYYMMDD)")
    private String withdrawalDate;

    @Schema(description = "일수")
    private Integer days;

    @Schema(description = "적수")
    private BigDecimal mnumber;

    @Schema(description = "수입이자")
    private BigDecimal profitAmt;

    @Schema(description = "계산수익률(%)")
    private BigDecimal calProfitRate;

    @Schema(description = "선급법인세")
    private BigDecimal taxAmt;

    @Schema(description = "선급지방소득세")
    private BigDecimal localTaxAmt;

    @Schema(description = "환차손익")
    private BigDecimal gainLoss;

    @Schema(description = "외화수입이자")
    private BigDecimal gainLossFr;

    @Schema(description = "출금환율")
    private BigDecimal exchgRateD;

    @Schema(description = "출금계정코드")
    private String accCodeD;

    @Schema(description = "계산기간 (YYYYMMDD)")
    private String attribute4;
}

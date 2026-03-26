package com.ocic.onerp.fcm.ar.receipt.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "은행거래내역 조회 응답 DTO")
public class BankTransARInqireResponse {
    @Schema(description = "사업자번호")
    private String familyJumino;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "거래일")
    private String acctTxday;

    @Schema(description = "거래일 순번")
    private String acctTxdaySeq;

    @Schema(description = "입출금 구분")
    private String ioGb;

    @Schema(description = "적요")
    private String jeokyo;

    @Schema(description = "거래금액")
    private BigDecimal txAmt;

    @Schema(description = "거래 후 잔액")
    private BigDecimal txCurBal;

    @Schema(description = "비고")
    private String bigo;

    @Schema(description = " ")
    private String hisHandRegday;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "은행 코드")
    private String orgBankCd;

    @Schema(description = "은행 계좌")
    private String orgAcctNbr;

    @Schema(description = "은행명")
    private String bankNm;

    @Schema(description = " ")
    private String coNm;

    @Schema(description = "거래지점명")
    private String branch;

    @Schema(description = "계좌명")
    private String acctNm;

    @Schema(description = " ")
    private String trType;

    @Schema(description = " ")
    private String remitterNm;

    @Schema(description = "입금")
    private BigDecimal deposit;

    @Schema(description = "출금")
    private BigDecimal withdraw;

    @Schema(description = "거래시간")
    private String trscTm;
}

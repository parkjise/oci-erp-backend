package com.ocic.onerp.tr.cashflow.cashflow.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BankTransInqireListResponse {
    @Schema(description = "은행명", example = "")
    private String bankNm;
    
    @Schema(description = "계좌명", example = "")
    private String acctNm;
    
    @Schema(description = "계좌번호", example = "")
    private String acctNo;
    
    @Schema(description = "거래일", example = "")
    private String acctTxday;
    
    @Schema(description = "거래일 순번", example = "")
    private String acctTxdaySeq;
    
    @Schema(description = "통화", example = "")
    private String currency;
    
    @Schema(description = "입금", example = "0.0")
    private Double deposit;
    
    @Schema(description = "출금", example = "0.0")
    private Double withdraw;
    
    @Schema(description = "거래후잔액", example = "0.0")
    private Double txCurBal;
    
    @Schema(description = "적요", example = "")
    private String jeokyo;
    
    @Schema(description = "거래지점명", example = "")
    private String branch;
    
    @Schema(description = "거래시간", example = "")
    private String trscTm;
    
    @Schema(description = "가족주민번호", example = "")
    private String familyJuminno;
    
    @Schema(description = "입출구분", example = "")
    private String ioGb;
    
    @Schema(description = "거래금액", example = "")
    private Double txAmt;
    
    @Schema(description = "비고", example = "")
    private String bigo;
    
    @Schema(description = "수기등록일", example = "")
    private String hisHandRegday;
    
    @Schema(description = "원은행코드", example = "")
    private String orgBankCd;
    
    @Schema(description = "원계좌번호", example = "")
    private String orgAcctNo;
    
    @Schema(description = "회사명", example = "")
    private String coNm;
    
    @Schema(description = "거래유형", example = "")
    private String trType;
    
    @Schema(description = "송금인명", example = "")
    private String remitterNm;
}

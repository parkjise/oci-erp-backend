package com.ocic.onerp.tr.settlement.slip.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "유동성대체전표 생성 목록 조회 응답")
public class LqdtyTrnsferSlipCreatListResponse {
    
    @Schema(description = "선택 여부")
    private String chk;
    
    @Schema(description = "차입금 마스터 ID")
    private Long loanMasterId;
    
    @Schema(description = "차입금 번호")
    private String loanMasterNumber;
    
    @Schema(description = "차입금 명")
    private String loanName;
    
    @Schema(description = "마스터 계정")
    private String masterAcct;
    
    @Schema(description = "마스터 유동성 대체 계정")
    private String masterFloatingAcct;
    
    @Schema(description = "은행 코드")
    private String bankCode;
    
    @Schema(description = "은행 계좌 번호")
    private String bankAccNbr;
    
    @Schema(description = "대출 일자")
    private String loanDate;
    
    @Schema(description = "만기 일자")
    private String matureDate;
    
    @Schema(description = "통화")
    private String currency;
    
    @Schema(description = "환율")
    private Double exchangeRate;
    
    @Schema(description = "대출 금액")
    private Double loanAmount;
    
    @Schema(description = "대출 금액(원화)")
    private Double loanAmountKrw;
    
    @Schema(description = "비고")
    private String remark;
    
    @Schema(description = "차입금 스케줄 ID")
    private Long loanScheduleId;
    
    @Schema(description = "상환일")
    private String scheduleDate;
    
    @Schema(description = "차변(발생) 금액")
    private Double amountDebit;
    
    @Schema(description = "차변(환산) 금액")
    private Double amountDebitKrw;
    
    @Schema(description = "입금 계좌 번호")
    private String inAcctNbr;
    
    @Schema(description = "출금 계좌 번호")
    private String outAcctNbr;
}

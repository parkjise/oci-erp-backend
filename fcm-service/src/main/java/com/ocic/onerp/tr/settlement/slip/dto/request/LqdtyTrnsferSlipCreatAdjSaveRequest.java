package com.ocic.onerp.tr.settlement.slip.dto.request;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LqdtyTrnsferSlipCreatAdjSaveRequest {
    private String asType;
    private Long asScheduleId;
    private String asLoanType;
    private Double asAmountDebit;
    private Double asAmountDebitKrw;
    
    private Long asBatchId;
    private String asUserId;
    private Long adjustmentId;
    
    private String loanMasterNumber;
    private String loanName;
    private String bankCode;
    private Long masterId;
    private Double interestRate;
    private Date endDate;
    private String curr;
    
    private Double exRate;
    private String category;
    private Double amountEntered;
    private Double amountAccounted;
    
    private String asMasterAcct;
    private String asMasterFloatingAcct;
    private String asAccDate;
    private String asBeginDate;
    private String custNo;
}

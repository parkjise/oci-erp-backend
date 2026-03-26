package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipInqireHistoryResponse {
    private Long noteHistoryNum;
    private String noteHistoryDate;
    private String noteReceivableStatus;
    private String remark;
    private Long noteReceivableAmount;
    private Long discountAmount;
    private Double discountRate;
    private Long discountLeftAmount;
    private Long corpTax;
    private String corpTaxObligor;
    private Double corpTaxRate;
    private Long corpTaxAmt;
    private Double localTaxRate;
    private Long localTaxAmt;
    private Long elecCharge;
    private Long transId;
    private String basicUpload;
    private String keepingBankNme;
    private String discountBankNme;
    private String glSlipNo;
    private String bankAcctNbr;
    private String cnt;
    private Long paymentId;
    private String distAcctNbr;
    private String distDays;
}

package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipRegistResponse {
    private String issueDate;
    private String chkFlag;
    private Long noteReceivableId;
    private String noteReceivableNumber;
    private String confirmFlag;
    private String noteReceivableStatus;
    private String noteDrawType;
    private String noteRegionType;
    private String noteStatusNew;
    private String noteCredit;
    private String currency;
    private Long amount;
    private Long amountF;
    private String drawer;
    private String drawingBank;
    private String drawingBankNm;
    private String matureDate;
    private String custname;
    private String custno;
    private String lastStatusDate;
    private String sourceType;
    private String sourceId;
    private String attribute1;
    private String attribute2;
    private String attribute3;
    private String receiptDate;
    private Long noteHistoryId;
    private Long noteHistoryNum;
    private String preStatus;
    private Long transId;
    private String exptnTgt;
    private String payDate;
    private String keepingBank;
    private String keepingBankNm;
    private String bankAcctNbr;
    private Long possibleAmt;
    private Long payAmt;
    private String noteKind;
    private Long elecCharge;
    private String corpTaxObligor;
    private Double corpTaxRate;
    private Long corpTaxAmt;
    private Long corpTax;
    private Double localTaxRate;
    private Long localTaxAmt;
    private String bnkCdeN;
    private String bnkNmeN;
    private String bankAcctNbrN;
    private Long paymentId;
    private String discountBank;
    private String discountBankNm;
    private Double discountRate;
    private Long discountAmount;
    private Long discountLeftAmount;
    private String discountBankAcctNbr;
    private String discountDays;
    private String glSlipNo;
}

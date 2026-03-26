package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DshnrRepayRegistRightResponse {
    private String id;
    private String rowStatus;
    private String repayDate;
    private String repayType;
    private String accountCode;
    private String accountName;
    private String bank;
    private String accountNo;
    private Long repayAmt;
    private Long noteId;
    private String remark;
    private String glSlipNo;
    private String postedYn;
    private Long slipId;
    private Long noteRepayId;
}

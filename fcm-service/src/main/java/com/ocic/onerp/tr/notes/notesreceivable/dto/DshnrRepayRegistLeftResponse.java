package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DshnrRepayRegistLeftResponse {
    private String id;
    private Long noteId;
    private String noteNo;
    private String status;
    private Long dishonorAmt;
    private Long repayAmtSum;
    private Long unpaidAmt;
}

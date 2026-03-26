package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipInqireListResponse {
    private String issueDate;
    private Long noteReceivableId;
    private String noteReceivableNumber;
    private String noteReceivableStatus;
    private String noteReceivableStatus2;
}

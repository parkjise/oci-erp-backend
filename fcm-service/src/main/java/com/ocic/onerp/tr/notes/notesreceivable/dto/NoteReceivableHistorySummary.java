package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableHistorySummary {
    private Long noteHistoryNum;
    private String noteHistoryDate;
    private String noteReceivableStatus;
    private Long payAmtSum;
}

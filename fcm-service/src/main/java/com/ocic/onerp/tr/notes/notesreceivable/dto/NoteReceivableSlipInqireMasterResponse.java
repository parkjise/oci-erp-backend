package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipInqireMasterResponse {
    private String issueDate;
    private Long noteReceivableId;
    private String noteReceivableNumber;
    private String noteReceivableStatus;
    private String confirmFlag;
    private String noteKind;
    private String noteDrawType;
    private String noteRegionType;
    private String matureDate;
    private String noteCredit;
    private String currency;
    private String drawer;
    private String drawingBank;
    private String custname;
    private String basicUpload;
    private String ctrNoteReceivableSalesPerson;
    private String salesDep;
    private String remark;
    private String sourceType;
    private Long sourceId;
    private Long receiptId;
}

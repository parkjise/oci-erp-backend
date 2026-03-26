package com.ocic.onerp.tr.notes.notesreceivable.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipRegistSearchRequest {

    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String asOfficeId;

    private String asDvs;
    private String asNoteGb;
    private String asStatus;
    private String asCurrency;
    private String asRbYn;
    private String asDateMatFr;
    private String asDateMatTo;
    private String asLastStsDt;
    private String asPayDate;
    private String asNoteNum;
    private String asBnkCde;
    private String asAcctNbr;
    private String asBnkCdeN;
    private String asAcctNbrN;
    private String asCbx1;
}

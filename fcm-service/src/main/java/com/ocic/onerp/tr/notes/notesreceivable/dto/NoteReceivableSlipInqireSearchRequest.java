package com.ocic.onerp.tr.notes.notesreceivable.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipInqireSearchRequest {

    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String asOfficeId;

    private String asDvs;
    private String asNoteNum;
    private String asType;
    private String asMtdtFr;
    private String asMtdtTo;
    private String asCustno;
    private String asStatus;
}

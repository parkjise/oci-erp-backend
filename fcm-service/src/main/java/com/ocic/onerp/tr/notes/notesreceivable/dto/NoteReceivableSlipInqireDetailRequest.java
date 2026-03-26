package com.ocic.onerp.tr.notes.notesreceivable.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipInqireDetailRequest {

    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String asOfficeId;

    @NotNull(message = "받을어음 ID는 필수입니다.")
    private Long asNoteReceivableId;
}

package com.ocic.onerp.tr.notes.notesreceivable.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DshnrRepayRegistSearchRequest {
    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String asOfficeId;

    private String asDishonorYmFr;
    private String asDishonorYmTo;
    private String asNoteNo;
    private String asCustno;
    private Boolean asDetailView;
}

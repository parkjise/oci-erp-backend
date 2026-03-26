package com.ocic.onerp.tr.notes.notesreceivable.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DshnrRepayRegistSaveRequest {
    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String asOfficeId;

    @NotNull(message = "받을어음 ID는 필수입니다.")
    private Long asNoteReceivableId;

    @NotNull(message = "저장 목록은 필수입니다.")
    private List<DshnrRepayRegistSaveItem> list;

    @Getter
    @Setter
    public static class DshnrRepayRegistSaveItem {
        private String rowStatus;
        private Long noteRepayId;
        private String repayDate;
        private String repayType;
        private String accountCode;
        private String bank;
        private String accountNo;
        private Long repayAmt;
        private String remark;
        private Long slipId;
        private Long noteId;
    }
}

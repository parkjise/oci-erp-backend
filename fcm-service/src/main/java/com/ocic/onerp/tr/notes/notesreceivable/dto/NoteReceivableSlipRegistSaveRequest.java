package com.ocic.onerp.tr.notes.notesreceivable.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteReceivableSlipRegistSaveRequest {
    private String asOfficeId;
    private String asRbYn;
    private String asLastStsDt;
    private String asNoteGb;

    @NotNull(message = "저장 목록은 필수입니다.")
    private List<NoteReceivableSlipRegistItem> list;

    @Getter
    @Setter
    public static class NoteReceivableSlipRegistItem {
        private String asOfficeId;
        private String asRbYn;
        private String asLastStsDt;
        private String asNoteGb;
        private String noteReceivableId;
        private String chkFlag;
        private String noteStatusNew;
        private String noteKind;
        private String keepingBank;
        private String bankAcctNbr;
        private String bnkCdeN;
        private String bankAcctNbrN;
        private Long payAmt;
        private Long elecCharge;
        private Long corpTax;
        private String corpTaxObligor;
        private Double corpTaxRate;
        private Long corpTaxAmt;
        private Double localTaxRate;
        private Long localTaxAmt;
        private String discountBank;
        private Double discountRate;
        private Long discountAmount;
        private Long discountLeftAmount;
        private String discountBankAcctNbr;
        private String discountDays;
        /**
         * AS-IS: CTR_NOTE_RECEIVABLE_HISTORY.ATTRIBUTE6 = il_batch_id
         * 배치 전표 생성/삭제(P_CRT_TRSLIP_BATCH, P_DEL_TRSLIP_BATCH) 대상 식별용
         */
        private Long attribute6;
        private Long noteHistoryNum;
        private Long transId;
        private Long noteHistoryId;
        private String lastUpdatedBy;
    }
}

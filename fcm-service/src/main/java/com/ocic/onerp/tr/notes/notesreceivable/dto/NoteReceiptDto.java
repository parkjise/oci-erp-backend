package com.ocic.onerp.tr.notes.notesreceivable.dto;

import java.math.BigDecimal;
import lombok.Data;

/**
 * 어음 수금 정보를 관리하는 DTO (SALE.SACOLMST)
 */
@Data
public class NoteReceiptDto {
    /** 수금 금액 (KRW) */
    private BigDecimal receiptAmtKr;
    /** 수금 금액 (외화) */
    private BigDecimal receiptAmt;
    /** 상대 계정 코드 */
    private String accCodeDr;
}

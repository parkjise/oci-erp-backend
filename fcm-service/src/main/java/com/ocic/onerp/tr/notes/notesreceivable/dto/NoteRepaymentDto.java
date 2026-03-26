package com.ocic.onerp.tr.notes.notesreceivable.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;

/**
 * 어음 부도 변제 정보를 관리하는 DTO
 */
@Data
public class NoteRepaymentDto {
    /** 부도 변제 ID */
    private Long noteRepayId;
    /** 어음 ID */
    private Long noteReceivableId;
    /** 변제 일자 */
    private Date repayDate;
    /** 변제 금액 */
    private BigDecimal repayAmount;
    /** 전표 헤더 ID */
    private Long transId;
    /** 계정 코드 */
    private String acctCode;
    /** 은행 코드 */
    private String bankCde;
    /** 은행 계좌 번호 */
    private String bankAcctNbr;
    /** 비고 */
    private String remark;
}

package com.ocic.onerp.tr.notes.notesreceivable.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;

/**
 * 어음 이력 정보를 관리하는 DTO
 */
@Data
public class NoteHistoryDto {
    /** 이력 ID */
    private Long noteHistoryId;
    /** 어음 ID */
    private Long noteReceivableId;
    /** 이력 순번 */
    private Integer noteHistoryNum;
    /** 어음 상태 */
    private String noteReceivableStatus;
    /** 이력 일자 (전표 일자) */
    private Date noteHistoryDate;
    /** 어음 금액 */
    private BigDecimal noteReceivableAmount;
    /** 할인 금액 */
    private BigDecimal discountAmount;
    /** 할인율 */
    private Double discountRate;
    /** 할인 잔액 */
    private BigDecimal discountLeftAmount;
    /** 법인세 */
    private BigDecimal corpTax;
    /** 법인세 의무자 */
    private String corpTaxObligor;
    /** 법인세율 */
    private Double corpTaxRate;
    /** 법인세액 */
    private BigDecimal corpTaxAmt;
    /** 지방세율 */
    private Double localTaxRate;
    /** 지방세액 */
    private BigDecimal localTaxAmt;
    /** 전선료 (수수료) */
    private BigDecimal elecCharge;
    /** 전표 헤더 ID */
    private Long transId;
    /** 기초 데이터 업로드 여부 */
    private String basicUpload;
    /** 보관 은행 */
    private String keepingBank;
    /** 할인 은행 */
    private String discountBank;
    /** 은행 계좌 번호 */
    private String bankAcctNbr;
    /** 기타 속성1 (할인 계좌 번호 등) */
    private String attribute1;
    /** 기타 속성2 (할인 일수 등) */
    private String attribute2;
    /** 기타 속성6 (배치 ID 등) */
    private String attribute6;
    /** 비고 */
    private String remark;
}

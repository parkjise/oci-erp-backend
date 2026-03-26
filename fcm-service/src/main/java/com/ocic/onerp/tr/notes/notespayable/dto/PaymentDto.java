package com.ocic.onerp.tr.notes.notespayable.dto;

import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 지급 정보를 관리하는 DTO (ACPAYMENT 등 대응)
 */
@Data
public class PaymentDto {
    /** 지급 ID */
    private Long paymentId;
    /** 사무소 ID */
    private String officeId;
    /** 귀속 부서 */
    private String pssnDept;
    /** 지급 일자 */
    private Date paymentDate;
    /** 지급 통화 */
    private String currency;
    /** 지급 금액 */
    private BigDecimal amount;
    /** 환율 */
    private Double exchangeRate;
    /** 계정 코드 (지급 계정 등) */
    private String accCode;
    /** 비고 */
    private String description;
}

package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;
import java.math.BigDecimal;

/**
 * AP_INVOICE_INTERFACE 부가세 데이터 DTO
 */
@Getter
@Setter
public class ApInvoiceInterfaceVatDto {
    private BigDecimal dVatItemAmt;
    private String vExDeductReason;
    private String dTaxAffrVndr;
    private String dVatRegtno;
}

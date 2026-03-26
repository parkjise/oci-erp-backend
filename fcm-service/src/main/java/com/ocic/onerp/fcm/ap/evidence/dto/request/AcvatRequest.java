package com.ocic.onerp.fcm.ap.evidence.dto.request;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcvatRequest {
    private String mkOfficeId;
    private String mkDeptPayCertf;
    private String mkDatePayCertf;
    private BigDecimal serPayCertf;
    private BigDecimal seqPayCertf;
    private String drCrType;
    private String relAccCode;
    private String relAccSubCode;
    private BigDecimal relValue;
    private BigDecimal vat;
    private String billPssnDept;
    private String custno;
    private String coId;
    private String firmName;
    private String cntBilIssueDate;
    private String vatType;
    private String orgId;
    private String userId;
    private LocalDateTime wrkDate;
    private String vatNumber;
    private String elecYn;
    private String exDeductReason;
    private String assetYn;
    private String assetReason;
    private String transYn;
    private BigDecimal invoiceId;
    private BigDecimal invoiceLineId;
}

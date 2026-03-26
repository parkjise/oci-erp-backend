package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccrdHeaderResponse {
    private String officeId;
    private String pssnDept;
    private String pUserId;
    private String payMethod;
    private String custno;
    private String lsAcctNum1;
    private BigDecimal reqAmt;
    private String orgId;
    private String description;
    private String lsVatType;
    private String payTerms;
    private String mkDatePayCertf;
    private LocalDate issueDate;
    private String payCustno;
    private LocalDate payHopeDate;
    private BigDecimal eatKey;
    private BigDecimal docId;
    private String cardNo;
    private String receiptKind;
    private String cardNbr;
    private String depositerName;
    private String fymd;
    private String tymd;
}

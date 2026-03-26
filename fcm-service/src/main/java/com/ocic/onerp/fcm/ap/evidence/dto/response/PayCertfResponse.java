package com.ocic.onerp.fcm.ap.evidence.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PayCertfResponse {
    private BigDecimal docId;
    private String officeId1;
    private String glDate;
    private String mthd;
    private String hope;
    private String mkDept;
    private String mkDate;
    private BigDecimal ser;
    private String remark;
    private String rateType;
    private String officeId2;
}

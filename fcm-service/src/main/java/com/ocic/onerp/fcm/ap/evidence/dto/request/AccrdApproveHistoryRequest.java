package com.ocic.onerp.fcm.ap.evidence.dto.request;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccrdApproveHistoryRequest {
    private String officeId;
    private BigDecimal docId;
    private String cardNo;
    private String mkDatePayCertf;
    private String payNo;
}

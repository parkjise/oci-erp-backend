package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccrdLineResponse {
    private BigDecimal approveAmount;
    private BigDecimal spplyAmount;
    private BigDecimal vatAmount;
    private String merchantStoreName;
    private String merchantStoreBizNo;
    private BigDecimal foreignExchangeRate;
    private BigDecimal oriSpplyAmount;
    private BigDecimal oriVatAmount;
    private String businessType;
    private BigDecimal accrdApvId;
    private BigDecimal seq;
    private String accCode;
    private String remark;
    private String reason;
    private String evidence;
    private String projectCode;
    private String costCode;
    private String itemGroup;
    private String pssnDept;
    private String orgId;
    private String useEmployeeId;
    private String participant;
    private String entertainYn;
    private String entertainEvidence;
    private String nonDeducYn;
    private String nonDeducReason;
    private String carNo;
    private String receiptDivYn;
}

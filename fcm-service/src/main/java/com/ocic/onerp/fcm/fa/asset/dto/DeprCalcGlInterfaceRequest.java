package com.ocic.onerp.fcm.fa.asset.dto;

import java.math.BigDecimal;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeprCalcGlInterfaceRequest {
    private String jobId;
    private String officeId;
    private String deptAckSlp;
    private String dateAckSlp;
    private String makeDept;
    private String slipType;
    private String slipSrc;
    private String orgId;
    private String sourceTable;
    private String keyFieldNames;
    private String keyDataType;
    private String keyValue;
    private String reference1;
    private String currUnit;
    private String description;
    private String status;
    private String userId;
    private String glDate;
    private String drCrType;
    private BigDecimal amount;
    private BigDecimal amountFr;
    private String curr;
    private BigDecimal exchgRate;
    private String exRateType;
    private Integer lineNumber;
    private String pssnDept;
    private String dvs;
    private String orgIdDetail;
    private String lineDescription;
    private String fromSource;
    private String accountCode;
    private String accMgmtNbr1;
    private String accMgmtNbr1Type;
    private String accMgmtNbr2;
    private String accMgmtNbr2Type;
    private String cstCde;
    private String itemSegment1;
    private String itemSegment2;
    private String itemSegment3;
    private String itemCode;
}

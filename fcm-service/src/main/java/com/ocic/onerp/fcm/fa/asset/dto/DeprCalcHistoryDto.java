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
public class DeprCalcHistoryDto {
    private String officeId;
    private String assetCode;
    private Integer seq;
    private String transDateStr; // for insert
    private String type;
    private String curr;
    private String exRateType;
    private BigDecimal exRate;
    private BigDecimal drAmtF;
    private BigDecimal crAmtF;
    private BigDecimal drAmt;
    private BigDecimal crAmt;
    private String custno;
    private String remark;
    private String openingBalance;
    private String userId;
    private String masterId;
    private BigDecimal thisBasicAmt;
    private BigDecimal thisYearP;
    private BigDecimal thisYearM;
    private BigDecimal thisPeriodP;
    private BigDecimal thisPeriodM;
    private BigDecimal thisYearDepreExp;
    private BigDecimal thisPeriodDepreAmt;
    private BigDecimal thisYearDepreAmt;
    private BigDecimal depreciatedAmt;
    private BigDecimal remainDepreAmt;
    private BigDecimal assetValue;
    private String deptCde;
    private String location;
    private String orgId;
    private String dvs;
    private String relHistId;
    private BigDecimal accuDemageAmt;

    // v-prefixed fields for mapping selectAssetHistoryLast if needed,
    // or I will change the aliases in MyBatis XML.
    private BigDecimal vThisBasicAmt;
    private BigDecimal vThisYearP;
    private BigDecimal vThisYearM;
    private BigDecimal vThisYearDepreExp;
    private BigDecimal vThisPeriodDepreAmt;
    private BigDecimal vThisYearDepreAmt;
    private BigDecimal vDepreciatedAmt;
    private BigDecimal vRemainDepreAmt;
    private BigDecimal vAssetValue;
    private String vLastTransDate;
}

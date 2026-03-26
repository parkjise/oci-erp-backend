
package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class FAMastrRegistDetail {
    private String officeId;
    private String assetCode;
    private String masterId;
    private String seq;
    private String transDate;
    private String type;
    private String dvs;
    private String deptCde;
    private String deptName;
    private String attribute4;
    private String curr;
    private BigDecimal exRate;
    private String exRateType;
    private BigDecimal drAmtF;
    private BigDecimal crAmtF;
    private BigDecimal salesAmtF;
    private BigDecimal assetValue;
    private BigDecimal drAmt;
    private BigDecimal crAmt;
    private BigDecimal salesAmt;
    private BigDecimal retireGainLoss;
    private String custno;
    private String custname;
    private String remark;
    private String openingBalance;
    private String accSlpId;
    private String glSlipNo;
    private String postYn;
    private String drCr;
    private String allYn;
    private BigDecimal remainDepreAmt;
    private BigDecimal depreciatedAmt;
    private BigDecimal accuDemageAmt;
    private BigDecimal thisPeriodDemageAmt;
    private BigDecimal thisYearDepreAmtTot;
    private BigDecimal thisPeriodDepreAmt;
    private BigDecimal thisYearDepreAmt;
    private BigDecimal thisBasicAmt;
    private BigDecimal thisYearP;
    private BigDecimal thisYearM;
    private BigDecimal thisPeriodP;
    private BigDecimal thisPeriodM;
    private BigDecimal thisYearDepreExp;
    private String faAccCde;
    private String srcType;
    private String srcKey;
    private String apAcctCde;
    private String apAcctNme;
    private String assetHistId;
    private String interfaceId;
    private String arAssetCode;
    private String orgId;
    private BigDecimal accuDeprnAmt;
    private String location;
    private String possibleEdit;
    private String srcId;
    private String pCrtSlp;
    private String eCurrFormat;
    private String eCurrDeci;
    private String gCurr;
    private String gCurrDeci;
    private String gCurrFormat;
    private String itmgrp2Nme;
    private String createdBy;
    private String creationDate;
    private String lastUpdateDate;
    private String lastUpdatedBy;
    private String rowStatus;
}

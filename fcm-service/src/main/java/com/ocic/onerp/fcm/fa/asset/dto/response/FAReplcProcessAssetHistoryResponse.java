package com.ocic.onerp.fcm.fa.asset.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FAReplcProcessAssetHistoryResponse {
  private String officeId;
  private String assetCode;
  private BigDecimal seq;
  private LocalDate transDate;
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
  private LocalDateTime creationDate;
  private String createdBy;
  private LocalDateTime lastUpdateDate;
  private String lastUpdatedBy;
  private BigDecimal accSlpId;
  private BigDecimal interfaceId;
  private BigDecimal assetHistId;
  private BigDecimal retireGainLoss;
  private BigDecimal masterId;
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
  private String apAcctCde;
  private String srcType;
  private BigDecimal srcId;
  private String srcKey;
  private String deptCde;
  private String location;
  private String orgId;
  private BigDecimal relHistId;
  private String attribute1;
  private String attribute2;
  private String attribute3;
  private String attribute4;
  private String attribute5;
  private String attribute6;
  private String attribute7;
  private String attribute8;
  private String attribute9;
  private String attribute10;
  private String programId;
  private String terminalId;
  private String dvs;
  private String projectCode;
  private BigDecimal accuDeprnAmt;
  private BigDecimal assetValue;
  private BigDecimal salesAmtF;
  private BigDecimal salesAmt;
  private BigDecimal impairmentLoss;
  private BigDecimal accuDemageAmt;
  private BigDecimal thisPeriodDemageAmt;
  private BigDecimal thisYearDepreAmtTot;
}

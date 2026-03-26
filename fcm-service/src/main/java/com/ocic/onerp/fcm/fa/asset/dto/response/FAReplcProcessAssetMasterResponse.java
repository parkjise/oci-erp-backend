package com.ocic.onerp.fcm.fa.asset.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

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
public class FAReplcProcessAssetMasterResponse {

  private String officeId;

  private String dvs;

  private String orgId;

  private String lcode;

  private String scode;

  private String assetCode;

  private String assetCodeOld;

  private String assetName;

  private String assetShortName;

  private String unit;

  @Builder.Default
  private BigDecimal qty = BigDecimal.ZERO;

  private String deprnFlag;

  private String deprnMethod;

  private LocalDate occurredDate;

  private LocalDate maturedDate;

  private LocalDate deprnStartDate;

  private LocalDate deposalDate;

  private BigDecimal occurredAmount;

  private BigDecimal assetAmount;

  private BigDecimal acquisitionAmount;

  private BigDecimal damagedAmount;

  private BigDecimal salvageValue;

  private BigDecimal accRate;

  private BigDecimal taxRate;

  private BigDecimal accTerm;

  private BigDecimal taxTerm;

  private String cstCde;

  private String deptCde;

  private String purchaseCustno;

  private String purchaseCustname;

  private String personInCharge;

  private String makerCustno;

  private String makerCustname;

  private String documentNo;

  private String costItem;

  private BigDecimal reserveAmt;

  private BigDecimal lastReserveAmt;

  private String openingBalance;

  private LocalDate creationDate;

  private String createdBy;

  private LocalDate lastUpdateDate;

  private String lastUpdatedBy;

  private String status;

  private String location;

  private String locationName;

  private String itemCode;

  private String itemGroup1;

  private String itemGroup2;

  private String itemGroup3;

  private BigDecimal trxId;

  private BigDecimal additionAmount;

  private BigDecimal removeAmount;

  private BigDecimal deprnReqAmount;

  private BigDecimal accYear;

  private BigDecimal taxYear;

  private BigDecimal interfaceId;

  private BigDecimal masterId;

  private String description;

  private BigDecimal accuReserveAmt;

  private BigDecimal basicThisYearAmt;

  private String apAcctCde;

  private String srcType;

  private BigDecimal srcId;

  private String srcKey;

  private String mkDeptPayCertf;

  private String mkDatePayCertf;

  private BigDecimal serPayCertf;

  private BigDecimal seqPayCertf;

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

  private String cipYn;

  private String projectCode;

  private String oldCostCode;

  private BigDecimal accuDamageAmt;

  private BigDecimal basicDamageAmt;

  private BigDecimal basicAssetAmount;

  private String equipType;

}

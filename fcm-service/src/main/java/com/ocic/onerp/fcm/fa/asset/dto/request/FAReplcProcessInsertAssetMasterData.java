package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.fcm.fa.asset.dto.response.FAFixCodeListResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessRowResponse;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@ToString
public class FAReplcProcessInsertAssetMasterData {
  private final String officeId;
  private final String dvs;
  private final String orgId;
  private final String lcode;
  private final String scode;
  private final String assetCode;
  private final String assetCodeOld;
  private final String assetName;
  private final String assetShortName;
  private final String unit;
  private final BigDecimal qty;
  private final String deprnFlag;
  private final String deprnMethod;
  private final LocalDate occurredDate;
  private final LocalDate maturedDate = null;
  private final LocalDate deprnStartDate;
  private final LocalDate deposalDate = null;
  private final BigDecimal occurredAmount;
  private final BigDecimal assetAmount;
  private final BigDecimal acquisitionAmount;
  private final BigDecimal damagedAmount = null;
  private final BigDecimal salvageValue;
  private final BigDecimal accRate;
  private final BigDecimal taxRate;
  private final BigDecimal accTerm;
  private final BigDecimal taxTerm;
  private final String cstCde;
  private final String deptCde;
  private final String purchaseCustno;
  private final String purchaseCustname;
  private final String personInCharge = null;
  private final String makerCustno = null;
  private final String makerCustname = null;
  private final String documentNo = null;
  private final String costItem = null;
  private final BigDecimal reserveAmt = BigDecimal.ZERO;
  private final BigDecimal lastReserveAmt = BigDecimal.ZERO;
  private final String openingBalance = "N";
  private final String status = "1";
  private final String location = null;
  private final String locationName;
  private final String itemCode = null;
  private final String itemGroup1 = null;
  private final String itemGroup2 = null;
  private final String itemGroup3 = null;
  private final BigDecimal trxId = null;
  private final BigDecimal additionAmount = BigDecimal.ZERO;
  private final BigDecimal removeAmount = BigDecimal.ZERO;
  private final BigDecimal deprnReqAmount = BigDecimal.ZERO;
  private final BigDecimal accYear;
  private final BigDecimal taxYear;
  private final BigDecimal interfaceId;
  private final BigDecimal masterId;
  private final String description = null;
  private final BigDecimal accuReserveAmt;
  private final BigDecimal basicThisYearAmt;
  private final String apAcctCde;
  private final String srcType;
  private final BigDecimal srcId;
  private final String srcKey;
  private final String mkDeptPayCertf;
  private final String mkDatePayCertf;
  private final BigDecimal serPayCertf;
  private final BigDecimal seqPayCertf;
  private final String attribute1 = null;
  private final String attribute2 = null;
  private final String attribute3;
  private final String attribute4 = null;
  private final String attribute5 = null;
  private final String attribute6 = null;
  private final String attribute7 = null;
  private final String attribute8 = null;
  private final String attribute9 = null;
  private final String attribute10 = null;
  private final String cipYn;
  private final String projectCode;
  private final String oldCostCode = null;
//  private final BigDecimal accuDamageAmt;
//  private final BigDecimal basicDamageAmt;
//  private final BigDecimal basicAssetAmount;
//  private final String equipType;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private final String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private final String terminalId;

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  private final String programId = "FCM-SERVICE";

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    if (this.programId == null) {
      return "FCM-SERVICE";
    }
    return this.programId;
  }

  // ------------------------------

  public FAReplcProcessInsertAssetMasterData(
      FAReplcProcessRowResponse data,
      FAFixCodeListResponse lsCode,
      long masterId,
      String officeId,
      BigDecimal invoiceQty,
      LocalDate deprnStartDate,
      BigDecimal occurredAmount,
      BigDecimal salvageValue,
      String purchaseCustname,
      String apAcctCde,
      String cipYn,
      String lastUpdatedBy,
      String terminalId) {
    this.officeId = officeId;
    this.dvs = data.getOrgCode();
    this.orgId = data.getOrgCode();
    this.lcode = lsCode.getLsLcode();
    this.scode = lsCode.getLsScode();
    this.assetCode = data.getFixCode();
    this.assetCodeOld = data.getFixCode();
    this.assetName = data.getDescription();
    this.assetShortName = data.getDescription();
    this.unit = data.getAssetsUnits();
    this.qty = invoiceQty;
    this.deprnFlag = lsCode.getLsDeprnFlag();
    this.deprnMethod = lsCode.getLsDeprnMethod();
    this.occurredDate = data.getTDate();
    this.deprnStartDate = deprnStartDate;
    this.occurredAmount = occurredAmount;
    this.assetAmount = data.getAssetsCost();
    this.acquisitionAmount = data.getAssetsCost();
    this.salvageValue = salvageValue;
    this.accRate = lsCode.getLsAccRate();
    this.taxRate = lsCode.getLsTaxRate();
    this.accTerm = lsCode.getLsTerm();
    this.taxTerm = lsCode.getTerm2();
    this.cstCde = data.getCstCde();
    this.deptCde = data.getAssetDeptCd();
    this.purchaseCustno = data.getCustNo();
    this.purchaseCustname = purchaseCustname;
    this.locationName = data.getLocation();
    this.accYear = lsCode.getLsYear();
    this.taxYear = lsCode.getLsYear2();
    this.interfaceId = data.getInterfaceId();
    this.masterId = new BigDecimal(masterId);
    this.accuReserveAmt = data.getYtdDeprn();
    this.basicThisYearAmt = data.getDeprnReserve();
    this.apAcctCde = apAcctCde;
    this.srcType = data.getAssetType();
    this.srcId = data.getId();
    this.srcKey = data.getSrcKey();
    this.mkDeptPayCertf = data.getMkDeptPayCertf();
    this.mkDatePayCertf = data.getMkDatePayCertf();
    this.serPayCertf = data.getSerPayCertf();
    this.seqPayCertf = data.getSeqPayCertf();
    this.attribute3 = lsCode.getIsGovernmentSubsidiesYn();
    this.cipYn = cipYn;
    this.projectCode = data.getProjectCode();
    this.lastUpdatedBy = lastUpdatedBy;
    this.terminalId = terminalId;
  }

}

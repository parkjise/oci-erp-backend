/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessSplitCloneData.java (fcm-service)
 * 설명        : 고정자산 대체자료 분할 복제 데이터 DTO
 * 변경이력    :
 * - 2026.01.30 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessRowResponse;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.Getter;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Schema(description = "고정자산 대체처리 분할 복제 데이터 DTO")
public class FAReplcProcessSplitCloneData {

  private final BigDecimal massId;
  private final String fixCode;
  private final String description;
  private final String fixSpec;
  private final String orgCode;
  private final BigDecimal lifeTerm;
  private final String fixCategory;
  private final String manufacturerName;
  private final String serialNumber;
  private final String modelNumber;
  private final String bookCode;
  private final String ioChk;
  private final String insuranceChk;
  private final BigDecimal insuranceAmt;
  private final String assetYymm;
  private final String acquisitionDate;
  private final BigDecimal assetsCost;
  private final BigDecimal capitalExpend;
  private final BigDecimal invoiceQty;
  private final String assetsUnits;
  private final String remarks;
  private final String fixNumber;
  private final String invoiceAccount;
  private final String expenseAccount;
  private final String location;
  private final String assignedTo;
  private final String mkDeptPayCertf;
  private final String mkDatePayCertf;
  private final BigDecimal serPayCertf;
  private final BigDecimal seqPayCertf;
  private final String custNo;
  private final String poNumber;
  private final String postingStatus;
  private final BigDecimal payablesCost;
  private final String parentFixCode;
  private final String splitMergedCode;
  private final String addToFixCode;
  private final String assetType;
  private final BigDecimal deprnReserve;
  private final BigDecimal ytdDeprn;
  private final BigDecimal netBookValue;
  private final BigDecimal salvageValue;
  private final String unitOfMeasure;
  private final String mergedCode;
  private final String splitCode;
  private final String groupAssetCode;
  private final String inUseFlag;
  private final String newUsed;
  private final String officeId;
  private final String userId;
  private final String deprnFlag;
  private final String parentChk;
  private final String cstCde;
  private final String postedDate;
  private final String postUser;
  private final String workDate;
  private final String costCenter;
  private final String docNo;
//  private final BigDecimal ackSlipId;
  private final String assetDeptCd;
  private final String tTypeId;
  private final String tActionId;
  private final String tSourceTypeId;
  private final String tSourceId;
  private final String tCode;
  private final String tSlip;
  private final LocalDate tDate;
  private final String tNo;
  private final BigDecimal tSeq;
  private final BigDecimal id;
  private final BigDecimal applyAmt;
  private final String srcKey;
//  private final String attribute1;
//  private final String attribute2;
//  private final String attribute3;
//  private final String attribute4;
//  private final String attribute5;
//  private final String attribute6;
//  private final String attribute7;
//  private final String attribute8;
//  private final String attribute9;
//  private final String attribute10;
  private final String projectCode;
  private final String scode;
//  private final BigDecimal masterId;
//  private final BigDecimal assetHistId;
  private final String costCodeChk;
  private final String lcode;
  private final String governmentSubsidiesYn;
//  private final BigDecimal histSeq;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  public String getBasicIsoDateStringLastUpdateDate() {
    return this.getLastUpdateDate().format(DateTimeFormatter.BASIC_ISO_DATE);
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    return "FCM-SERVICE";
  }

  // ------------------------------

  @JsonIgnore
  public String getBasicIsoDateStringAcquisitionDate() {
    if (this.acquisitionDate == null) {
      return null;
    }
    return this.acquisitionDate.replaceAll("-", "");
  }

  @JsonIgnore
  public String getBasicIsoDateStringPostedDate() {
    if (this.postedDate == null) {
      return null;
    }
    return this.postedDate.replaceAll("-", "");
  }

  // ------------------------------

  public FAReplcProcessSplitCloneData(
      FAReplcProcessSaveData data,
      FAReplcProcessRowResponse origin,
      String lastUpdatedBy,
      String terminalId) {
    this.massId = origin.getMassId();
    this.fixCode = data.getFixCode();
    this.description = data.getDescription();
    this.fixSpec = origin.getFixSpec();
    this.orgCode = origin.getOrgCode();
    this.lifeTerm = origin.getLifeTerm();
    this.fixCategory = "new_asset";
    this.manufacturerName = origin.getManufacturerName();
    this.serialNumber = origin.getSerialNumber();
    this.modelNumber = data.getModelNumber();
    this.bookCode = origin.getBookCode();
    this.ioChk = "N";
    this.insuranceChk = origin.getInsuranceChk();
    this.insuranceAmt = origin.getInsuranceAmt();
    this.assetYymm = origin.getAssetYymm();
    this.acquisitionDate = data.getAcquisitionDate();
    this.assetsCost = data.getAssetsCost();
    this.capitalExpend = origin.getCapitalExpend();
    this.invoiceQty = data.getInvoiceQty();
    this.assetsUnits = data.getAssetsUnits();
    this.remarks = origin.getRemarks();
    this.fixNumber = data.getFixCode();
    this.invoiceAccount = data.getInvoiceAccount();
    this.expenseAccount = data.getExpenseAccount();
    this.location = origin.getLocation();
    this.assignedTo = origin.getAssignedTo();
    this.mkDeptPayCertf = origin.getMkDeptPayCertf();
    this.mkDatePayCertf = origin.getMkDatePayCertf();
    this.serPayCertf = origin.getSerPayCertf();
    this.seqPayCertf = origin.getSeqPayCertf();
    this.custNo = origin.getCustNo();
    this.poNumber = data.getPoNumber();
    this.postingStatus = origin.getPostingStatus();
    this.payablesCost = origin.getPayablesCost();
    this.parentFixCode = origin.getParentFixCode();
    this.splitMergedCode = origin.getSplitMergedCode();
    this.addToFixCode = origin.getAddToFixCode();
    this.assetType = "MANUAL";
    this.deprnReserve = origin.getDeprnReserve();
    this.ytdDeprn = origin.getYtdDeprn();
    this.netBookValue = origin.getNetBookValue();
    this.salvageValue = origin.getSalvageValue();
    this.unitOfMeasure = origin.getUnitOfMeasure();
    this.mergedCode = null;
    this.splitCode = (origin.getSplitCode() != null) ? origin.getSplitCode() : origin.getInterfaceId().toPlainString();
    this.groupAssetCode = origin.getGroupAssetCode();
    this.inUseFlag = origin.getInUseFlag();
    this.newUsed = origin.getNewUsed();
    this.officeId = origin.getOfficeId();
    this.userId = origin.getUserId();
    this.deprnFlag = origin.getDeprnFlag();
    this.parentChk = origin.getParentChk();
    this.cstCde = data.getCstCde();
    this.postedDate = origin.getPostedDate();
    this.postUser = origin.getPostUser();
    this.workDate = origin.getWorkDate();
    this.costCenter = origin.getCostCenter();
    this.docNo = origin.getDocNo();
    this.assetDeptCd = data.getAssetDeptCd();
    this.tTypeId = origin.getTTypeId();
    this.tActionId = origin.getTActionId();
    this.tSourceTypeId = origin.getTSourceTypeId();
    this.tSourceId = origin.getTSourceId();
    this.tCode = origin.getTCode();
    this.tSlip = origin.getTSlip();
    this.tDate = origin.getTDate();
    this.tNo = origin.getTNo();
    this.tSeq = origin.getTSeq();
    this.id = origin.getId();
    this.applyAmt = origin.getApplyAmt();
    this.srcKey = origin.getSrcKey();
    this.projectCode = data.getProjectCode();
    this.scode = data.getScode();
    this.costCodeChk = origin.getCostCodeChk();
    this.lcode = data.getLcode();
    this.governmentSubsidiesYn = origin.getGovernmentSubsidiesYn();
    this.lastUpdatedBy = lastUpdatedBy;
    this.terminalId = terminalId;
  }
}

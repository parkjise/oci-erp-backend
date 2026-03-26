/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessSlipDtlData.java (fcm-service)
 * 설명        : 고정자산 대체자료 전표 상세 생성 데이터 DTO
 * 변경이력    :
 * - 2026.01.26 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.Getter;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
public class FAReplcProcessSlipDtlData {

  private final BigDecimal slpHeaderId;

  private final String bltOfficeId;

  private final String bltDeptAckSlp;

  private final String bltDateAckSlp;

  private final BigDecimal serAckSlp;

  private final BigDecimal seqAckSlp;

  private final String drCrType;

  private final String makeDept;

  private final String slipType;

  private final String accCode;

  private final String bdgtCode;

  private final BigDecimal occurAmt;

  private final String rem;

  private final String dvs;

  private final String pssnDept;

  private final String exptnTgt;

  private final String slipExptnSrc;

  private final String accMgmtNbr1Type;

  private final String accMgmtNbr1;

  private final String accMgmtNbr2Type;

  private final String accMgmtNbr2;

  private final String accMgmtNbr3;

  private final String occurDate;

  private final String maturDate;

  private final String unit;

  private final BigDecimal exchgRate;

  private final BigDecimal accRelAmt;

  private final String vatWthTaxType;

  private final String costCode;

  private final String finGdsGrpCode;

  private final String bltDeptTrrSlp;

  private final String mkOfficeId;

  private final String mkDeptActCertf;

  private final String mkDateActCertf;

  private final BigDecimal serActCertf;

  private final BigDecimal seqActCertf;

  private final String orgId;

  private final String userId;

  private final String fromSource;

  private final String curr;

  private final BigDecimal occurAmtFr;

  private final String exRateType;

  private final BigDecimal sourceId;

  private final String projectCode;

  private final String poGubun;

  private final BigDecimal inputSheetId;

  private final BigDecimal purkpoId;

  private final String channel1;

  private final String channel2;

  private final String channel3;

  private final String itemCode;

  private final String itemSegment1;

  private final String itemSegment2;

  private final String itemSegment3;

  private final String taxType;

  private final BigDecimal intRate;

  private final String attribute2;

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

  public FAReplcProcessSlipDtlData(
      FAReplcProcessSlipInterfaceData slipInterface,
      BigDecimal slpHeaderId,
      String basicIsoDateStringBltDateAckSlp,
      BigDecimal serAckSlp,
      String lastUpdatedBy,
      String terminalId) {
    this.slpHeaderId = slpHeaderId;
    this.bltOfficeId = slipInterface.getHBltOfficeId();
    this.bltDeptAckSlp = slipInterface.getHBltDeptAckSlp();
    this.bltDateAckSlp = basicIsoDateStringBltDateAckSlp;
    this.serAckSlp = serAckSlp;
    this.seqAckSlp = slipInterface.getDLineNumber();
    this.drCrType = slipInterface.getDDrCrType();
    this.makeDept = slipInterface.getHMakeDept();
    this.slipType = slipInterface.getHSlipType();
    this.accCode = slipInterface.getDAccountCode();
    this.bdgtCode = slipInterface.getDBudgetCode();
    this.occurAmt = slipInterface.getDAmount();
    this.rem = slipInterface.getDDescription();
    this.pssnDept = slipInterface.getDPssnDept();
    this.dvs = slipInterface.getDDvs();
    this.orgId = slipInterface.getDOrgId();
    this.exptnTgt = "N";
    this.slipExptnSrc = slipInterface.getHSlipSrc();
    this.accMgmtNbr1 = slipInterface.getDAccMgmtNbr1();
    this.accMgmtNbr1Type = slipInterface.getDAccMgmtNbr1Type();
    this.accMgmtNbr2 = slipInterface.getDAccMgmtNbr2();
    this.accMgmtNbr2Type = slipInterface.getDAccMgmtNbr2Type();
    this.accMgmtNbr3 = slipInterface.getDAccMgmtNbr3();
    this.occurDate = (slipInterface.getDOccurDate() == null) ? null : slipInterface.getDOccurDate().format(DateTimeFormatter.BASIC_ISO_DATE);
    this.maturDate = (slipInterface.getDMaturDate() == null) ? null : slipInterface.getDMaturDate().format(DateTimeFormatter.BASIC_ISO_DATE);
    this.unit = slipInterface.getDUnit();
    this.accRelAmt = slipInterface.getDAccRelAmt();
    this.curr = slipInterface.getDCurr();
    this.exchgRate = slipInterface.getDExchgRate();
    this.occurAmtFr = slipInterface.getDAmountFr();
    this.vatWthTaxType = slipInterface.getDVatWthTaxType();
    this.costCode = slipInterface.getDCstCde();
    this.finGdsGrpCode = slipInterface.getDFinGdsGrpCde();
    this.attribute2 = slipInterface.getDFinGdsDistType();
    this.exRateType = slipInterface.getDExRateType();
    this.fromSource = slipInterface.getDFromSource();
    this.sourceId = slipInterface.getDSourceId();
    this.poGubun = slipInterface.getDPoGubun();
    this.inputSheetId = slipInterface.getDInputSheetId();
    this.purkpoId = slipInterface.getDPurkpoId();
    this.channel1 = slipInterface.getDChannel1();
    this.channel2 = slipInterface.getDChannel2();
    this.channel3 = slipInterface.getDChannel3();
    this.itemCode = slipInterface.getDItemCode();
    this.itemSegment1 = slipInterface.getDItemSegment1();
    this.itemSegment2 = slipInterface.getDItemSegment2();
    this.itemSegment3 = slipInterface.getDItemSegment3();
    this.bltDeptTrrSlp = slipInterface.getDBltDeptTrrSlp();
    this.mkOfficeId = slipInterface.getMkOfficeId();
    this.mkDeptActCertf = slipInterface.getMkDeptActCertf();
    this.mkDateActCertf = slipInterface.getMkDateActCertf();
    this.serActCertf = slipInterface.getSerActCertf();
    this.seqActCertf = slipInterface.getSeqActCertf();
    this.projectCode = slipInterface.getDProjectCode();
    this.userId = slipInterface.getUserId();
    this.intRate = slipInterface.getDIntRate();
    this.taxType = slipInterface.getDTaxType();
    this.lastUpdatedBy = lastUpdatedBy;
    this.terminalId = terminalId;
  }

}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessSlipInterfaceData.java (fcm-service)
 * 설명        : 고정자산 대체자료 전표 중간 데이터 DTO
 * 변경이력    :
 * - 2026.01.26 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import io.swagger.v3.oas.annotations.media.Schema;

@EqualsAndHashCode(of = {"jobId"}, callSuper = false)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FAReplcProcessSlipInterfaceData {

  private String jobId;

  private String hBltOfficeId;

  private String hBltDeptAckSlp;

  private LocalDate hBltDateAckSlp;

  private String hMakeDept;

  private String hSlipType;

  private String hSlipSrc;

  private String hOrgId;

  private String hSourceTable;

  private String hKeyFieldNames;

  private String hKeyDataType;

  private String hKeyValue;

  private String hReference1;

  private String hReference2;

  private String hReference3;

  private String hReference4;

  private String hReference5;

  private BigDecimal hReference6;

  private BigDecimal hReference7;

  private BigDecimal hReference8;

  private BigDecimal hReference9;

  private BigDecimal hReference10;

  @Builder.Default
  private BigDecimal dLineNumber = BigDecimal.ONE;

  private LocalDate dGlDate;

  private String dDrCrType;

  private String dAccountCode;

  private String dBudgetCode;

  private BigDecimal dAmount;

  private String dDescription;

  private String dDvs;

  private String dPssnDept;

  private String dAccMgmtNbr1;

  private String dAccMgmtNbr2;

  private String dAccMgmtNbr3;

  private LocalDate dOccurDate;

  private LocalDate dMaturDate;

  private String dUnit;

  private BigDecimal dExchgRate;

  private BigDecimal dAccRelAmt;

  private String dVatWthTaxType;

  private String dCstCde;

  @Builder.Default
  private String status = "NEW";

  private String userId;

  private LocalDate dateCreated;

  private String dAccMgmtNbr1Type;

  private String dAccMgmtNbr2Type;

  private String hCurrUnit;

  private String dBltDeptTrrSlp;

  private String hDescription;

  private String dCurr;

  private BigDecimal dAmountFr;

  private String mkOfficeId;

  private String mkDeptActCertf;

  private String mkDateActCertf;

  private BigDecimal serActCertf;

  private BigDecimal seqActCertf;

  private String dFinGdsGrpCde;

  private String dExRateType;

  private String dFromSource;

  private BigDecimal dSourceId;

  private String dOrgId;

  private String dProjectCode;

  private String dPoGubun;

  private BigDecimal dInputSheetId;

  private BigDecimal dPurkpoId;

  private String dChannel1;

  private String dChannel2;

  private String dChannel3;

  private String dItemCode;

  private BigDecimal dQuantity;

  private String dItemSegment1;

  private String dItemSegment2;

  private String dItemSegment3;

  private String dFundIcmExpnCde;

  private String dTaxType;

  private BigDecimal dIntRate;

  private String dFinGdsDistType;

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

  public FAReplcProcessSlipInterfaceData(FAReplcProcessSlipInterfaceData origin) {
    this.jobId = origin.jobId;
    this.hBltOfficeId = origin.hBltOfficeId;
    this.hBltDeptAckSlp = origin.hBltDeptAckSlp;
    this.hBltDateAckSlp = origin.hBltDateAckSlp;
    this.hMakeDept = origin.hMakeDept;
    this.hSlipType = origin.hSlipType;
    this.hSlipSrc = origin.hSlipSrc;
    this.hOrgId = origin.hOrgId;
    this.hSourceTable = origin.hSourceTable;
    this.hKeyFieldNames = origin.hKeyFieldNames;
    this.hKeyDataType = origin.hKeyDataType;
    this.hKeyValue = origin.hKeyValue;
    this.hReference1 = origin.hReference1;
    this.hReference2 = origin.hReference2;
    this.hReference3 = origin.hReference3;
    this.hReference4 = origin.hReference4;
    this.hReference5 = origin.hReference5;
    this.hReference6 = origin.hReference6;
    this.hReference7 = origin.hReference7;
    this.hReference8 = origin.hReference8;
    this.hReference9 = origin.hReference9;
    this.hReference10 = origin.hReference10;
    this.dLineNumber = origin.dLineNumber.add(BigDecimal.ONE);
    this.dGlDate = origin.dGlDate;
    this.dDrCrType = origin.dDrCrType;
    this.dAccountCode = origin.dAccountCode;
    this.dBudgetCode = origin.dBudgetCode;
    this.dAmount = origin.dAmount;
    this.dDescription = origin.dDescription;
    this.dDvs = origin.dDvs;
    this.dPssnDept = origin.dPssnDept;
    this.dAccMgmtNbr1 = origin.dAccMgmtNbr1;
    this.dAccMgmtNbr2 = origin.dAccMgmtNbr2;
    this.dAccMgmtNbr3 = origin.dAccMgmtNbr3;
    this.dOccurDate = origin.dOccurDate;
    this.dMaturDate = origin.dMaturDate;
    this.dUnit = origin.dUnit;
    this.dExchgRate = origin.dExchgRate;
    this.dAccRelAmt = origin.dAccRelAmt;
    this.dVatWthTaxType = origin.dVatWthTaxType;
    this.dCstCde = origin.dCstCde;
    this.status = origin.status;
    this.userId = origin.userId;
    this.dateCreated = origin.dateCreated;
    this.dAccMgmtNbr1Type = origin.dAccMgmtNbr1Type;
    this.dAccMgmtNbr2Type = origin.dAccMgmtNbr2Type;
    this.hCurrUnit = origin.hCurrUnit;
    this.dBltDeptTrrSlp = origin.dBltDeptTrrSlp;
    this.hDescription = origin.hDescription;
    this.dCurr = origin.dCurr;
    this.dAmountFr = origin.dAmountFr;
    this.mkOfficeId = origin.mkOfficeId;
    this.mkDeptActCertf = origin.mkDeptActCertf;
    this.mkDateActCertf = origin.mkDateActCertf;
    this.serActCertf = origin.serActCertf;
    this.seqActCertf = origin.seqActCertf;
    this.dFinGdsGrpCde = origin.dFinGdsGrpCde;
    this.dExRateType = origin.dExRateType;
    this.dFromSource = origin.dFromSource;
    this.dSourceId = origin.dSourceId;
    this.dOrgId = origin.dOrgId;
    this.dProjectCode = origin.dProjectCode;
    this.dPoGubun = origin.dPoGubun;
    this.dInputSheetId = origin.dInputSheetId;
    this.dPurkpoId = origin.dPurkpoId;
    this.dChannel1 = origin.dChannel1;
    this.dChannel2 = origin.dChannel2;
    this.dChannel3 = origin.dChannel3;
    this.dItemCode = origin.dItemCode;
    this.dQuantity = origin.dQuantity;
    this.dItemSegment1 = origin.dItemSegment1;
    this.dItemSegment2 = origin.dItemSegment2;
    this.dItemSegment3 = origin.dItemSegment3;
    this.dFundIcmExpnCde = origin.dFundIcmExpnCde;
    this.dTaxType = origin.dTaxType;
    this.dIntRate = origin.dIntRate;
    this.dFinGdsDistType = origin.dFinGdsDistType;
  }

}

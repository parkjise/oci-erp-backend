package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class ApInvoiceInterfaceRequest {
  // Header Fields (H_ prefix)
  private String hMkOfficeId;
  private String hMkDeptPayCertf;
  private String hMkDatePayCertf;
  private BigDecimal hSerPayCertf;
  private String hReqPer;
  private LocalDate hPayHopeDate;
  private String hPayHopeMthd;
  private String hCstPayMthd;
  private String hPayRslnKind;
  private String hRemVndr;
  private String hCusCde;
  private String hMgmtNbr;
  private String hAccCde;
  private BigDecimal hReqAmt;
  private String hCurrUnit;
  private BigDecimal hFrgnCurrAmt;
  private String hCashFlowCde;
  private String hOrgId;
  private String hMakeUserId;
  private String hUserId;
  private LocalDateTime hWrkDate;
  private String hExchangeRateType;
  private BigDecimal hExchangeRate;
  private String hDescription;
  private String hTaxCode;
  private String hPaymentTerms;
  private String hInvoiceNo;
  private String hTaxNo;
  private String hTaxRemark;
  private String hContractNo;
  private String hDocType;
  private String hDocNumber;
  private LocalDate hGlDate;
  private String hPayCusCde;
  private String hPayCertExptnSrc;
  private String hAccMgmtNbr2Type;
  private String hAccMgmtNbr2;
  private String hBrchMatrl;
  private BigDecimal hPaidAmount;
  private BigDecimal hPaidFrgnAmount;
  private BigDecimal hAppliedAmount;
  private BigDecimal hAppliedFrgnAmount;
  private BigDecimal hInvoiceId;
  private String hPssnDept;
  private LocalDate hExchangeDate;

  // Detail Fields (D_ prefix)
  private BigDecimal dSeqPayCertf;
  private String dDrCrType;
  private String dOptNum;
  private String dAccCde;
  private String dBdgtCde;
  private BigDecimal dOccurAmt;
  private BigDecimal dFrgnCurrAmt;
  private String dRem;
  private String dDvs;
  private String dPssnDept;
  private String dAccMgmtNbr1Type;
  private String dAccMgmtNbr1;
  private String dAccMgmtNbr2Type;
  private String dAccMgmtNbr2;
  private String dAccMgmtNbr3Type;
  private String dAccMgmtNbr3;
  private String dFundIcmExpnCde;
  private String dRelCoCde;
  private String dOccurDate;
  private String dMaturDate;
  private String dUnit;
  private BigDecimal dAccRelAmt;
  private String dVatWthTaxType;
  private String dTaxAffrVndr;
  private String dEntExpnYn;
  private String dBdgtLimitYn;
  private String dCstCde;
  private String dFinGdsGrpCde;
  private String dHopeMaturDate;
  private String dCashFlowCde;
  private String dOrgId;
  private String dMakeUserId;
  private String dUserId;
  private LocalDateTime dWrkDate;
  private String dAssetYn;
  private BigDecimal dVatItemAmt;
  private String dVatRegtno;
  private String dRelAccCde;
  private String dProjectCode;
  private String dChannel1;
  private String dChannel2;
  private String dChannel3;
  private String dItemCode;
  private BigDecimal dInvoiceLineId;
  private String dItemSegment1;
  private String dItemSegment2;
  private String dItemSegment3;
  private String dCurrency;
  private String dInCode;
  private String dExpEvd;
  private BigDecimal dIntRate;

  // Common/Others
  private BigDecimal interfaceId;
  private String status;
  private String jobId;
  private String vElecYn;
  private String vExDeductReason;
  private String vVatType;

  // Attributes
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
  private String attribute11;
  private String attribute12;
  private String attribute13;
  private String attribute14;
  private String attribute15;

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
}

package com.ocic.onerp.tr.intrfc.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class TrInterfaceDto {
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
  private BigDecimal dLineNumber;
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
  private String status;
  private String userId;
  private LocalDateTime dateCreated;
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
  private String programId;
  private String terminalId;
}

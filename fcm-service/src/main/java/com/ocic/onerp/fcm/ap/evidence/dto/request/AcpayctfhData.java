package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ACPAYCTFH (지출결의 헤더) Request DTO
 * 근거: ACCT.ACPAYCTFH.csv
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcpayctfhData {

  // 1-10.
  private String mkOfficeId;
  private String mkDeptPayCertf;
  private String mkDatePayCertf;
  private BigDecimal serPayCertf;
  private String dvs;
  private String reqPer;
  private LocalDate payHopeDate;
  private String payHopeMatuDate;
  private String payHopeMthd;
  private String cstPayMthd;

  // 11-20.
  private String payRslnKind;
  private String remVndr;
  private String custno;
  private String mgmtNbr;
  private BigDecimal exchgRate;
  private String accCode;
  private LocalDate fundAckDate;
  private BigDecimal cashAckAmt;
  private BigDecimal chkgAckAmt;
  private BigDecimal billAckAmt;

  // 21-30.
  private BigDecimal frgncAckAmt;
  private String fundEnfcmDate;
  private BigDecimal cashEnfcmAmt;
  private BigDecimal chkgEnfcmAmt;
  private BigDecimal billEnfcmAmt;
  private BigDecimal frgncEnfcmAmt;
  private String chkNbr;
  private String noteNbr;
  private BigDecimal reqAmt;
  private BigDecimal rmtncComis;

  // 31-40.
  private String currUnit;
  private BigDecimal frgnCurrAmt;
  private String payCertExptnSrc;
  private String paySiteDept;
  private String vndrDept;
  private String costCode;
  private String itemCode;
  private String cashFlowCode;
  private LocalDate notePayTrsDate;
  private LocalDate actDate;

  // 41-50.
  private LocalDate payCertfAckDate;
  private LocalDate rfundSlpAckDate;
  private String brchMatrl;
  private String chkDateMatrl;
  private BigDecimal chkNbrMatrl;
  private String bltOfficeId;
  private String bltDeptAckSlp;
  private String bltDateAckSlp;
  private BigDecimal serAckSlp;
  private String bltOfficeIdRfnd;

  // 51-60.
  private String bltDeptRfndSlp;
  private String bltDateRfndSlp;
  private BigDecimal serRfndSlp;
  private String bltOfficeIdTrr;
  private String bltDeptTrrSlp;
  private String bltDateTrrSlp;
  private BigDecimal serTrrSlp;
  private String cstPayReqType;
  private String cstPayCreaYn;
  private String orgId;

  // 61-70.
  private String makeUserId;
  private String userId;
  private LocalDateTime wrkDate;
  private String exchangeRateType;
  private String slipNumber;
  private BigDecimal exchangeRate;
  private BigDecimal paidAmount;
  private BigDecimal paidFrgnAmount;
  private LocalDate paidDate;
  private String description;

  // 71-80.
  private BigDecimal appliedAmount;
  private BigDecimal appliedFrgnAmount;
  private String taxCode;
  private String paymentTerms;
  private String invoiceNo;
  private String taxNo;
  private String taxRemark;
  private String contractNo;
  private String docType;
  private String docNumber;

  // 81-90.
  private LocalDate glDate;
  private String prepayComplete;
  private String accMgmtNbr2Type;
  private String accMgmtNbr2;
  private String closeCalDate;
  private String status;
  private BigDecimal appSeq;
  private String payCusCde;
  private String pssnDept;
  private BigDecimal invoiceId;

  // 91-100. ATTRIBUTE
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

  // 101-110.
  private BigDecimal eatKey;
  private BigDecimal docId;
  private LocalDate exchangeDate;
  private BigDecimal eatKey2;

  // 111-118.
  private BigDecimal docId2;
  private LocalDate cancelDate;
  private LocalDate cancelExDate;
  private String cancelExType;
  private BigDecimal cancelExRate;
  private BigDecimal cancelInvoiceId;
  private String cancelInvoiceNo;
  private BigDecimal accSlpId;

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

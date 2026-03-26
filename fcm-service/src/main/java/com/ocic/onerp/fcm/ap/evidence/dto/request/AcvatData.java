package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ACCT.ACVAT 테이블 DTO
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcvatData {
  private String mkOfficeId;
  private String mkDeptPayCertf;
  private String mkDatePayCertf;
  private BigDecimal serPayCertf;
  private BigDecimal seqPayCertf;
  private String drCrType;
  private String relAccCode;
  private String relAccSubCode;
  private BigDecimal relValue;
  private BigDecimal vat;
  private String billPssnDept;
  private String custno;
  private String coId;
  private String firmName;
  private String prstName;
  private String coAddr;
  private String cntBilIssueDate;
  private String cntBilType;
  private String vatType;
  private BigDecimal prc;
  private BigDecimal qty;
  private BigDecimal amt;
  private String bltOfficeId;
  private String bltDeptAckSlp;
  private String bltDateAckSlp;
  private BigDecimal serAckSlp;
  private BigDecimal seqAckSlp;
  private String orgId;
  private String userId;
  private LocalDateTime wrkDate;
  private String vatNumber;
  private String elecYn;
  private String exDeductReason;
  private String assetYn;
  private String assetReason;
  private String transYn;
  private String dtletcReason;
  private BigDecimal invoiceId;
  private BigDecimal invoiceLineId;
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

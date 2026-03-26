package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ACCO.ACPAYCTFD 테이블 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcpayctfdDto {
  private String mkOfficeId;
  private String mkDeptPayCertf;
  private String mkDatePayCertf;
  private BigDecimal serPayCertf;
  private BigDecimal seqPayCertf;
  private String drCrType;
  private String optNum;
  private String accCode;
  private BigDecimal exchgRate;
  private BigDecimal frgnCurrAmt;
  private BigDecimal occurAmt;
  private String rem;
  private String accMgmtNbr1Type;
  private String accMgmtNbr1;
  private String accMgmtNbr2Type;
  private String accMgmtNbr2;
  private String accMgmtNbr3;
  private String unit;
  private String orgId;
  private String makeUserId;
  private String userId;
  private LocalDateTime wrkDate;
  private LocalDate glDate;
  private String relAccCde;
  private String vatWthTaxType;
  private String taxType;
  private String dvs;
  private String pssnDept;
  private BigDecimal invoiceId;
  private BigDecimal invoiceLineId;
  private String currency;
  private String costCode;
  private String projectCode;
  private String entExpnYn;
  private String expEvd;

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

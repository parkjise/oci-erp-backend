package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ACPAYCTFD (지출결의 라인) Request DTO
 * 근거: ACCT.ACPAYCTFD.csv
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcpayctfdData {

    // 1-10.
    private String mkOfficeId;
    private String mkDeptPayCertf;
    private String mkDatePayCertf;
    private BigDecimal serPayCertf;
    private BigDecimal seqPayCertf;
    private String drCrType;
    private String optNum;
    private String accCode;
    private String bdgtCode;
    private BigDecimal occurAmt;

    // 11-20.
    private BigDecimal frgnCurrAmt;
    private String rem;
    private String dvs;
    private String pssnDept;
    private String accMgmtNbr1Type;
    private String accMgmtNbr1;
    private String accMgmtNbr2Type;
    private String accMgmtNbr2;
    private String accMgmtNbr3Type;
    private String accMgmtNbr3;

    // 21-30.
    private String fundIcmExpnCode;
    private String relCoCode;
    private String occurDate;
    private String maturDate;
    private String unit;
    private BigDecimal exchgRate;
    private BigDecimal accRelAmt;
    private String vatWthTaxType;
    private String taxAffrVndr;
    private String entExpnYn;

    // 31-40.
    private String bdgtLimitYn;
    private String costCode;
    private String finGdsGrpCode;
    private String hopeMaturDate;
    private String cashFlowCode;
    private String trReDept;
    private String trReDate;
    private String bltOfficeId;
    private String bltDeptAckSlp;
    private String bltDateAckSlp;

    // 41-50.
    private BigDecimal serAckSlp;
    private BigDecimal seqAckSlp;
    private String bltOfficeIdRfnd;
    private String bltDeptRfndSlp;
    private String bltDateRfndSlp;
    private BigDecimal serRfndSlp;
    private BigDecimal seqRfndSlp;
    private String bltOfficeIdTrr;
    private String bltDeptTrrSlp;
    private String bltDateTrrSlp;

    // 51-60.
    private BigDecimal serTrrSlp;
    private BigDecimal seqTrrSlp;
    private String orgId;
    private String makeUserId;
    private String userId;
    private LocalDateTime wrkDate;
    private String inCode;
    private String inSlip;
    private String inDate;
    private String inNo;

    // 61-70.
    private BigDecimal inSeq;
    private String taxType;
    private BigDecimal taxAmt;
    private BigDecimal invoiceQty;
    private String kpono;
    private BigDecimal kpoOseq;
    private String prepaidExp;
    private String assetYn;
    private BigDecimal invoicePrice;
    private String faInterface;

    // 71-80.
    private BigDecimal faInterfaceId;
    private LocalDate glDate;
    private BigDecimal expenseHeaderId;
    private String ccInterfaceId;
    private String relAccCde;
    private String projectCode;
    private BigDecimal invoiceId;
    private BigDecimal invoiceLineId;
    private String currency;
    private String channel1;

    // 81-90.
    private String channel2;
    private String channel3;
    private String itemCode;
    private String itemSegment1;
    private String itemSegment2;
    private String itemSegment3;
    private BigDecimal intRate;
    private String attribute1;
    private String attribute2;
    private String attribute3;

    // 91-100.
    private String attribute4;
    private String attribute5;
    private String attribute6;
    private String attribute7;
    private String attribute8;
    private String attribute9;
    private String attribute10;

    // 101-106.
    private String expEvd;
    private BigDecimal appliedAmt;
    private BigDecimal appliedFrgnAmt;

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

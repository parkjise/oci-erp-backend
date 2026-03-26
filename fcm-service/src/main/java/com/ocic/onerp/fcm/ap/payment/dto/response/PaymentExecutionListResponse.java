/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentExecutionListResponse.java (fcm-service)
 * 설명        : 자금집행내역 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "자금집행내역 목록 응답 DTO")
public class PaymentExecutionListResponse {

  // 아래 getter
  private String payDate;

  @Schema(description = "어음번호", example = "")
  private String payNoteNo;

  @Schema(description = "거래처", example = "")
  private String custName;

  @Schema(description = "지급처", example = "")
  private String payCustName;

  @Schema(description = "비고", example = "")
  private String description;

  @Schema(description = "Pay_Id", example = "")
  private BigDecimal paymentId;

  @Schema(description = "Pay group", example = "")
  private String paygroup;

  @Schema(description = "지급계좌", example = "")
  private String acctNbr;

  @Schema(description = "지급금액", example = "")
  private BigDecimal enteredAmt;

  @Schema(description = "지급금액(환산)", example = "")
  private BigDecimal accountedAmt;

  private BigDecimal docId;

  private BigDecimal eatKey;

  @Schema(description = "ORG_NAME", example = "")
  private String orgName;

  @Schema(description = "CURR", example = "KRW")
  private String curr;

  @Schema(description = "일자 From", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dateFr;

  // 아래 getter
  private LocalDate dateTo;

  private String cstPayMthd;

  private BigDecimal noidx;

  // 아래 getter
  private String invGlDate;

  private String paymentTerms;

  private String custValue;

  private String type;

  private BigDecimal trAccSlpId;

  private String cdStatus;

  @Schema(description = "전자결재", example = "")
  private String appStatusName;

  // -----------------------------

  @JsonIgnore
  private String idSeg01;

  @JsonIgnore
  private String idSeg02;

  @JsonIgnore
  private String idSeg03;

  @JsonIgnore
  private BigDecimal idSeg04;

  @JsonIgnore
  private BigDecimal idSeg05;

  // -----------------------------

  @Schema(description = "지급일자", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getPayDate() {
    if (this.payDate == null) {
      return null;
    }
    return LocalDate.parse(this.payDate, DateTimeFormatter.BASIC_ISO_DATE);
  }


  @Schema(description = "일자 To", example = "2025-12-31")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getDateTo() {
    if (this.dateTo == null) {
      return null;
    }
    return this.dateTo.minusDays(1L);
  }

  @Schema(description = "현재시각", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  public LocalDateTime getPDate() {
    return LocalDateTime.now();
  }

  @Schema(description = "거래처(10자)", example = "")
  public String getCustNameA() {
    if ("AP".equals(this.type)) {
      if (this.custName == null) {
        return null;
      }
      return (this.custName.length() <= 10) ? this.custName : this.custName.substring(0, 10);
    } else {
      return null;
    }
  }

  @Schema(description = "지급처(10자)", example = "")
  public String getPayCustA() {
    if ("AP".equals(this.type)) {
      if (this.payCustName == null) {
        return null;
      }
      return (this.payCustName.length() <= 10) ? this.payCustName : this.payCustName.substring(0, 10);
    } else {
      return null;
    }
  }

  @Schema(description = "지결일", example = "2025-12-31")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getInvGlDate() {
    if (this.invGlDate == null) {
      return null;
    }
    return LocalDate.parse(this.invGlDate, DateTimeFormatter.BASIC_ISO_DATE);
  }

  public String getUniqueId() {
    if ("AP".equals(this.type)) {
      return String.format(
          "%s-%s-%s-%s-%s-%s",
          this.type,
          this.paymentId.toPlainString(),
          this.idSeg01,
          this.idSeg02,
          this.idSeg03,
          this.idSeg04.toPlainString()
      );
    } else {
      return String.format(
          "%s-%s-%s-%s-%s-%s-%s",
          this.type,
          this.paymentId.toPlainString(),
          this.idSeg01,
          this.idSeg02,
          this.idSeg03,
          this.idSeg04.toPlainString(),
          this.idSeg05.toPlainString()
      );
    }
  }

  // -----------------------------

}

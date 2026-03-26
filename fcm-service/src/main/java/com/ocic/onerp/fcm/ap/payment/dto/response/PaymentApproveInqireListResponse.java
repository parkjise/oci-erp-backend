/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentApproveInqireListResponse.java (fcm-service)
 * 설명        : 자금승인내역 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.06 : 윤동수 (최초 작성)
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
@Schema(description = "자금승인내역 목록 응답 DTO")
public class PaymentApproveInqireListResponse {

  @Schema(description = "지급처", example = "")
  private String payCustName;

  @Schema(description = "거래처", example = "")
  private String custName;

  // 아래 getter
  private String payHopeDate;

  @Schema(description = "전자결재", example = "")
  private String appStatusName;

  @Schema(description = "사업장", example = "")
  private String orgId;

  @Schema(description = "ORG_NAME", example = "")
  private String orgName;

  @Schema(description = "부서", example = "")
  private String dept;

  @Schema(description = "지급방법", example = "")
  private String cstPayMthd;

  // 아래 getter
  private String glDate;

  @Schema(description = "지급조건", example = "")
  private String paymentTerms;

  @Schema(description = "적요", example = "")
  private String description;

  // 아래 getter
  private String invoiceNo;

  @Schema(description = "지급액(외화)", example = "")
  private BigDecimal frgnCurrAmt;

  @Schema(description = "지급액(원화)", example = "")
  private BigDecimal reqAmt;

  @Schema(description = "Disp Amt", example = "")
  private BigDecimal dispAmt;

  @Schema(description = "CURR", example = "KRW")
  private String curr;

  @Schema(description = "일자 From", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dateFr;

  // 아래 getter
  private LocalDate dateTo;

  private BigDecimal invoiceId;

  private BigDecimal docId;

  private BigDecimal eatKey;

  private BigDecimal noidx;

  private String userName;

  private String custValue;

  private String type;

  private BigDecimal trAccSlpId;

  private String cdStatus;

  private String paygroup;

  // -----------------------------

  @JsonIgnore
  private BigDecimal invoiceNoSeg01;

  @JsonIgnore
  private BigDecimal invoiceNoSeg02;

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

  @Schema(description = "지급예정일", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getPayHopeDate() {
    if (this.payHopeDate == null) {
      return null;
    }
    return LocalDate.parse(this.payHopeDate, DateTimeFormatter.BASIC_ISO_DATE);
  }

  @Schema(description = "지출결의번호", example = "")
  public String getInvoiceNo() {
    if ("AP".equals(this.type)) {
      return this.invoiceNo;
    } else {
      return String.format(
          "%s-%s-%s",
          this.type,
          this.invoiceNoSeg01.toPlainString(),
          this.invoiceNoSeg02.toPlainString()
      );
    }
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

  @Schema(description = "회계일자", example = "2025-12-31")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getGlDate() {
    if (this.glDate == null) {
      return null;
    }
    return LocalDate.parse(this.glDate, DateTimeFormatter.BASIC_ISO_DATE);
  }

  public String getUniqueId() {
    if ("AP".equals(this.type)) {
      return String.format(
          "%s-%s-%s-%s-%s",
          this.type,
          this.idSeg01,
          this.idSeg02,
          this.idSeg03,
          this.idSeg04.toPlainString()
      );
    } else {
      return String.format(
          "%s-%s-%s-%s-%s-%s",
          this.type,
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

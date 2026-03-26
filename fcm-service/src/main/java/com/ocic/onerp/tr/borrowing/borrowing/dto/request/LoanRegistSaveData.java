/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanRegistSaveData.java (fcm-service)
 * 설명        : 차입금 입력 헤더 저장 데이터 DTO
 * 변경이력    :
 * - 2026.03.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "차입금 입력 헤더 저장 데이터 DTO")
public class LoanRegistSaveData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "ID", example = "1")
  private BigDecimal loanMasterId;

  @Schema(description = "차입금번호", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String loanMasterNumber;

  @Schema(description = "차입금명", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String loanName;

  @Schema(description = "상태", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String loanStatus;

  @Schema(description = "차입금계정", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String masterAcct;

  @Schema(description = "장기여부", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "floatingYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String floatingYn;

  @Schema(description = "종류", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String masterKind;

  @Schema(description = "화폐", example = "KRW")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String currency;

  @Schema(description = "환율", example = "")
  private BigDecimal exchangeRate;

  @Schema(description = "차입금액", example = "")
  private BigDecimal loanAmount;

  @JsonIgnore
  public BigDecimal getLoanAmountKrw() {
    BigDecimal origin = this.loanAmount;
    if (origin == null) {
      origin = BigDecimal.ZERO;
    }
    if ("KRW".equals(this.currency)) {
      return origin;
    }
    BigDecimal exchangeRate = this.exchangeRate;
    if (exchangeRate == null || exchangeRate.compareTo(BigDecimal.ZERO) == 0) {
      exchangeRate = BigDecimal.ONE;
    }
    return origin.multiply(exchangeRate);
  }

  @Schema(description = "약정금액", example = "")
  private BigDecimal loanContractAmount;

  @JsonIgnore
  public BigDecimal getLoanContractAmountKrw() {
    BigDecimal origin = this.loanContractAmount;
    if (origin == null) {
      origin = BigDecimal.ZERO;
    }
    if ("KRW".equals(this.currency)) {
      return origin;
    }
    BigDecimal exchangeRate = this.exchangeRate;
    if (exchangeRate == null || exchangeRate.compareTo(BigDecimal.ZERO) == 0) {
      exchangeRate = BigDecimal.ONE;
    }
    return origin.multiply(exchangeRate);
  }

  @Schema(description = "시작일", example = "2025-01-01")
  @ISODate(message = "loanDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String loanDate;

  @JsonIgnore
  public LocalDate getDateLoanDate() {
    if (this.loanDate == null) {
      return null;
    }
    return LocalDate.parse(this.loanDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "만기일", example = "2025-12-31")
  @ISODate(message = "matureDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String matureDate;

  @JsonIgnore
  public LocalDate getDateMatureDate() {
    if (this.matureDate == null) {
      return null;
    }
    return LocalDate.parse(this.matureDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "거래처", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String custNo;

  @Schema(description = "차입구분", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String lender;

  @Schema(description = "은행", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String bankCode;

  @Schema(description = "은행계좌번호", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String bankAccNbr;

  @Schema(description = "부서", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String deptCode;

  @Schema(description = "외화여부", example = "N")
  @Pattern(regexp = "^([NY])$", message = "foreignCurrYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String foreignCurrYn;

  @Schema(description = "환율일", example = "2025-01-01")
  @ISODate(message = "exchangeDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String exchangeDate;

  @JsonIgnore
  public LocalDate getDateExchangeDate() {
    if (this.exchangeDate == null) {
      return null;
    }
    return LocalDate.parse(this.exchangeDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "환율Type", example = "User")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String exchangeType;

  @Schema(description = "적요", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String remark;

  @Schema(description = "상환시작일", example = "2025-01-01")
  @ISODate(message = "refundBeginDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String refundBeginDate;

  @JsonIgnore
  public LocalDate getDateRefundBeginDate() {
    if (this.refundBeginDate == null) {
      return null;
    }
    return LocalDate.parse(this.refundBeginDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "상환주기(개월)", example = "")
  private BigDecimal refundCycle;

  @Schema(description = "상황건수", example = "")
  private BigDecimal refundCount;

  @Schema(description = "상환금액", example = "")
  private BigDecimal unitRefundAmount;

  @JsonIgnore
  public BigDecimal getUnitRefundAmountKrw() {
    BigDecimal origin = this.unitRefundAmount;
    if (origin == null) {
      origin = BigDecimal.ZERO;
    }
    if ("KRW".equals(this.currency)) {
      return origin;
    }
    BigDecimal exchangeRate = this.exchangeRate;
    if (exchangeRate == null || exchangeRate.compareTo(BigDecimal.ZERO) == 0) {
      exchangeRate = BigDecimal.ONE;
    }
    return origin.multiply(exchangeRate);
  }

  @Schema(description = "지급이자 시작일", example = "2025-01-01")
  @ISODate(message = "paymentBeginDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String paymentBeginDate;

  @JsonIgnore
  public LocalDate getDatePaymentBeginDate() {
    if (this.paymentBeginDate == null) {
      return null;
    }
    return LocalDate.parse(this.paymentBeginDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "지급이자 주기(개월)", example = "")
  private BigDecimal paymentCycle;

  @Schema(description = "이자건수", example = "")
  private BigDecimal paymentCount;

  @Schema(description = "선/후급", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String paymentType;

  @Schema(description = "이자율(%)", example = "")
  private BigDecimal interestRate;

  @Schema(description = "단/복리", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String interestType;

  @Schema(description = "일/월할", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String interestMethod;

  @Schema(description = "기간산정", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String periodType;

  @Schema(description = "년일수", example = "")
  @Pattern(regexp = "^(\\d+)$", message = "daysPerYearString: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String daysPerYearString;

  @JsonIgnore
  public BigDecimal getDaysPerYear() {
    if (this.daysPerYearString == null) {
      return null;
    }
    return new BigDecimal(this.daysPerYearString);
  }

  @Schema(description = "차입금 유동성계정", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String masterFloatingAcct;

  @Schema(description = "차입입금계좌", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String inAccNbr;

  @Schema(description = "이자출금계좌", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String outIntAccNbr;

  @Schema(description = "상환출금계좌", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String outEndAccNbr;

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

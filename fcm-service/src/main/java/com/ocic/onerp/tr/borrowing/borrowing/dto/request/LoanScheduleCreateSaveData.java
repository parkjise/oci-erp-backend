/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanScheduleCreateSaveData.java (fcm-service)
 * 설명        : 차입금 상세일정 저장 데이터 DTO
 * 변경이력    :
 * - 2026.03.13 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@Schema(description = "차입금 상세일정 저장 데이터 DTO")
public class LoanScheduleCreateSaveData implements Comparable<LoanScheduleCreateSaveData> {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "차입금(헤더) ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "loanMasterId: 필수 입력 항목입니다.")
  private BigDecimal loanMasterId;

  @Schema(description = "스케쥴 ID", example = "1")
  private BigDecimal loanScheduleId;

  @Schema(description = "스케쥴 순번", example = "1")
  private BigDecimal loanScheduleNum;

  @Schema(description = "일자", example = "2025-01-01")
  @ISODate(message = "scheduleDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String scheduleDate;

  @JsonIgnore
  public LocalDate getDateScheduleDate() {
    if (this.scheduleDate == null) {
      return null;
    }
    return LocalDate.parse(this.scheduleDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "종류", example = "2")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String scheduleType;

  @Schema(description = "통화", example = "KRW")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String currency;

  @Schema(description = "환율", example = "1")
  private BigDecimal exchangeRate;

  @Schema(description = "차변(발생)")
  private BigDecimal amountDebit;

  @Schema(description = "차변(환산)")
  private BigDecimal amountDebitKrw;

  @Schema(description = "대변(발생)")
  private BigDecimal amountCredit;

  @Schema(description = "대변(환산)")
  private BigDecimal amountCreditKrw;

  @Schema(description = "이자율")
  private BigDecimal interestRate;

  @Schema(description = "이자(발생)")
  private BigDecimal principal;

  @Schema(description = "이자(환산)")
  private BigDecimal principalKrw;

  @Schema(description = "기간(From)", example = "2025-01-01")
  @ISODate(message = "beginDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String beginDate;

  @JsonIgnore
  public LocalDate getDateBeginDate() {
    if (this.beginDate == null) {
      return null;
    }
    return LocalDate.parse(this.beginDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "기간(To)", example = "2025-01-31")
  @ISODate(message = "endDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String endDate;

  @JsonIgnore
  public LocalDate getDateEndDate() {
    if (this.endDate == null) {
      return null;
    }
    return LocalDate.parse(this.endDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "일수")
  private BigDecimal days;

  @Schema(description = "미지급(발생)")
  private BigDecimal settlementAmount;

  @Schema(description = "미지급(환산)")
  private BigDecimal settlementAmountKrw;

  @Schema(description = "출금계좌")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String outAcctNbr;

  @Schema(description = "입금계좌")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String inAcctNbr;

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

  @Override
  public int compareTo(LoanScheduleCreateSaveData other) {
    int compareMasterId = this.loanMasterId.compareTo(other.loanMasterId);
    if (compareMasterId != 0) {
      return compareMasterId;
    }
    BigDecimal thisScheduleNum = this.loanScheduleNum;
    if (thisScheduleNum == null) {
      thisScheduleNum = BigDecimal.ZERO;
    }
    BigDecimal otherScheduleNum = other.loanScheduleNum;
    if (otherScheduleNum == null) {
      otherScheduleNum = BigDecimal.ZERO;
    }
    return thisScheduleNum.compareTo(otherScheduleNum);
  }

}

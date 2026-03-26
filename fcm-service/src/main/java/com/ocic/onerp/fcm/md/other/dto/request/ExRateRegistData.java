/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistData.java (fcm-service)
 * 설명        : 환율 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.hibernate.validator.constraints.Length;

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
@Schema(description = "환율 등록 데이터 DTO")
public class ExRateRegistData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "환율일자", example = "2025-01-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "dateF: 필수 입력 항목입니다.")
  @ISODate(message = "dateF: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String curDate;
  
  @Schema(description = "통화", example = "USD", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "cur: 필수 입력 항목입니다.")
  @Length(max = 3, message = "cur: 최대 3자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cur;
  
  @Schema(description = "환율", example = "1300.50")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "exchg: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String exchg;
  
  @Schema(description = "환율", example = "1.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "exchgIn: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String exchgIn;

  @Schema(description = "환율(달러기준)", example = "1.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "antiUsd: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String antiUsd;

  @Schema(description = "환율변동", example = "0.50")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "exchgChg: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String exchgChg;
  
  @Schema(description = "전신환매도율", example = "1305.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "remitOutRate: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String remitOutRate;

  @Schema(description = "전신환매입율", example = "1295.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "remitInRate: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String remitInRate;
  
  @Schema(description = "현찰매도율", example = "1310.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "cashOutRate: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cashOutRate;
  
  @Schema(description = "현찰매입율", example = "1290.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "cashInRate: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cashInRate;
  
  @Schema(description = "일람출금율", example = "1300.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "viewRate: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String viewRate;
  
  @Schema(description = "TC매도율", example = "1302.00")
  @Pattern(regexp = "^(\\d+\\.?\\d*)$", message = "tcOutRate: 정수 혹은 소수여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String tcOutRate;
  
  @Schema(description = "속성1", example = "")
  private String attribute1;
  
  @Schema(description = "속성2", example = "")
  private String attribute2;
  
  @Schema(description = "속성3", example = "")
  private String attribute3;
  
  @Schema(description = "속성4", example = "")
  private String attribute4;
  
  @Schema(description = "속성5", example = "")
  private String attribute5;
  
  @Schema(description = "속성6", example = "")
  private String attribute6;
  
  @Schema(description = "속성7", example = "")
  private String attribute7;
  
  @Schema(description = "속성8", example = "")
  private String attribute8;
  
  @Schema(description = "속성9", example = "")
  private String attribute9;
  
  @Schema(description = "속성10", example = "")
  private String attribute10;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  @Builder.Default
  private String programId = "FCM-SERVICE";

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    if (this.programId == null) {
      return "FCM-SERVICE";
    }
    return this.programId;
  }

  // ------------------------------

  @JsonIgnore
  public LocalDate getDateCurDate() {
    if (this.curDate == null) {
      return null;
    }
    return LocalDate.parse(this.curDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public BigDecimal getDecimalExchg() {
    if (this.exchg == null) {
      return null;
    }
    return new BigDecimal(this.exchg);
  }

  @JsonIgnore
  public BigDecimal getDecimalExchgIn() {
    if (this.exchgIn == null) {
      return null;
    }
    return new BigDecimal(this.exchgIn);
  }

  @JsonIgnore
  public BigDecimal getDecimalAntiUsd() {
    if (this.antiUsd == null) {
      return null;
    }
    return new BigDecimal(this.antiUsd);
  }

  @JsonIgnore
  public BigDecimal getDecimalExchgChg() {
    if (this.exchgChg == null) {
      return null;
    }
    return new BigDecimal(this.exchgChg);
  }

  @JsonIgnore
  public BigDecimal getDecimalRemitOutRate() {
    if (this.remitOutRate == null) {
      return null;
    }
    return new BigDecimal(this.remitOutRate);
  }

  @JsonIgnore
  public BigDecimal getDecimalRemitInRate() {
    if (this.remitInRate == null) {
      return null;
    }
    return new BigDecimal(this.remitInRate);
  }

  @JsonIgnore
  public BigDecimal getDecimalCashOutRate() {
    if (this.cashOutRate == null) {
      return null;
    }
    return new BigDecimal(this.cashOutRate);
  }

  @JsonIgnore
  public BigDecimal getDecimalCashInRate() {
    if (this.cashInRate == null) {
      return null;
    }
    return new BigDecimal(this.cashInRate);
  }

  @JsonIgnore
  public BigDecimal getDecimalViewRate() {
    if (this.viewRate == null) {
      return null;
    }
    return new BigDecimal(this.viewRate);
  }

  @JsonIgnore
  public BigDecimal getDecimalTcOutRate() {
    if (this.tcOutRate == null) {
      return null;
    }
    return new BigDecimal(this.tcOutRate);
  }
}

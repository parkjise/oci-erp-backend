package com.ocic.onerp.tr.borrowing.borrowing.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;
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
public class LoanRegistSearchRequest {

  @Schema(description = "사무소ID", example = "OSE")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "검색어", example = "장기")
  @StringTrimAndReplcEtyToNull
  private String asKeyword;

  @JsonIgnore
  public String getLikeAsKeyword() {
    if (this.asKeyword == null) {
      return null;
    }
    return "%" + this.asKeyword + "%";
  }

  @Schema(description = "헤더 Unique 필드", example = "201601310001")
  @StringTrimAndReplcEtyToNull
  private String asMasterNo;

  @Schema(description = "일자 구분 (Y: 차입일, N: 만기일)", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "asDateType: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateType;

  @Schema(description = "일자 From", example = "2025-12-01")
  @ISODate(message = "asFrDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asFrDate;

  @JsonIgnore
  public LocalDate getDateAsFrDate() {
    if (this.asFrDate == null) {
      return null;
    }
    return LocalDate.parse(this.asFrDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "일자 To", example = "2025-12-31")
  @ISODate(message = "asToDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asToDate;

  @JsonIgnore
  public LocalDate getDateAsToDate() {
    if (this.asToDate == null) {
      return null;
    }
    return LocalDate.parse(this.asToDate, DateTimeFormatter.ISO_LOCAL_DATE)
        .plusDays(1L);
  }

  @Schema(description = "상태 (1: 진행, 2: 중도, 3: 만기)", example = "1")
  @StringTrimAndReplcEtyToNull
  private String asStatus;

  @Schema(description = "통화", example = "KRW")
  @StringTrimAndReplcEtyToNull
  private String asCurr;

  @JsonIgnore
  private BigDecimal asLoanMasterId;

}

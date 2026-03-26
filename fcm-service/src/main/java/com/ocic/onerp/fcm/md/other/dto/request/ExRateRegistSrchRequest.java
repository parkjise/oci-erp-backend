/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistSrchRequest.java (fcm-service)
 * 설명        : 환율 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.time.LocalDate;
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
@Schema(description = "환율 등록 검색 요청 DTO")
public class ExRateRegistSrchRequest {

  @Schema(description = "조회시작일자", example = "2025-01-01")
  @ISODate(message = "asDateFrom: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asDateFrom;
  
  @Schema(description = "조회종료일자", example = "2025-01-31")
  @ISODate(message = "asDateFrom: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asDateTo;
  
  @Schema(description = "통화", example = "USD")
  private String asCurrency;
  
  @Schema(description = "복사원본일자", example = "2025-01-01")
  @ISODate(message = "asCopyFr: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asCopyFr;

  @Schema(description = "복사대상일자", example = "2025-02-01")
  @ISODate(message = "asCopyTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asCopyTo;

  // ------------------------------

  @JsonIgnore
  public LocalDate getDateAsDateFrom() {
    if (this.asDateFrom == null) {
      return null;
    }
    return LocalDate.parse(this.asDateFrom, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateNextdayOfAsDateTo() {
    if (this.asDateTo == null) {
      return null;
    }
    return LocalDate.parse(this.asDateTo, DateTimeFormatter.ISO_LOCAL_DATE).plusDays(1);
  }

  @JsonIgnore
  public LocalDate getDateAsCopyTo() {
    if (this.asCopyTo == null) {
      return null;
    }
    return LocalDate.parse(this.asCopyTo, DateTimeFormatter.ISO_LOCAL_DATE);
  }
}

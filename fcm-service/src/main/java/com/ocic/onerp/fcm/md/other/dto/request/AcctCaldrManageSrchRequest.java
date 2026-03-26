/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageSrchRequest.java (fcm-service)
 * 설명        : 회계달력 관리 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.Month;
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
@Schema(description = "회계달력 관리 검색 요청 DTO")
public class AcctCaldrManageSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "기준일자", example = "2025-12-01")
  @ISODate(message = "asStndDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asStndDate;

  /*
    2월 29일 처럼 윤달 관련 날짜가
    음력에는 존재하나 양력에 없는 년도의 경우,
    예외가 발생할 수 있으므로 문자열 그대로를 사용.
   */
  @Schema(description = "기초일자", example = "2025-12-01")
  @Pattern(regexp = "^(\\d{4}-\\d{2}-\\d{2})$", message = "asBasicDate: ISO-8601(yyyy-MM-dd) 형식이어야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asBasicDate;

  // -----------------------------

  @JsonIgnore
  private String transCalendarId;

  @JsonIgnore
  public LocalDate getDateAsStndDate() {
    if (this.asStndDate == null) {
      return null;
    }
    return LocalDate.parse(this.asStndDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getToDate() {
    if (this.asStndDate == null) {
      return null;
    }
    return LocalDate
        .of(this.getDateAsStndDate().getYear(), Month.JANUARY, 1)
        .plusYears(1L);
  }

  @JsonIgnore
  public String getBasicIsoDateStrAsBasicDate() {
    if (this.asBasicDate == null) {
      return null;
    }
    return this.asBasicDate.replaceAll("-", "");
  }
}

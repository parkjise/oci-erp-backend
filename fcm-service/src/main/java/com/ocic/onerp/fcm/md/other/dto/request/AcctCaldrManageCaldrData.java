/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageService.java (fcm-service)
 * 설명        : 회계달력 관리 달력 데이터 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageRestdeListResponse;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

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
@Schema(description = "회계달력 관리 달력 데이터 DTO")
public class AcctCaldrManageCaldrData {
  
  @Schema(description = "달력ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "transCalendarId: 필수 입력 항목입니다.")
  private String transCalendarId;

  @Schema(description = "일자", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "transDate: 필수 입력 항목입니다.")
  @ISODate(message = "transDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String transDate;
  
  @Schema(description = "영업일여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "businessDayFlag: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "businessDayFlag: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String businessDayFlag;
  
  @Schema(description = "비고", example = "비고")
  private String remark;

  @JsonIgnore
  private String dayOfWeek;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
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
  public LocalDate getDateTransDate() {
    if (this.transDate == null) {
      return null;
    }
    return LocalDate.parse(this.transDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  // ------------------------------

  public AcctCaldrManageCaldrData(
      String transCalendarId,
      LocalDate transDate,
      AcctCaldrManageRestdeListResponse holidayOrNull) {
    this.transCalendarId = transCalendarId;
    this.transDate = transDate
        .format(DateTimeFormatter.ISO_LOCAL_DATE);
    DayOfWeek dayOfWeek = transDate.getDayOfWeek();
    this.dayOfWeek = dayOfWeek
        .getDisplayName(TextStyle.NARROW, Locale.KOREAN);
    if (holidayOrNull != null) {
      this.businessDayFlag = "N";
      this.remark = holidayOrNull.getOffDateName();
    } else {
      if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
        this.businessDayFlag = "N";
      } else {
        this.businessDayFlag = "Y";
      }
    }
  }
}

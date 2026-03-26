/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageRestdeData.java (fcm-service)
 * 설명        : 회계달력 관리 휴일 데이터 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "회계달력 관리 휴일 데이터 DTO")
public class AcctCaldrManageRestdeData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "달력ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "transCalendarId: 필수 입력 항목입니다.")
  private String transCalendarId;

  @Schema(description = "기존휴무일", example = "2025-12-25")
  @ISODate(message = "oriOffDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String oriOffDate;

  @Schema(description = "기존기초일", example = "2025-12-25")
  @Pattern(regexp = "^(\\d{4}-\\d{2}-\\d{2})$", message = "oriBasicDate: ISO-8601(yyyy-MM-dd) 형식이어야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String oriBasicDate;

  @Schema(description = "기존기초양음력(1: 양력 / 2: 음력)", example = "1")
  @Pattern(regexp = "^([12])$", message = "solarLunarType: 1/2 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String oriSolarLunarType;
  
  @Schema(description = "휴무일", example = "2025-12-25")
  @ISODate(message = "offDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String offDate;

  @Schema(description = "기초일", example = "2025-12-25")
  @Pattern(regexp = "^(\\d{4}-\\d{2}-\\d{2})$", message = "basicDate: ISO-8601(yyyy-MM-dd) 형식이어야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String basicDate;
  
  @Schema(description = "기초양음력(1: 양력 / 2: 음력)", example = "1")
  @Pattern(regexp = "^([12])$", message = "solarLunarType: 1/2 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String solarLunarType;

  @Schema(description = "휴무일명", example = "성탄절")
  private String offDateName;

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
  public LocalDate getDateOriOffDate() {
    if (this.oriOffDate == null) {
      return null;
    }
    return LocalDate.parse(this.oriOffDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateOffDate() {
    if (this.offDate == null) {
      return null;
    }
    return LocalDate.parse(this.offDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  /*
    basicDate는
    2월 29일 처럼 윤달 관련 날짜가
    음력에는 존재하나 양력에 없는 년도의 경우,
    예외가 발생할 수 있으므로 문자열 그대로를 사용.
   */
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistData.java (fcm-service)
 * 설명        : 회계기간 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDateTime;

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
@Schema(description = "회계기간 등록 데이터 DTO")
public class AcctPdRegistData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;
  
  @Schema(description = "회계연도", example = "2025", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "accYear: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d{4})$", message = "accYear: 4자리 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accYear;
  
  @Schema(description = "기간순번", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "periodNum: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d+)$", message = "periodNum: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String periodNum;
  
  @Schema(description = "기간명", example = "2025-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "periodName: 필수 입력 항목입니다.")
  private String periodName;
  
  @Schema(description = "회계월도", example = "01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "accMonth: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d{2})$", message = "accMonth: 2자리 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accMonth;
  
  @Schema(description = "시작일자", example = "2025-01-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "dateF: 필수 입력 항목입니다.")
  @ISODate(message = "dateF: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String dateF;
  
  @Schema(description = "종료일자", example = "2025-01-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "dateT: 필수 입력 항목입니다.")
  @ISODate(message = "dateT: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String dateT;
  
  @Schema(description = "결산여부", example = "N", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "adjustFlag: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "adjustFlag: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String adjustFlag;
  
  @Schema(description = "실제회계년도", example = "2025", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "realYear: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d{4})$", message = "realYear: 4자리 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String realYear;
  
  @Schema(description = "실제월도", example = "01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "realMth: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d{2})$", message = "realMth: 2자리 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String realMth;
  
  @Schema(description = "분기", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "quarter: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d+)$", message = "quarter: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String quarter;
  
  @Schema(description = "반기", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "halfYearly: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d+)$", message = "halfYearly: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String halfYearly;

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
  public Long getLongPeriodNum() {
    if (this.periodNum == null) {
      return null;
    }
    return Long.valueOf(this.periodNum);
  }

  @JsonIgnore
  public Long getLongQuarter() {
    if (this.quarter == null) {
      return null;
    }
    return Long.valueOf(this.quarter);
  }

  @JsonIgnore
  public Long getLongHalfYearly() {
    if (this.halfYearly == null) {
      return null;
    }
    return Long.valueOf(this.halfYearly);
  }

  @JsonIgnore
  public String getBasicIsoDateF() {
    if (this.dateF == null) {
      return null;
    }
    return this.dateF.replaceAll("-", "");
  }

  @JsonIgnore
  public String getBasicIsoDateT() {
    if (this.dateT == null) {
      return null;
    }
    return this.dateT.replaceAll("-", "");
  }
}

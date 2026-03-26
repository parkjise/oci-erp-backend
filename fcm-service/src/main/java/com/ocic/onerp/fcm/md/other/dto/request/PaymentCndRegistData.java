/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCndRegistData.java (fcm-service)
 * 설명        : 지급조건 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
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

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "지급조건 등록 데이터 DTO")
public class PaymentCndRegistData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;
  
  @Schema(description = "지급조건코드", example = "급여_익월25일", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "termsCode: 필수 입력 항목입니다.")
  private String termsCode;
  
  @Schema(description = "지급조건명", example = "급여_익월25일")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String termsName;
  
  @Schema(description = "구분 (A: AR, B: AP, C: CM)", example = "A")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String termsType;
  
  @Schema(description = "기준일자", example = "15")
  @Pattern(regexp = "^(\\d+)$", message = "cutOfDate: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cutOfDate;
  
  @Schema(description = "말일여부", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "monthOfLast: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String monthOfLast;

  @Schema(description = "공휴일지급구분 (S: 당일, N: 익일, P: 이전)", example = "S", requiredMode = Schema.RequiredMode.REQUIRED)
  @Pattern(regexp = "^([NPS])$", message = "holidayPayType: S/N/P 중 하나여야 합니다.")
  private String holidayPayType;
  
  @Schema(description = "+월수", example = "1")
  @Pattern(regexp = "^(\\d+)$", message = "monthForword: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String monthForword;
  
  @Schema(description = "+일수(+월수후)", example = "10")
  @Pattern(regexp = "^(\\d+)$", message = "dayOfMonth: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String dayOfMonth;
  
  @Schema(description = "특정일", example = "15")
  @Pattern(regexp = "^(\\d+)$", message = "dateForword: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String dateForword;
  
  @Schema(description = "+일수", example = "5")
  @Pattern(regexp = "^(\\d+)$", message = "days: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String days;
  
  @Schema(description = "어음만기일수", example = "30")
  @Pattern(regexp = "^(\\d+)$", message = "noteDueDays: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String noteDueDays;
  
  @Schema(description = "사용여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @Pattern(regexp = "^([NY])$", message = "useYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String useYn;
  
  @Schema(description = "정렬순서", example = "1")
  @Pattern(regexp = "^(\\d+)$", message = "orderSeq: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String orderSeq;
  
  @Schema(description = "종료일자", example = "2025-12-31")
  @ISODate(message = "endDateActive: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String endDateActive;
  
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
  
  @Schema(description = "구코드ID", example = "")
  private String oldTermsCode;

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
  public LocalDate getDateEndDateActive() {
    if (this.endDateActive == null) {
      return null;
    }
    return LocalDate.parse(this.endDateActive, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public Long getLongCutOfDate() {
    if (this.cutOfDate == null) {
      return null;
    }
    return Long.valueOf(this.cutOfDate);
  }

  @JsonIgnore
  public Long getLongMonthForword() {
    if (this.monthForword == null) {
      return null;
    }
    return Long.valueOf(this.monthForword);
  }

  @JsonIgnore
  public Long getLongDateForword() {
    if (this.dateForword == null) {
      return null;
    }
    return Long.valueOf(this.dateForword);
  }

  @JsonIgnore
  public Long getLongDays() {
    if (this.days == null) {
      return null;
    }
    return Long.valueOf(this.days);
  }

  @JsonIgnore
  public Long getLongDayOfMonth() {
    if (this.dayOfMonth == null) {
      return null;
    }
    return Long.valueOf(this.dayOfMonth);
  }

  @JsonIgnore
  public Long getLongNoteDueDays() {
    if (this.noteDueDays == null) {
      return null;
    }
    return Long.valueOf(this.noteDueDays);
  }

  @JsonIgnore
  public Long getLongOrderSeq() {
    if (this.orderSeq == null) {
      return null;
    }
    return Long.valueOf(this.orderSeq);
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessSrchRequest.java (fcm-service)
 * 설명        : 고정자산 대체처리 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.14 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "고정자산 대체처리 검색 요청 DTO")
public class FAReplcProcessSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asOfficeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "사업장", example = "HO", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asOrgId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "기간 From", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asFrDate: 필수 입력 항목입니다.")
  @ISODate(message = "asFrDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asFrDate;

  @Schema(description = "기간 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asToDate: 필수 입력 항목입니다.")
  @ISODate(message = "asToDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asToDate;

  // B 입력은 기존 기능이 아니라 새로 개발 중이라 알 수 없는 부분.
//  @Schema(description = "등재여부(Y: 등재, N: 미등재, B: 병합)", example = "N")
  @Schema(description = "등재여부(Y: 등재, N: 미등재)", example = "N")
//  @Pattern(regexp = "^([BNY])$", message = "asIoChk: Y/N/B 중 하나여야 합니다.")
  @Pattern(regexp = "^([NY])$", message = "asIoChk: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asIoChk;

  @Schema(description = "Project Code", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asProjectCode;

  @Schema(description = "병합", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asMergedCode;

  // ------------------------------

  @JsonIgnore
  public String getBasicIsoDateStringAsFrDate() {
    if (this.asFrDate == null) {
      return null;
    }
    return this.asFrDate.replaceAll("-", "");
  }

  @JsonIgnore
  public String getBasicIsoDateStringAsToDate() {
    if (this.asToDate == null) {
      return null;
    }
    return this.asToDate.replaceAll("-", "");
  }

  @JsonIgnore
  public LocalDate getDateAsFrDate() {
    if (this.asFrDate == null) {
      return null;
    }
    return LocalDate.parse(this.asFrDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateAsToDate() {
    if (this.asToDate == null) {
      return null;
    }
    return LocalDate.parse(this.asToDate, DateTimeFormatter.ISO_LOCAL_DATE)
        .plusDays(1L);
  }

}

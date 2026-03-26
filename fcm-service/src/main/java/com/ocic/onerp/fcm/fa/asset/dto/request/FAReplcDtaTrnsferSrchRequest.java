/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferSrchRequest.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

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
@Schema(description = "고정자산 대체자료 이관 검색 요청 DTO")
public class FAReplcDtaTrnsferSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asOfficeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "사업장", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "이관상태 (I: 미 이관, C: 이관완료)", example = "C")
  @Pattern(regexp = "^([CI])$", message = "asType: 값을 비우거나, I/C 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asType;

  @Schema(description = "지결승인 여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asApproveYn: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "asApproveYn: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asApproveYn;

  @Schema(description = "지결(FA) 여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asAssetYn: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "asAssetYn: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asAssetYn;

  @Schema(description = "지결(CIP) 여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asCipYn: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "asCipYn: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asCipYn;

  @Schema(description = "재고자산 여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asInvYn: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "asInvYn: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asInvYn;

  @Schema(description = "회계(출고)일자 From", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asFrDate: 필수 입력 항목입니다.")
  @ISODate(message = "asFrDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asFrDate;

  @Schema(description = "회계(출고)일자 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asToDate: 필수 입력 항목입니다.")
  @ISODate(message = "asToDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asToDate;

  @Schema(description = "귀속부서", example = "111")
  @StringTrimAndReplcEtyToNull
  private String asDept;

  @Schema(description = "거래처", example = "111111")
  @StringTrimAndReplcEtyToNull
  private String asCust;

  @Schema(description = "Project Code", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asProjectCode;

  // ------------------------------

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

  @JsonIgnore
  public String getYearMonthFromAsToDate() {
    if (this.asToDate == null) {
      return null;
    }
    // yyyy-MM-DD -> yyyyMM
    return this.asToDate.substring(0, 4) + this.asToDate.substring(4, 6);
  }

  // ------------------------------

  // 이관/취소 조회용
  @JsonIgnore
  @Builder.Default
  private List<Long> idList = new ArrayList<>();

}

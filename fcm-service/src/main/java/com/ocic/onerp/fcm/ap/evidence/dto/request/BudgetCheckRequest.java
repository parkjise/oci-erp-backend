/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCheckRequest.java (fcm-service)
 * 설명        : 예산 체크 요청 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 예산 체크 요청 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BudgetCheckRequest {

  /** 회사 코드 */
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  /** 회계 일자 (yyyy-MM-dd) */
  @Schema(description = "회계일자", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "glDate: 필수 입력 항목입니다.")
  private LocalDate glDate;

  /** 부서 코드 */
  private String dept;

  /** 계정 코드 */
  private String accCode;

  /** 프로젝트 코드 */
  private String projCde;

  /** 신청 금액 */
  private BigDecimal amount;

  public String getGlDateYear() {
    if (this.glDate == null) {
      return null;
    }
    return String.format("%04d", this.glDate.getYear());
  }

  public String getGlDateMonth() {
    if (this.glDate == null) {
      return null;
    }
    return String.format("%02d", this.glDate.getMonthValue());
  }

}

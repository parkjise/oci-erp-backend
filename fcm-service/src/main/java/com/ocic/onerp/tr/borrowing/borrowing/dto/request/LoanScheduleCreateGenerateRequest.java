/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanScheduleCreateGenerateRequest.java (fcm-service)
 * 설명        : 차입금 상세일정 자동 생성 요청 DTO
 * 변경이력    :
 * - 2026.03.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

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
@Schema(description = "차입금 상세일정 자동 생성 요청 DTO")
public class LoanScheduleCreateGenerateRequest {

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "loanMasterId: 필수 입력 항목입니다.")
  private BigDecimal loanMasterId;
}

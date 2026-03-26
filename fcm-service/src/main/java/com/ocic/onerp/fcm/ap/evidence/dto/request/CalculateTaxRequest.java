package com.ocic.onerp.fcm.ap.evidence.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

import lombok.*;

/**
 * 부가세 자동계산 요청 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalculateTaxRequest {

  @Schema(description = "사무소ID", example = "OSE")
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;

  @Schema(description = "지결부서", example = "1000")
  @NotBlank(message = "dept: 필수 입력 항목입니다.")
  private String dept;

  @Schema(description = "지결일자", example = "20251201")
  @NotBlank(message = "date: 필수 입력 항목입니다.")
  private String date;

  @Schema(description = "지결번호", example = "1")
  private BigDecimal ser;

  @Schema(description = "사용자ID", example = "SYSTEM")
  private String userId;

  @Schema(description = "기준통화", example = "KRW")
  private String gCurr;
}

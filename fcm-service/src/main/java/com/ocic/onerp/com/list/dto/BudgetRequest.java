/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetRequest.java (fcm-service)
 * 설명        : 예산 관련 목록 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.09 : AI Assistant (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "예산 관련 목록 조회 요청 DTO")
public class BudgetRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;

  @Schema(description = "예산 코드", example = "%")
  private String bgCode;
}


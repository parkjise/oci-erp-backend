/*
 * 프로젝트 명  : ONERP
 * 파일 명     : QaPlanRequest.java (system-service)
 * 설명        : QA 계획 조회 요청 DTO (QM 모듈)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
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
@Schema(description = "QA 계획 조회 요청 DTO")
public class QaPlanRequest {
  @Schema(description = "계획명", example = "PLAN001")
  private String planName;
  
  @Schema(description = "계획 버전", example = "V1.0")
  private String planVersion;
}


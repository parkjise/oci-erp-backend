/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CostRequest.java (system-service)
 * 설명        : 원가 관련 조회 요청 DTO (공통)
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
@Schema(description = "원가 관련 조회 요청 DTO")
public class CostRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "조직 ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "원가 레벨", example = "3")
  private String costLevel;
  
  @Schema(description = "원가 부문", example = "COST_PART001")
  private String costPart;
  
  @Schema(description = "원가 코드", example = "COST_CODE001")
  private String costCode;
  
  @Schema(description = "유형", example = "TYPE001")
  private String type;
  
  @Schema(description = "사용 가능 여부", example = "Y")
  private String enabledFlag;
  
  @Schema(description = "구분", example = "GB001")
  private String gb;
}


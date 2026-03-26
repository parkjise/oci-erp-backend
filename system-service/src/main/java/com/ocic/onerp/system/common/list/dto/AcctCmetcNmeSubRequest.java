/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCmetcNmeSubRequest.java (system-service)
 * 설명        : 회계 기타코드명 하위 조회 요청 DTO
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "회계 기타코드명 하위 조회 요청 DTO")
public class AcctCmetcNmeSubRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "모듈", example = "AR")
  private String module;
  
  @Schema(description = "유형", example = "TYPE001")
  private String type;
  
  @Schema(description = "코드", example = "CODE001")
  private String code;
}


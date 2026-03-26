/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OrgRequest.java (system-service)
 * 설명        : 조직/사업장 조회 요청 DTO (공통)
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
@Schema(description = "조직/사업장 조회 요청 DTO")
public class OrgRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "직원 ID", example = "EMP001")
  private String empyId;
  
  @Schema(description = "조직 ID", example = "ORG001")
  private String orgId;
}


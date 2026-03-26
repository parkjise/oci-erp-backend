/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptRequest.java (system-service)
 * 설명        : 부서 조회 요청 DTO (공통)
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
@Schema(description = "부서 조회 요청 DTO")
public class DeptRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "직원 ID", example = "EMP001")
  private String empyId;
  
  @Schema(description = "부서 코드", example = "DEPT001")
  private String deptCode;
}


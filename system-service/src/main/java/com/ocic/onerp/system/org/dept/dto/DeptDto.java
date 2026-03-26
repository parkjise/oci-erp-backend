/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptDto.java (system-service)
 * 설명        : 부서 정보 DTO
 * 변경이력    :
 * - 2025.12.04 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.dept.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "부서 정보 DTO")
public class DeptDto {
  @Schema(description = "오피스ID", example = "OSE")
  private String officeId; // OFFICE_ID

  @Schema(description = "부서코드", example = "DEPT001")
  private String deptCde; // DEPT_CDE

  @Schema(description = "부서명", example = "경영지원팀")
  private String deptNme; // DEPT_NME

  @Schema(description = "부서약어", example = "경지")
  private String deptAbbrv; // DEPT_ABBRV
}

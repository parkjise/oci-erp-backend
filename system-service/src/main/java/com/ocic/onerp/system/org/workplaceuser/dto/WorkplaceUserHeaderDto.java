/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceUserHeaderDto.java (system-service)
 * 설명        : 사업장사용자 헤더 정보 DTO (사용자 목록)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplaceuser.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "사업장사용자 헤더 정보 DTO")
public class WorkplaceUserHeaderDto {
  @Schema(description = "회사코드", example = "OSE")
  private String officeId;
  
  @Schema(description = "부서코드", example = "DEV")
  private String deptCode;
  
  @Schema(description = "부서명", example = "개발팀")
  private String deptName;
  
  @Schema(description = "사용자코드", example = "EMP001")
  private String empCode;
  
  @Schema(description = "사용자명", example = "홍길동")
  private String empName;
  
  @Schema(description = "사용여부", example = "Y")
  private String useYn;
  
  @Schema(description = "사업장 플래그", example = "Y")
  private String orgFlag;
  
  @Schema(description = "다중 플래그", example = "M")
  private String multiFlag;
}


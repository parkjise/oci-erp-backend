/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptSearchRequest.java (system-service)
 * 설명        : 부서 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.04 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.dept.dto;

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
@Schema(description = "부서 검색 요청 DTO")
public class DeptSearchRequest {
  @Schema(description = "오피스ID", example = "OSE")
  private String officeId; // AS_OFFICE_ID
  
  @Schema(description = "검색어 (부서코드 또는 부서명)", example = "경영")
  private String find; // AS_FIND
  
  @Schema(description = "사용모듈", example = "")
  private String useType; // AS_USE_TYPE
  
  @Schema(description = "사용여부", example = "Y")
  private String useYno; // AS_USE_YNO
}



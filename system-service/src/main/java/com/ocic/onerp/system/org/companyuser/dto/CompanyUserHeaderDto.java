/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyUserHeaderDto.java (system-service)
 * 설명        : 회사사용자 헤더 정보 DTO (사용자 목록)
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.companyuser.dto;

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
@Schema(description = "회사사용자 헤더 정보 DTO")
public class CompanyUserHeaderDto {
  @Schema(description = "회사코드", example = "OSE")
  private String officeId;

  @Schema(description = "사용자코드", example = "EMP001")
  private String empCode;

  @Schema(description = "성명", example = "홍길동")
  private String empName;

  @Schema(description = "부서코드", example = "DEV")
  private String deptCode;

  @Schema(description = "부서명", example = "개발팀")
  private String deptName;

  @Schema(description = "패스워드", example = "", hidden = true)
  private String password;

  @Schema(description = "지출결의권한", example = "Y")
  private String acpayRole;

  @Schema(description = "영업사원일때 부산사무소 직원은 원 소속부서 입력", example = "")
  private String handle;

  @Schema(description = "영업사원일 때 Y", example = "Y")
  private String ysale;

  @Schema(description = "사용여부", example = "Y")
  private String useYn;
}

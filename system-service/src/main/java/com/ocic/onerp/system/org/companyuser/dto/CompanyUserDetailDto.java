/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyUserDetailDto.java (system-service)
 * 설명        : 회사사용자 상세 정보 DTO (사용자별 회사 목록)
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.12 : ckkim (oriOrgId field added for key updates)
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
@Schema(description = "회사사용자 상세 정보 DTO")
public class CompanyUserDetailDto {
  @Schema(description = "회사코드", example = "OSE", required = true)
  private String officeId;

  @Schema(description = "사용자코드", example = "EMP001", required = true)
  private String empCode;

  @Schema(description = "권한회사코드 (사용자가 접근 가능한 회사)", example = "OSE", required = true)
  private String authOfficeId;

  @Schema(description = "기존 권한회사코드 (수정 시 Key 찾기용)", example = "OSE", hidden = true)
  private String oriOrgId;

  @Schema(description = "Primary 여부 (Y: Primary 회사, N: 일반)", example = "Y", required = true)
  private String primeYn;

  @Schema(description = "생성자", example = "SYSTEM", hidden = true)
  private String createdBy;

  @Schema(description = "생성일", example = "2025-01-01T00:00:00", hidden = true)
  private java.time.LocalDateTime creationDate;

  @Schema(description = "최종수정자", example = "SYSTEM", hidden = true)
  private String lastUpdatedBy;

  @Schema(description = "최종수정일", example = "2025-01-01T00:00:00", hidden = true)
  private java.time.LocalDateTime lastUpdateDate;

  @Schema(description = "프로그램ID", example = "SYSTEM-SERVICE", hidden = true)
  private String programId;

  @Schema(description = "사용자IP", example = "LOCAL", hidden = true)
  private String terminalId;

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
  private String rowStatus;
}

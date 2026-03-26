/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyUserDetailSearchRequest.java (system-service)
 * 설명        : 회사사용자 상세 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.companyuser.dto.request;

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
@Schema(description = "회사사용자 상세 검색 요청 DTO")
public class CompanyUserDetailSearchRequest {
  @Schema(description = "회사코드", example = "OSE", required = true)
  private String officeId;
  
  @Schema(description = "사용자코드", example = "EMP001", required = true)
  private String empCode;
}


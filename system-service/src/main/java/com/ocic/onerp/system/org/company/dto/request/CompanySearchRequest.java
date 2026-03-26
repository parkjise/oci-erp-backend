/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanySearchRequest.java (system-service)
 * 설명        : 법인(회사) 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.company.dto.request;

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
@Schema(description = "법인(회사) 검색 요청 DTO")
public class CompanySearchRequest {
  @Schema(description = "회사코드 (검색 조건)", example = "OSE")
  private String officeId;
}


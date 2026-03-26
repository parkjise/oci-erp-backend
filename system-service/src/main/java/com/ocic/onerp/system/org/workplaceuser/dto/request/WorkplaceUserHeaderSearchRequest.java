/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceUserHeaderSearchRequest.java (system-service)
 * 설명        : 사업장사용자 헤더 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplaceuser.dto.request;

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
@Schema(description = "사업장사용자 헤더 검색 요청 DTO")
public class WorkplaceUserHeaderSearchRequest {
  @Schema(description = "회사코드", example = "OSE")
  private String officeId;
  
  @Schema(description = "타입 (1: 부서, 2: 성명, 3: 사번)", example = "2")
  private String type;
  
  @Schema(description = "검색어 (타입에 따라 부서명/성명/사번)", example = "홍길동")
  private String name;
  
  @Schema(description = "사용여부 (Y: 사용, N: 미사용, %: 전체)", example = "Y")
  private String useYn;
}


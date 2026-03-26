/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleSearchRequest.java (system-service)
 * 설명        : 권한 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 권한 검색 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 검색 요청 DTO")
public class RoleSearchRequest {

  @Schema(description = "시스템ID", example = "OSE")
  private String systemId;

  @Schema(description = "최상위 권한번호 (트리 시작점)", example = "0000000000")
  private String topRoleNo;
}


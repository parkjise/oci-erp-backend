/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleNameUpdateRequest.java (system-service)
 * 설명        : 권한명 변경 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 권한명 변경 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한명 변경 요청 DTO")
public class RoleNameUpdateRequest {

  @NotBlank(message = "권한명은 필수입니다.")
  @Schema(description = "권한명", example = "시스템 관리자", required = true)
  private String roleName;
}


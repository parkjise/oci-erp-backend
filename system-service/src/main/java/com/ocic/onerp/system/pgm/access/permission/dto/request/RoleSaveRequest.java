/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleSaveRequest.java (system-service)
 * 설명        : 권한 저장 요청 DTO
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
 * 권한 저장 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 저장 요청 DTO")
public class RoleSaveRequest {

  @NotBlank(message = "시스템ID는 필수입니다.")
  @Schema(description = "시스템ID", example = "OSE", required = true)
  private String systemId;

  @Schema(description = "권한번호 (신규 생성 시 자동 생성)", example = "0000000001")
  private String roleNo;

  @NotBlank(message = "권한타입은 필수입니다.")
  @Schema(description = "권한타입", example = "EM", required = true)
  private String roleType;

  @Schema(description = "부모권한번호", example = "0000000000")
  private String parentRoleNo;

  @NotBlank(message = "권한명은 필수입니다.")
  @Schema(description = "권한명", example = "시스템 관리자", required = true)
  private String roleName;

  @Schema(description = "순서", example = "1")
  private Integer sort;

  @Schema(description = "기본권한여부", example = "N")
  private String defaultRoleYn;

  @Schema(description = "레벨 타입 (D: 하위, E: 동일 레벨)", example = "D")
  private String levelType;
}


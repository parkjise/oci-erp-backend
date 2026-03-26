/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleUserSaveRequest.java (system-service)
 * 설명        : 권한 사용자 저장 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto.request;

import com.ocic.onerp.system.pgm.access.permission.dto.RoleUserDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 권한 사용자 저장 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 사용자 저장 요청 DTO")
public class RoleUserSaveRequest {

  @NotBlank(message = "권한타입은 필수입니다.")
  @Schema(description = "권한타입", example = "EM", required = true)
  private String roleType;

  @Schema(description = "변경 사유", example = "사용자 추가")
  private String description;

  @Schema(description = "추가할 사용자 목록")
  private List<RoleUserDto> insertUsers;

  @Schema(description = "삭제할 사용자 목록")
  private List<RoleUserDto> deleteUsers;
}


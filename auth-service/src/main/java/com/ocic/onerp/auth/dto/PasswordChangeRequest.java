/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PasswordChangeRequest.java
 * 설명        : 비밀번호 변경 요청 DTO (통합: 일반 변경 및 초기 변경)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.11.17 : ckkim (InitialPasswordChangeRequest 통합)
 */
package com.ocic.onerp.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "비밀번호 변경 요청 DTO")
public class PasswordChangeRequest {
  @Schema(description = "사원 코드 (초기 비밀번호 변경 시 필수)", example = "EMP001")
  private String empCode;

  @Schema(description = "현재 비밀번호 (일반 비밀번호 변경 시 필수)", example = "currentPassword")
  private String currentPassword;

  @NotBlank(message = "새 비밀번호는 필수입니다.")
  @Schema(description = "새 비밀번호", example = "newPassword123", required = true)
  private String newPassword;

  @NotBlank(message = "새 비밀번호 확인은 필수입니다.")
  @Schema(description = "새 비밀번호 확인", example = "newPassword123", required = true)
  private String confirmPassword;
}


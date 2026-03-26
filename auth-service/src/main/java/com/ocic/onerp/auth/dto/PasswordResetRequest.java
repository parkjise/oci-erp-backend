/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PasswordResetRequest.java
 * 설명        : 비밀번호 리셋 요청 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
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
@Schema(description = "비밀번호 리셋 요청 DTO")
public class PasswordResetRequest {
  @NotBlank(message = "사원 코드는 필수입니다.")
  @Schema(description = "사원 코드", example = "EMP001")
  private String empCode;
}


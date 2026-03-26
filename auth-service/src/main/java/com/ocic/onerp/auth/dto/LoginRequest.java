/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoginRequest.java (auth-service)
 * 설명        : 사용자 로그인 요청 데이터를 담는 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.dto;

import com.ocic.onerp.common.constants.OnerpConstants;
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
@Schema(description = "로그인 요청 DTO")
public class LoginRequest {
  @NotBlank(message = "사원 코드는 필수입니다.")
  @Schema(description = "사원 코드", example = "EMP001")
  private String empCode;

  @NotBlank(message = "비밀번호는 필수입니다.")
  @Schema(description = "비밀번호", example = "password")
  private String password;

  @Schema(description = "사용자 Locale (언어)", example = OnerpConstants.DEFAULT_LOCALE,
      defaultValue = OnerpConstants.DEFAULT_LOCALE)
  private String locale = OnerpConstants.DEFAULT_LOCALE;
}

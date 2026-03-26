/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserEnvUpdateRequest.java
 * 설명        : 사용자 환경 설정 업데이트 요청 DTO (통합: 환경 설정 및 테마)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.11.17 : ckkim (UserThemeUpdateRequest 통합)
 */
package com.ocic.onerp.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "사용자 환경 설정 업데이트 요청 DTO")
public class UserEnvUpdateRequest {
  @Schema(description = "테마 타입", example = "light")
  private String themeType;

  @Schema(description = "이메일 ID", example = "user@example.com")
  private String emailId;

  @Schema(description = "이메일 수신 여부 (Y/N)", example = "Y")
  private String emailReceiveYn;

  @Schema(description = "언어 타입", example = "ko")
  private String langType;

  @Schema(description = "메인 타입", example = "default")
  private String mainType;
}


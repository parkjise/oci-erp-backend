/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoginResponse.java (auth-service)
 * 설명        : 사용자 로그인 성공 시 반환되는 응답 DTO (Access Token 포함)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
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
@Schema(description = "로그인 응답 DTO")
public class LoginResponse {
  /** 발급된 Access Token (단기) */
  @Schema(description = "액세스 토큰 (단기)", example = "eyJhbGciOiJIUzI1NiJ9...")
  private String accessToken;

  // Refresh Token은 HttpOnly 쿠키로 전송되므로, 응답 본문에 포함하지 않습니다.
}

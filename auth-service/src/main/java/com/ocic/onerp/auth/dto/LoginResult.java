/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoginResult.java
 * 설명        : 로그인 및 토큰 재발급 결과 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class LoginResult {
  /** Access Token */
  private final String accessToken;
  /** Refresh Token (재발급 시 사용) */
  private final String refreshToken;
  /** 사용자 ID (사원 코드) */
  private final String userId;
  /** 사용자 이름 */
  private final String userName;
  /** 사용자 역할 목록 */
  private final List<String> roles;
}


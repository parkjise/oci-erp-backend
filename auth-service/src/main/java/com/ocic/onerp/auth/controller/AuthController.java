/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AuthController.java (auth-service)
 * 설명        : 사용자 인증 관련 API를 제공하는 컨트롤러
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.auth.dto.LoginRequest;
import com.ocic.onerp.auth.dto.LoginResponse;
import com.ocic.onerp.auth.dto.LoginResult;
import com.ocic.onerp.auth.dto.PasswordChangeRequest;
import com.ocic.onerp.auth.dto.PasswordResetRequest;
import com.ocic.onerp.auth.dto.UserEnvUpdateRequest;
import com.ocic.onerp.auth.service.AuthService;
import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.jwt.JwtTokenProvider;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.UnsupportedEncodingException;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseCookie;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "인증 API", description = "사용자 로그인 및 JWT 토큰 발급/재발급/로그아웃")
@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  /** 인증 관련 비즈니스 로직 서비스 */
  private final AuthService authService;
  /** JWT 토큰 생성 및 검증 제공자 */
  private final JwtTokenProvider jwtTokenProvider;

  /**
   * <pre>
   * 1. MethodName : login
   * 2. Description: 사용자 인증 정보를 통해 Access Token과 Refresh Token을 발급합니다.
   *                 Refresh Token은 HttpOnly 쿠키로 클라이언트에 전송됩니다.
   * </pre>
   *
   * @param loginRequest 로그인 요청 DTO (사무실 ID, 사원 코드, 비밀번호, 로케일)
   * @param response HTTP 응답 객체 (HttpOnly 쿠키 설정을 위해 사용)
   * @return Access Token을 포함하는 LoginResponse를 포함하는 ApiResponse
   */
  @Operation(summary = "로그인 및 JWT 토큰 발급",
      description = "사용자 인증 정보를 통해 Access Token과 Refresh Token을 발급합니다. Refresh Token은 HttpOnly 쿠키로 설정됩니다.",
      security = {})
  @PostMapping("/login")
  public ResponseEntity<ApiResponse<LoginResponse>> login(
      @Valid @RequestBody LoginRequest loginRequest, HttpServletResponse response) {
    // 로그인 및 Access Token, Refresh Token 생성 시 사용자 역할도 함께 조회하여 전달
    LoginResult loginResult = authService.login(OnerpConstants.DEFAULT_OFFICE_ID,
        loginRequest.getEmpCode(), loginRequest.getPassword(), loginRequest.getLocale());

    // Refresh Token을 HttpOnly 쿠키로 설정 (SameSite 포함)
    ResponseCookie refreshTokenCookie = ResponseCookie.from("refreshToken", loginResult.getRefreshToken())
        .httpOnly(true) // JavaScript에서 접근 불가
        .secure(false) // HTTPS 환경에서만 전송 (운영 환경에서는 true로 변경 필요)
        .path("/") // 모든 경로에서 유효
        .maxAge((int) (jwtTokenProvider.getRefreshTokenExpiration() / 1000)) // Refresh Token 만료시간(초단위)
        .sameSite("Lax") // SameSite 설정 (크로스 오리진 요청 시 쿠키 전송 허용)
        .build();
    response.addHeader("Set-Cookie", refreshTokenCookie.toString());

    return ResponseEntity.ok(
        ApiResponse.success(new LoginResponse(loginResult.getAccessToken()), "MSG_AU_0015"));
  }

  /**
   * <pre>
   * 1. MethodName : refreshAccessToken
   * 2. Description: 만료된 Access Token과 유효한 Refresh Token(HttpOnly 쿠키)을 사용하여 새로운 Access Token을 발급합니다.
   *                 이때 Refresh Token도 Redis 저장소에서 갱신되고, 클라이언트 쿠키의 만료 시간도 연장됩니다.
   * </pre>
   *
   * @param refreshToken 클라이언트 쿠키에서 추출된 Refresh Token
   * @param response HTTP 응답 객체 (갱신된 Refresh Token 쿠키 설정을 위해 사용)
   * @return 새로 발급된 Access Token을 포함하는 LoginResponse를 포함하는 ApiResponse
   */
  @Operation(summary = "Access Token 재발급",
      description = "만료된 Access Token과 유효한 Refresh Token(HttpOnly 쿠키)을 사용하여 새로운 Access Token을 발급합니다. Refresh Token도 갱신됩니다.",
      security = {})
  @PostMapping("/refresh")
  public ResponseEntity<ApiResponse<LoginResponse>> refreshAccessToken(
      @CookieValue(name = "refreshToken", required = false) String refreshToken,
      HttpServletResponse response) {
    if (refreshToken == null || refreshToken.isEmpty()) {
      throw new OnerpBizException(ErrorCode.TOKEN_NOT_FOUND);
    }

    // 새로운 Access Token 및 Refresh Token 발급 (토큰 회전 보안 모범 사례)
    LoginResult newLoginResult = authService.refreshAccessToken(refreshToken);

    // 새로 생성된 Refresh Token을 쿠키에 설정 (SameSite 포함)
    ResponseCookie refreshTokenCookie = ResponseCookie.from("refreshToken", newLoginResult.getRefreshToken())
        .httpOnly(true)
        .secure(false) // 운영 환경에서는 true로 변경 필요
        .path("/")
        .maxAge((int) (jwtTokenProvider.getRefreshTokenExpiration() / 1000))
        .sameSite("Lax") // SameSite 설정 (크로스 오리진 요청 시 쿠키 전송 허용)
        .build();
    response.addHeader("Set-Cookie", refreshTokenCookie.toString());

    return ResponseEntity.ok(ApiResponse.success(new LoginResponse(newLoginResult.getAccessToken()),
        "MSG_AU_0016"));
  }

  /**
   * <pre>
   * 1. MethodName : logout
   * 2. Description: 사용자 로그아웃 처리를 수행합니다.
   *                 Redis에 저장된 Refresh Token을 삭제하고 클라이언트의 Refresh Token 쿠키를 무효화합니다.
   * </pre>
   *
   * @param refreshToken 클라이언트 쿠키에서 추출된 Refresh Token (저장소에서 userId 추출용)
   * @param request HTTP 요청 객체 (X-User-Id 헤더에서 userId 추출용)
   * @param response HTTP 응답 객체 (Refresh Token 쿠키 무효화를 위해 사용)
   * @return HTTP 200 OK 응답을 포함하는 ApiResponse
   */
  @Operation(summary = "로그아웃", description = "Access Token을 만료시키고 Refresh Token을 무효화합니다.",
      security = {})
  @PostMapping("/logout")
  public ResponseEntity<ApiResponse<Void>> logout(
      @CookieValue(name = "refreshToken", required = false) String refreshToken,
      HttpServletRequest request, HttpServletResponse response) {
    // 클라이언트의 Refresh Token 쿠키 무효화 (SameSite 포함)
    ResponseCookie expiredCookie = ResponseCookie.from("refreshToken", "")
        .httpOnly(true)
        .secure(false) // 운영 환경에서는 true로 변경 필요
        .path("/")
        .maxAge(0) // 즉시 만료
        .sameSite("Lax")
        .build();
    response.addHeader("Set-Cookie", expiredCookie.toString());

    // Redis 또는 인메모리 저장소에서 Refresh Token을 삭제하기 위한 userId 추출
    String userId = request.getHeader(OnerpConstants.USER_ID_HEADER);

    if (userId != null) {
      authService.logout(userId); // Refresh Token 저장소에서 삭제
    } else {
      log.warn(
          "Logout attempt without a valid user ID (no X-User-Id header or valid refresh token).");
    }

    return ResponseEntity.ok(ApiResponse.success(null, "MSG_AU_0017"));
  }

  /**
   * <pre>
   * 1. MethodName : changePassword
   * 2. Description: 로그인한 사용자의 비밀번호를 변경합니다.
   * </pre>
   *
   * @param passwordChangeRequest 비밀번호 변경 요청 DTO
   * @return 성공 응답
   */
  @Operation(summary = "비밀번호 변경", description = "로그인한 사용자의 비밀번호를 변경합니다.")
  @PostMapping("/change-password")
  public ResponseEntity<ApiResponse<Void>> changePassword(
      @RequestHeader(OnerpConstants.USER_ID_HEADER) String empCode,
      @Valid @RequestBody PasswordChangeRequest passwordChangeRequest) {
    if (!passwordChangeRequest.getNewPassword()
        .equals(passwordChangeRequest.getConfirmPassword())) {
      throw new OnerpBizException("MSG_AU_0014");
    }
    authService.changePassword(OnerpConstants.DEFAULT_OFFICE_ID, empCode,
        passwordChangeRequest.getCurrentPassword(), passwordChangeRequest.getNewPassword());

    return ResponseEntity.ok(ApiResponse.success(null, "MSG_AU_0018"));
  }
 
  /**
   * <pre>
   * 1. MethodName : resetPasswordWithEmail
   * 2. Description: 임시 비밀번호를 생성하여 메일로 발송하고 DB를 업데이트합니다.
   *                 PL/SQL P_RESET_PASSWORD 프로시저의 Java 구현입니다.
   * </pre>
   *
   * @param passwordResetRequest 비밀번호 리셋 요청 DTO
   * @return 성공 응답
   */
  @Operation(summary = "임시 비밀번호 메일 발송", description = "임시 비밀번호를 생성하여 메일로 발송하고 DB를 업데이트합니다.")
  @PostMapping("/reset-password")
  public ResponseEntity<ApiResponse<Void>> resetPasswordWithEmail(
      @Valid @RequestBody PasswordResetRequest passwordResetRequest) {
    try {
      authService.resetPasswordWithEmail(OnerpConstants.DEFAULT_OFFICE_ID,
          passwordResetRequest.getEmpCode());

      return ResponseEntity.ok(ApiResponse.success(null, "MSG_AU_0023"));
    } catch (MessagingException | UnsupportedEncodingException e) {
      log.error("임시 비밀번호 메일 발송 실패: {}", passwordResetRequest.getEmpCode(), e);
      throw new OnerpBizException("MSG_AU_0024"); // 메일 발송 실패 메시지
    }
  }

  /**
   * <pre>
   * 1. MethodName : changeInitialPassword
   * 2. Description: 초기 비밀번호를 변경합니다.
   * </pre>
   *
   * @param passwordChangeRequest 비밀번호 변경 요청 DTO (empCode 필수)
   * @return 성공 응답
   */
  @Operation(summary = "초기 비밀번호 변경", description = "초기 비밀번호를 변경합니다.")
  @PostMapping("/change-initial-password")
  public ResponseEntity<ApiResponse<Void>> changeInitialPassword(
      @Valid @RequestBody PasswordChangeRequest passwordChangeRequest) {
    // 새 비밀번호와 확인 비밀번호 일치 확인
    if (!passwordChangeRequest.getNewPassword()
        .equals(passwordChangeRequest.getConfirmPassword())) {
      throw new OnerpBizException("MSG_AU_0014");
    }

    if (passwordChangeRequest.getEmpCode() == null || passwordChangeRequest.getEmpCode().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    authService.changeInitialPassword(OnerpConstants.DEFAULT_OFFICE_ID,
        passwordChangeRequest.getEmpCode(), passwordChangeRequest.getNewPassword());

    return ResponseEntity.ok(ApiResponse.success(null, "MSG_AU_0020"));
  }

  /**
   * <pre>
   * 1. MethodName : updateUserTheme
   * 2. Description: 사용자 테마를 업데이트합니다.
   * </pre>
   *
   * @param userEnvUpdateRequest 사용자 환경 설정 업데이트 요청 DTO (themeType 사용)
   * @return 성공 응답
   */
  @Operation(summary = "사용자 테마 업데이트", description = "로그인한 사용자의 테마를 업데이트합니다.")
  @PostMapping("/update-theme")
  public ResponseEntity<ApiResponse<Void>> updateUserTheme(
      @RequestHeader(OnerpConstants.USER_ID_HEADER) String empCode,
      @Valid @RequestBody UserEnvUpdateRequest userEnvUpdateRequest) {
    authService.updateUserTheme(OnerpConstants.DEFAULT_OFFICE_ID, empCode,
        userEnvUpdateRequest.getThemeType());

    return ResponseEntity.ok(ApiResponse.success(null, "MSG_AU_0022"));
  }

  /**
   * <pre>
   * 1. MethodName : updateUserEnv
   * 2. Description: 사용자 환경 설정을 업데이트합니다.
   * </pre>
   *
   * @param userEnvUpdateRequest 사용자 환경 설정 업데이트 요청 DTO
   * @return 성공 응답
   */
  @Operation(summary = "사용자 환경 설정 업데이트", description = "로그인한 사용자의 환경 설정을 업데이트합니다.")
  @PostMapping("/update-env")
  public ResponseEntity<ApiResponse<Void>> updateUserEnv(
      @RequestHeader(OnerpConstants.USER_ID_HEADER) String empCode,
      @Valid @RequestBody UserEnvUpdateRequest userEnvUpdateRequest) {
    authService.updateUserEnv(OnerpConstants.DEFAULT_OFFICE_ID, empCode,
        userEnvUpdateRequest.getThemeType(), userEnvUpdateRequest.getEmailId(),
        userEnvUpdateRequest.getEmailReceiveYn(), userEnvUpdateRequest.getLangType(),
        userEnvUpdateRequest.getMainType());

    return ResponseEntity.ok(ApiResponse.success(null, "MSG_AU_0021"));
  }
}

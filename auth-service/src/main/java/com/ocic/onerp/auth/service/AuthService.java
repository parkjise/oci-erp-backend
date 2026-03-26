/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AuthService.java (auth-service)
 * 설명        : 사용자 인증 및 JWT 토큰 관련 비즈니스 로직을 처리하는 서비스 클래스.
 *               로그인, Access Token 재발급, 로그아웃 기능을 제공합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import com.ocic.onerp.auth.dto.LoginResult;
import com.ocic.onerp.auth.mapper.EmployeeMapper;
import com.ocic.onerp.auth.model.Employee;
import com.ocic.onerp.common.service.EmailService;

import java.io.UnsupportedEncodingException;

import jakarta.mail.MessagingException;
import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.jwt.JwtTokenProvider;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

@Slf4j
@Service
public class AuthService {

  /** 직원 정보에 접근하는 MyBatis Mapper */
  private final EmployeeMapper employeeMapper;
  /** 비밀번호 인코더 */
  private final PasswordEncoder passwordEncoder;
  /** JWT 토큰 생성 및 검증 제공자 */
  private final JwtTokenProvider jwtTokenProvider;
  /** Redis 템플릿 (비밀번호 오류 횟수 관리용, 선택적) */
  private final Optional<RedisTemplate<String, String>> redisTemplate;
  /** 메일 발송 서비스 */
  private final EmailService emailService;
  /** 비밀번호 오류 횟수 제한 (기본값: 5회) */
  @Value("${auth.password.lock.count:5}")
  private int passwordLockCount;
  /** 비밀번호 변경 주기 (일 단위, 기본값: 90일) */
  @Value("${auth.password.lifespan.days:90}")
  private int passwordLifespanDays;
  /** 멀티 세션 허용 여부 (테스트 환경용, 기본값: false) */
  @Value("${app.allow-multiple-sessions:false}")
  private boolean allowMultipleSessions;
  /** 별도 트랜잭션을 위한 TransactionTemplate */
  private final TransactionTemplate transactionTemplate;

  public AuthService(EmployeeMapper employeeMapper, PasswordEncoder passwordEncoder,
      JwtTokenProvider jwtTokenProvider, EmailService emailService,
      @Autowired(required = false) @Qualifier("redisTemplate") RedisTemplate<String, String> redisTemplate,
      PlatformTransactionManager transactionManager) {
    this.employeeMapper = employeeMapper;
    this.passwordEncoder = passwordEncoder;
    this.jwtTokenProvider = jwtTokenProvider;
    this.emailService = emailService;
    this.redisTemplate = Optional.ofNullable(redisTemplate);

    // REQUIRES_NEW 전파 레벨로 TransactionTemplate 생성
    DefaultTransactionDefinition def = new DefaultTransactionDefinition();
    def.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
    this.transactionTemplate = new TransactionTemplate(transactionManager, def);
  }

  /**
   * <pre>
   * 1. MethodName : login
   * 2. Description: 주어진 인증 정보로 사용자를 로그인하고 Access Token을 발급합니다.
   *                 로그인에 성공하면 Access Token을 반환하며, Refresh Token은 HttpOnly 쿠키로 전송됩니다.
   * </pre>
   *
   * @param officeId 사무실 ID
   * @param empCode  사원 코드
   * @param password 비밀번호 (평문)
   * @param locale   사용자 언어 설정 (ko/en)
   * @return 발급된 Access Token 문자열과 사용자 정보를 담은 LoginResult
   * @throws OnerpBizException {@link ErrorCode#MEMBER_NOT_FOUND} 또는
   *                           {@link ErrorCode#INVALID_PASSWORD}
   */
  @Transactional
  public LoginResult login(String officeId, String empCode, String password, String locale) {
    Employee employee = employeeMapper.findByEmpCodeAndOfficeId(empCode, officeId);

    if (employee == null) {
      throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
    }

    // 1. 사용 기간 확인
    Date sysDate = new Date();
    if (employee.getStartDate() != null && employee.getStartDate().after(sysDate)) {
      throw new OnerpBizException(ErrorCode.PERIOD_NOT_START);
    }
    if (employee.getEndDate() != null && employee.getEndDate().before(sysDate)) {
      throw new OnerpBizException(ErrorCode.PERIOD_EXPIRED);
    }

    // 2. 초기 비밀번호 확인 (일반 비밀번호 검증 전에 수행하여 실패 횟수 증가 방지)
    if (passwordEncoder.matches(password, employee.getPassword())
        && employee.getPwInit().equals("Y")) {
      // 초기 비밀번호로 로그인한 경우 비밀번호 변경 필요 오류 반환 (실패 횟수 증가 없음)
      throw new OnerpBizException(ErrorCode.PASSWORD_CHANGE_REQUIRED);
    }

    // 3. 계정 잠금 여부 확인
    if ("Y".equals(employee.getLockYn())) {
      throw new OnerpBizException(ErrorCode.ACCOUNT_LOCKED);
    }

    // 4. 비밀번호 확인 (초기 비밀번호가 아닌 경우)
    if (!passwordEncoder.matches(password, employee.getPassword())) {
      int currentFailCount = incrementPasswordFailure(empCode);
      if (currentFailCount > 0 && passwordLockCount > 0) {
        throw new OnerpBizException(ErrorCode.INVALID_PASSWORD, currentFailCount,
            passwordLockCount);
      }
      throw new OnerpBizException(ErrorCode.INVALID_PASSWORD);
    }

    // 5. 비밀번호 변경 주기 확인
    if (employee.getPasswordDate() != null) {
      long daysSincePasswordChange = (sysDate.getTime() - employee.getPasswordDate().getTime()) / (1000 * 60 * 60 * 24);
      if (daysSincePasswordChange >= passwordLifespanDays) {
        throw new OnerpBizException(ErrorCode.PASSWORD_CHANGE_REQUIRED);
      }
    }

    // 6. 로그인 성공 시 오류 횟수 초기화
    clearPasswordFailureCount(empCode);

    // 로그인 성공 시 사용자 역할 조회
    List<String> roles = employeeMapper.findRolesByEmpCode(employee.getEmpCode());
    // 역할 코드가 "ROLE_" 접두사 없이 저장되어 있다면 추가 (예: ADMIN -> ROLE_ADMIN)
    String rolesString = roles.stream().map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
        .collect(Collectors.joining(","));

    try {
      if (locale != null && !locale.isEmpty()) {
        employeeMapper.updateLangType(employee.getEmpCode(), officeId, locale);
        employee.setLangType(locale);
      }
    } catch (Exception e) {
      log.warn("Failed to persist user langType for {}: {}", employee.getEmpCode(), e.getMessage());
    }

    // Access Token 발급 (locale은 토큰에 포함하지 않음; 런타임에 헤더/DB로 결정)
    String accessToken = jwtTokenProvider.generateAccessToken(employee.getEmpCode(),
        employee.getEmpName(), employee.getDeptCode(), officeId, rolesString // 역할 정보 전달
    );

    // Refresh Token 생성 (locale is stored in user profile, not embedded)
    String refreshToken = jwtTokenProvider.generateRefreshToken(employee.getEmpCode());

    return new LoginResult(accessToken, refreshToken, employee.getEmpCode(), employee.getEmpName(),
        roles);
  }

  /**
   * <pre>
   * 1. MethodName : refreshAccessToken
   * 2. Description: Refresh Token을 이용하여 Access Token을 재발급합니다.
   *                 Refresh Token의 유효성을 검증하고 Redis 또는 인메모리 저장소에 저장된 값과 일치하는지 확인합니다.
   *                 성공 시 새로운 Access Token을 반환하고, 저장소의 Refresh Token도 갱신합니다.
   *                 Refresh Token은 HttpOnly 쿠키로 클라이언트에 전달될 것으로 예상합니다.
   * </pre>
   *
   * @param refreshToken 클라이언트로부터 받은 Refresh Token 문자열
   * @return 새로 발급된 Access Token 문자열과 사용자 정보를 담은 LoginResult
   * @throws OnerpBizException 유효하지 않거나 만료된 Refresh Token인 경우
   */
  @Transactional
  public LoginResult refreshAccessToken(String refreshToken) {
    if (!jwtTokenProvider.validateToken(refreshToken)) {
      throw new OnerpBizException(ErrorCode.TOKEN_INVALID);
    }

    String userId = Optional.ofNullable(jwtTokenProvider.extractUserId(refreshToken))
        .orElseThrow(() -> new OnerpBizException("MSG_AU_0011"));

    String storedRefreshToken = jwtTokenProvider.getRefreshToken(userId); // getRefreshToken 호출

    // 멀티 세션 허용 모드: 저장된 토큰이 없거나 다르더라도, 토큰 자체가 유효하면 허용
    if (!allowMultipleSessions) {
      // 단일 세션 모드: 저장된 토큰과 일치해야 함
      if (storedRefreshToken == null || !storedRefreshToken.equals(refreshToken)) {
        if (storedRefreshToken != null) {
          jwtTokenProvider.deleteRefreshToken(userId); // Redis 또는 인메모리 저장소에서 삭제
        }
        throw new OnerpBizException(ErrorCode.TOKEN_INVALID);
      }
    } else {
      // 멀티 세션 모드: 토큰이 유효하기만 하면 허용 (테스트 환경용)
      log.debug("Multi-session mode: Allowing refresh token for user {} even if not stored in Redis", userId);
    }

    // 기존 토큰 삭제 (멀티 세션 모드에서는 현재 세션의 토큰만 삭제)
    if (storedRefreshToken != null && storedRefreshToken.equals(refreshToken)) {
      jwtTokenProvider.deleteRefreshToken(userId); // Redis 또는 인메모리 저장소에서 삭제
    }

    Employee employee = employeeMapper.findByEmpCodeAndOfficeId(userId, OnerpConstants.DEFAULT_OFFICE_ID);
    if (employee == null) {
      throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
    }
    // Refresh 시에도 사용자 역할 조회
    List<String> roles = employeeMapper.findRolesByEmpCode(employee.getEmpCode());
    // 역할 코드가 "ROLE_" 접두사 없이 저장되어 있다면 추가 (예: ADMIN -> ROLE_ADMIN)
    String rolesString = roles.stream()
        // .map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
        .collect(Collectors.joining(","));

    String newAccessToken = jwtTokenProvider.generateAccessToken(employee.getEmpCode(),
        employee.getEmpName(), employee.getDeptCode(), employee.getOfficeId(), rolesString // 역할 정보 전달
    );

    // 새로운 Refresh Token 생성 (토큰 회전 보안 모범 사례)
    String newRefreshToken = jwtTokenProvider.generateRefreshToken(employee.getEmpCode());

    return new LoginResult(newAccessToken, newRefreshToken, employee.getEmpCode(),
        employee.getEmpName(), roles);
  }

  /**
   * <pre>
   * 1. MethodName : logout
   * 2. Description: 사용자 로그아웃 처리를 수행합니다.
   *                 Redis 또는 인메모리 저장소에 저장된 Refresh Token을 삭제하여 해당 사용자의 토큰을 무효화합니다.
   * </pre>
   *
   * @param userId 로그아웃할 사용자의 ID
   */
  @Transactional
  public void logout(String userId) {
    jwtTokenProvider.deleteRefreshToken(userId); // Redis 또는 인메모리 저장소에서 삭제
  }

  /**
   * 사용자 로케일을 프로필에 저장합니다. (설정 변경 API 또는 로그인 시 사용)
   */
  @Transactional
  public void updateUserLocale(String officeId, String empCode, String langType) {
    if (empCode == null || empCode.isEmpty()) {
      throw new OnerpBizException("MSG_AU_0012");
    }
    try {
      employeeMapper.updateLangType(empCode, officeId, langType);
    } catch (Exception e) {
      log.error("Failed to update user locale for {}: {}", empCode, e.getMessage(), e);
      throw new OnerpBizException("MSG_AU_0013");
    }
  }

  /**
   * <pre>
   * 1. MethodName : changePassword
   * 2. Description: 로그인한 사용자의 비밀번호를 변경합니다.
   * </pre>
   *
   * @param officeId        사무실 ID
   * @param empCode         사원 코드
   * @param currentPassword 현재 비밀번호
   * @param newPassword     새 비밀번호
   * @throws OnerpBizException 현재 비밀번호가 일치하지 않거나 유효하지 않은 입력인 경우
   */
  @Transactional
  public void changePassword(String officeId, String empCode, String currentPassword,
      String newPassword) {
    Employee employee = employeeMapper.findByEmpCodeAndOfficeId(empCode, officeId);
    if (employee == null) {
      throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
    }

    // 현재 비밀번호 확인
    if (!passwordEncoder.matches(currentPassword, employee.getPassword())) {
      throw new OnerpBizException(ErrorCode.INVALID_PASSWORD);
    }

    // 새 비밀번호 업데이트
    String encodedNewPassword = passwordEncoder.encode(newPassword);
    employeeMapper.updatePassword(empCode, officeId, encodedNewPassword);
    log.info("비밀번호 변경 완료: {}", empCode);
  }

  /**
   * <pre>
   * 1. MethodName : resetPasswordWithEmail
   * 2. Description: 임시 비밀번호를 생성하여 메일로 발송하고 DB를 업데이트합니다.
   *                 PL/SQL P_RESET_PASSWORD 프로시저의 Java 구현입니다.
   * </pre>
   *
   * @param officeId 사무실 ID
   * @param empCode  사원 코드
   * @throws OnerpBizException            사용자를 찾을 수 없거나 이메일이 없는 경우
   * @throws MessagingException           메일 발송 실패 시
   * @throws UnsupportedEncodingException 인코딩 오류 시
   */
  @Transactional
  public void resetPasswordWithEmail(String officeId, String empCode)
      throws MessagingException, UnsupportedEncodingException {
    // 1. 사용자 정보 조회
    Employee employee = employeeMapper.findByEmpCodeAndOfficeId(empCode, officeId);
    if (employee == null) {
      throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
    }

    // 2. 이메일 주소 확인
    if (employee.getEmailId() == null || employee.getEmailId().trim().isEmpty()) {
      throw new OnerpBizException("MSG_AU_0023"); // 이메일 주소가 없는 경우
    }

    // 3. 임시 비밀번호 생성
    String newPassword = emailService.generateRandomPassword(8);

    try {
      // 4. 메일 발송
      emailService.sendPasswordResetEmail(employee.getEmailId(), employee.getEmpName(), newPassword);

      // 5. DB 업데이트 - 비밀번호와 초기화 플래그 함께 업데이트
      String encodedPassword = passwordEncoder.encode(newPassword);
      employeeMapper.updatePassword(empCode, officeId, encodedPassword);
      employeeMapper.updatePasswordInitFlag(empCode, officeId, "Y");

      log.info("임시 비밀번호 메일 발송 및 DB 업데이트 완료: {} -> {} -> {}", empCode, employee.getEmailId(), newPassword);

    } catch (MessagingException e) {
      log.error("임시 비밀번호 메일 발송 실패: {} -> {}", empCode, employee.getEmailId(), e);
      throw e;
    }
  }

  /**
   * <pre>
   * 1. MethodName : changeInitialPassword
   * 2. Description: 초기 비밀번호(empCode + "123!")를 새 비밀번호로 변경합니다.
   * </pre>
   *
   * @param officeId    사무실 ID
   * @param empCode     사원 코드
   * @param newPassword 새 비밀번호
   * @throws OnerpBizException 사용자를 찾을 수 없거나 현재 비밀번호가 초기 비밀번호가 아닌 경우
   */
  @Transactional
  public void changeInitialPassword(String officeId, String empCode, String newPassword) {
    Employee employee = employeeMapper.findByEmpCodeAndOfficeId(empCode, officeId);
    if (employee == null) {
      throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
    }

    // 현재 비밀번호가 초기 비밀번호인지 확인
    if (!employee.getPwInit().equals("Y")) {
      throw new OnerpBizException(ErrorCode.INVALID_PASSWORD);
    }

    String encodedNewPassword = passwordEncoder.encode(newPassword);
    employeeMapper.updatePassword(empCode, officeId, encodedNewPassword);
    employeeMapper.updatePasswordInitFlag(empCode, officeId, "N");
    // 비밀번호 오류 횟수 초기화
    clearPasswordFailureCount(empCode);
    log.info("초기 비밀번호 변경 완료: {}", empCode);
  }

  /**
   * <pre>
   * 1. MethodName : updateUserTheme
   * 2. Description: 사용자 테마를 업데이트합니다.
   * </pre>
   *
   * @param officeId  사무실 ID
   * @param empCode   사원 코드
   * @param themeType 테마 타입
   */
  @Transactional
  public void updateUserTheme(String officeId, String empCode, String themeType) {
    Employee employee = employeeMapper.findByEmpCodeAndOfficeId(empCode, officeId);
    if (employee == null) {
      throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
    }

    employeeMapper.updateThemeType(empCode, officeId, themeType);
    log.info("사용자 테마 업데이트 완료: {} -> {}", empCode, themeType);
  }

  /**
   * <pre>
   * 1. MethodName : updateUserEnv
   * 2. Description: 사용자 환경 설정을 업데이트합니다.
   * </pre>
   *
   * @param officeId       사무실 ID
   * @param empCode        사원 코드
   * @param themeType      테마 타입
   * @param emailId        이메일 ID
   * @param emailReceiveYn 이메일 수신 여부
   * @param langType       언어 타입
   * @param mainType       메인 타입
   */
  @Transactional
  public void updateUserEnv(String officeId, String empCode, String themeType, String emailId,
      String emailReceiveYn, String langType, String mainType) {
    Employee employee = employeeMapper.findByEmpCodeAndOfficeId(empCode, officeId);
    if (employee == null) {
      throw new OnerpBizException(ErrorCode.MEMBER_NOT_FOUND);
    }

    employeeMapper.updateUserEnv(empCode, officeId, themeType, emailId, emailReceiveYn, langType,
        mainType);
    log.info("사용자 환경 설정 업데이트 완료: {}", empCode);
  }

  /**
   * 비밀번호 오류 횟수 증가 및 계정 잠금 처리 (Redis 사용)
   *
   * @return 현재 오류 횟수 (제한이 없으면 0)
   */
  private int incrementPasswordFailure(String empCode) {
    if (passwordLockCount <= 0) {
      return 0;
    }

    String redisKey = "LOGIN_FAIL:" + empCode;
    int failCount = 0;

    if (redisTemplate.isPresent()) {
      String countStr = redisTemplate.get().opsForValue().get(redisKey);
      if (countStr != null) {
        try {
          failCount = Integer.parseInt(countStr);
        } catch (NumberFormatException e) {
          log.warn("Failed to parse failure count for {}: {}", empCode, countStr);
        }
      }
    }

    failCount++;
    log.warn("비밀번호 오류 횟수: {} (현재: {}/{})", empCode, failCount, passwordLockCount);

    if (redisTemplate.isPresent()) {
      redisTemplate.get().opsForValue().set(redisKey, String.valueOf(failCount), 30,
          TimeUnit.MINUTES);
    }

    if (failCount >= passwordLockCount) {
      try {
        lockAccount(empCode);
      } catch (Exception e) {
        // 별도 트랜잭션에서 예외가 발생해도 로그만 남기고 계속 진행
        log.error("계정 잠금 처리 중 예외 발생 (계속 진행): {}", empCode, e);
      }
      log.error("계정 잠금: {} (오류 횟수 초과: {}/{})", empCode, failCount, passwordLockCount);
      throw new OnerpBizException(ErrorCode.PASSWORD_LOCK_EXCEEDED);
    }

    return failCount;
  }

  /**
   * 계정 잠금 처리 (별도 트랜잭션으로 분리하여 롤백 방지)
   */
  public void lockAccount(String empCode) {
    try {
      transactionTemplate.executeWithoutResult(status -> {
        employeeMapper.setLockYn(empCode, OnerpConstants.DEFAULT_OFFICE_ID);
        log.info("계정 잠금 처리 완료: {}", empCode);
      });
    } catch (Exception e) {
      // 별도 트랜잭션에서 예외가 발생해도 로그만 남기고 예외를 다시 던지지 않음
      // 호출하는 메서드의 트랜잭션에 영향을 주지 않음
      log.error("계정 잠금 처리 중 예외 발생: {}", empCode, e);
    }
  }

  /**
   * 로그인 성공 시 비밀번호 오류 횟수 초기화
   */
  private void clearPasswordFailureCount(String empCode) {
    if (redisTemplate.isPresent()) {
      String redisKey = "LOGIN_FAIL:" + empCode;
      redisTemplate.get().delete(redisKey);
      log.debug("비밀번호 오류 횟수 초기화: {}", empCode);
    }
  }
}

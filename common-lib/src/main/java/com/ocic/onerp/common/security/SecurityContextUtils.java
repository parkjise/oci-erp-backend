/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SecurityContextUtils.java (common-lib)
 * 설명        : Spring Security 컨텍스트에서 인증 정보에 접근하는 유틸리티 클래스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security;

import com.ocic.onerp.common.security.user.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SecurityContextUtils {

  // JWT 토큰 검증 후 Authentication 객체 생성 (JwtTokenProvider에서 사용)
  public Authentication createAuthentication(UserPrincipal userPrincipal,
      Collection<? extends GrantedAuthority> authorities) {
    return new UsernamePasswordAuthenticationToken(userPrincipal, "", authorities);
  }

  /**
   * Gateway에서 이미 검증된 사용자 정보를 바탕으로 Authentication 객체를 생성합니다.
   * 
   * @param userId   Gateway에서 전달받은 사용자 ID (필수)
   * @param empCode  Gateway에서 전달받은 사원 코드 (필수)
   * @param userName Gateway에서 전달받은 사용자 이름 (선택적)
   * @param deptCode Gateway에서 전달받은 부서 코드 (선택적)
   * @param officeId Gateway에서 전달받은 사업장 ID (선택적)
   * @param roles    Gateway에서 전달받은 역할 목록 (쉼표로 구분된 문자열, 선택적)
   * @return 생성된 Authentication 객체
   */
  public Authentication getAuthenticationForInternalUser(String userId, String empCode,
      String userName, String deptCode, String officeId, String roles) {
    // 역할 정보 파싱 및 GrantedAuthority 목록 생성
    // DB의 ROLE_NO는 숫자 형식(예: "0000000001")이므로, ROLE_ 접두사를 제거하여 원본 값 유지
    List<GrantedAuthority> authorities;
    if (StringUtils.hasText(roles)) {
      // 쉼표로 구분된 역할 목록을 파싱하여 GrantedAuthority 목록으로 변환
      authorities = java.util.Arrays.stream(roles.split(",")).map(String::trim)
          .filter(role -> !role.isEmpty()).map(role -> {
            // ROLE_ 접두사 제거 (DB의 ROLE_NO 형식과 일치시키기 위해)
            // 권한 체크 시에는 DB의 "0000000001"과 비교해야 하므로 ROLE_ 제거
            String authority = role.startsWith("ROLE_") ? role.substring(5) : role;
            // Spring Security에서는 ROLE_ 접두사가 필요하므로 다시 추가
            String securityAuthority = "ROLE_" + authority;
            return new SimpleGrantedAuthority(securityAuthority);
          }).collect(java.util.stream.Collectors.toList());

      // 역할이 없으면 기본 권한 설정
      if (authorities.isEmpty()) {
        authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
      }
    } else {
      // 역할 정보가 없으면 기본 권한 설정
      authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
    }

    // UserPrincipal 생성
    // roles는 원본 값(ROLE_ 접두사 제거된)을 유지하여 권한 체크 시 DB와 비교 가능하도록 함
    String rolesForPrincipal = StringUtils.hasText(roles) ? java.util.Arrays
        .stream(roles.split(",")).map(String::trim).filter(role -> !role.isEmpty())
        .map(role -> role.startsWith("ROLE_") ? role.substring(5) : role)
        .collect(java.util.stream.Collectors.joining(",")) : "";

    UserPrincipal userPrincipal = new UserPrincipal(userId, authorities,
        StringUtils.hasText(empCode) ? empCode : userId,
        StringUtils.hasText(userName) ? userName : userId,
        StringUtils.hasText(deptCode) ? deptCode : "",
        StringUtils.hasText(officeId) ? officeId : "OSE", // Default to OSE if empty? Or empty string. Let's keep
                                                          // consistent with others, maybe empty string, but User wants
                                                          // it "must be there". Let's use empty string or passed value.
        rolesForPrincipal);
    return new UsernamePasswordAuthenticationToken(userPrincipal, null, authorities);
  }

  // 현재 인증된 사용자의 UserPrincipal을 반환합니다.
  public Optional<UserPrincipal> getCurrentUserPrincipal() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null && authentication.getPrincipal() instanceof UserPrincipal) {
      return Optional.of((UserPrincipal) authentication.getPrincipal());
    }
    return Optional.empty();
  }

  // 현재 인증된 사용자의 ID를 반환합니다.
  public Optional<String> getCurrentUserId() {
    return getCurrentUserPrincipal().map(UserPrincipal::getUserId);
  }

  // 현재 인증된 사용자의 사원 코드를 반환합니다.
  public Optional<String> getCurrentEmpCode() {
    return getCurrentUserPrincipal().map(UserPrincipal::getEmpCode);
  }

  // 현재 인증된 사용자의 ID를 반환하되, 없으면 SYSTEM을 반환합니다.
  public String getCurrentUserIdOrSystem() {
    return getCurrentUserId().orElse("SYSTEM");
  }

  // 현재 인증된 사용자의 사원 코드를 반환하되, 없으면 SYSTEM을 반환합니다.
  public String getCurrentEmpCodeOrSystem() {
    return getCurrentEmpCode().orElse("SYSTEM");
  }

  // 현재 인증된 사용자의 이름을 반환합니다.
  public Optional<String> getCurrentUserName() {
    return getCurrentUserPrincipal().map(UserPrincipal::getUserName);
  }

  // 현재 인증된 사용자의 부서 코드를 반환합니다.
  public Optional<String> getCurrentDeptCode() {
    return getCurrentUserPrincipal().map(UserPrincipal::getDeptCode);
  }

  // 현재 인증된 사용자의 사업장 ID를 반환합니다.
  public Optional<String> getCurrentOfficeId() {
    return getCurrentUserPrincipal().map(UserPrincipal::getOfficeId);
  }
}

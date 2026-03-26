/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserPrincipal.java (common-lib)
 * 설명        : Spring Security에서 인증된 사용자의 상세 정보를 나타내는 UserDetails 구현체.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.user;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

@Getter
public class UserPrincipal extends User {
  private static final long serialVersionUID = 1998471672770419015L;
  private final String userId;
  private final String empCode;
  private final String userName;
  private final String deptCode;
  private final String officeId;
  private final String roles;
  // 필요한 경우 다른 사용자 정보 필드 추가

  // 기존 JWT 토큰에서 생성할 때 사용되는 생성자
  public UserPrincipal(String userId, String password,
      Collection<? extends GrantedAuthority> authorities, String empCode, String userName,
      String deptCode, String officeId, String roles) {
    super(userId, password, authorities);
    this.userId = userId;
    this.empCode = empCode;
    this.userName = userName;
    this.deptCode = deptCode;
    this.officeId = officeId;
    this.roles = roles;
  }

  // Gateway에서 넘어온 커스텀 헤더를 통해 Authentication 객체 생성 시 사용될 생성자
  // Gateway에서 비밀번호가 전달되지 않으므로 password는 빈 문자열로 설정합니다.
  public UserPrincipal(String userId, Collection<? extends GrantedAuthority> authorities,
      String empCode, String userName, String deptCode, String officeId, String roles) {
    super(userId, "", authorities); // password는 빈 문자열로 설정
    this.userId = userId;
    this.empCode = empCode;
    this.userName = userName;
    this.deptCode = deptCode;
    this.officeId = officeId;
    this.roles = roles;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null || getClass() != obj.getClass())
      return false;
    if (!super.equals(obj))
      return false;
    UserPrincipal that = (UserPrincipal) obj;
    return userId.equals(that.userId); // empCode, userName, deptCode도 포함할지 고려
  }

  @Override
  public int hashCode() {
    return super.hashCode();
  }
}

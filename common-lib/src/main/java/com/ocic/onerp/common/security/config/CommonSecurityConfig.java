/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CommonSecurityConfig.java
 * 설명        : 모든 마이크로서비스에서 공통으로 사용될 Spring Security 설정 (PasswordEncoder 포함)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.apache.commons.codec.digest.DigestUtils;

@Configuration
public class CommonSecurityConfig {

  /**
   * <pre>
   * 1. MethodName : passwordEncoder
   * 2. Description: Oracle의 DBMS_CRYPTO.HASH(PASSWORD, 3) (SHA-1) 방식에 맞춰
   *                 비밀번호 인코딩/매칭 로직을 제공하는 커스텀 PasswordEncoder를 정의합니다.
   *                 비밀번호 비교 시 입력된 비밀번호를 SHA-1 해싱 후 대문자로 변환하여 DB의 해시 값과 비교합니다.
   * </pre>
   * 
   * @return PasswordEncoder 인스턴스
   */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new PasswordEncoder() {
      @Override
      public String encode(CharSequence rawPassword) {
        // 새로운 비밀번호를 저장할 경우 SHA-1 해싱 후 대문자로 변환하여 반환
        return DigestUtils.sha1Hex(rawPassword.toString()).toUpperCase();
      }

      @Override
      public boolean matches(CharSequence rawPassword, String encodedPassword) {
        // 입력된 비밀번호(rawPassword)를 SHA-1으로 해싱 후 대문자로 변환
        String hashedRawPassword = DigestUtils.sha1Hex(rawPassword.toString());
        String upperCaseHashedRawPassword = hashedRawPassword.toUpperCase();

        // DB에서 가져온 encodedPassword (대문자 SHA-1임을 가정)와 비교
        return upperCaseHashedRawPassword.equals(encodedPassword);
      }
    };
  }
}

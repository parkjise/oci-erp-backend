/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SecurityConfig.java (auth-service)
 * 설명        : auth-service 모듈의 Spring Security 설정
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.config;

import com.ocic.onerp.common.config.CacheConfig;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.security.config.CommonSecurityConfig;
import com.ocic.onerp.common.security.filter.AuthorizationFilter;
import com.ocic.onerp.common.security.filter.InternalUserAuthenticationFilter;
import com.ocic.onerp.common.web.filter.LocaleSettingFilter; // <<--- common-lib로 이동하여 재활용

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
@Import({CommonSecurityConfig.class, CacheConfig.class})
public class SecurityConfig {

  private final SecurityContextUtils securityContextUtils;

  @Autowired(required = false)
  private AuthorizationFilter authorizationFilter;

  @Bean
  public InternalUserAuthenticationFilter internalUserAuthenticationFilter() {
    return new InternalUserAuthenticationFilter(securityContextUtils);
  }

  @Bean
  public LocaleSettingFilter localeSettingFilter() {
    return new LocaleSettingFilter();
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.csrf(CsrfConfigurer::disable)
        .authorizeHttpRequests(authorize -> authorize
            .requestMatchers("/auth/login", "/auth/refresh", "/auth/logout","/auth/reset-password","/auth/change-initial-password", "/auth/resources/**",
                "/v3/api-docs/**", "/swagger-ui.html", "/swagger-ui/**", "/webjars/**",
                "/actuator/**", "/favicon.ico")
            .permitAll().anyRequest().authenticated())
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

    http.addFilterBefore(localeSettingFilter(), UsernamePasswordAuthenticationFilter.class);
    http.addFilterBefore(internalUserAuthenticationFilter(),
        UsernamePasswordAuthenticationFilter.class);
    if (authorizationFilter != null) {
      http.addFilterAfter(authorizationFilter, InternalUserAuthenticationFilter.class);
    }

    return http.build();
  }
}

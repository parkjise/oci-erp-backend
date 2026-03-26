/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LocaleSettingFilter.java (common-lib)
 * 설명        : 요청의 Locale 정보를 파싱하여 컨텍스트에 설정하는 필터.
 *              Gateway에서 X-User-Locale 헤더를 전달하면 이를 우선 사용하고,
 *              없다면 Accept-Language 헤더를 사용합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.web.filter;

import java.io.IOException;
import java.util.Locale;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ocic.onerp.common.constants.OnerpConstants;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LocaleSettingFilter extends OncePerRequestFilter {

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {
    Locale requestLocale;
    String path = request.getRequestURI();

    // Gateway가 전달한 X-User-Locale 헤더를 우선적으로 확인
    String gatewayLocaleHeader = request.getHeader(OnerpConstants.LOCALE_HEADER);
    if (StringUtils.hasText(gatewayLocaleHeader)) {
      requestLocale = Locale.forLanguageTag(gatewayLocaleHeader.split(",")[0]);
      log.info("LocaleSettingFilter: Using X-User-Locale header '{}' for path: {}",
          gatewayLocaleHeader, path);
    } else {
      requestLocale = Locale.forLanguageTag(OnerpConstants.DEFAULT_LOCALE);
    }

    LocaleContextHolder.setLocale(requestLocale);

    try {
      filterChain.doFilter(request, response);
    } finally {
      LocaleContextHolder.resetLocaleContext(); // 요청 처리 후 Locale 컨텍스트 초기화
    }
  }
}

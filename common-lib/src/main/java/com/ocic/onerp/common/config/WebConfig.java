/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WebConfig.java (common-lib)
 * 설명        :
 * 변경이력    :
 * - 2026.01.02 : 윤동수 (최초작성)
 */
package com.ocic.onerp.common.config;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullFormatter;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
  @Override
  public void addFormatters(FormatterRegistry registry) {
    WebMvcConfigurer.super.addFormatters(registry);
    /*
      Controller의 GetMapping의 String RequestParam에 또는
      ParameterObject인 클래스의 String 멤버변수에
      @com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull를 붙여두면
      해당 String Parameter가 Blank일 때 null로 들어오게 해준다.
     */
    registry.addFormatterForFieldAnnotation(new StringTrimAndReplcEtyToNullFormatter());
  }
}

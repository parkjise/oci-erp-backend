/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StringTrimAndReplcEtyToNullFormatter.java (common-lib)
 * 설명        : @com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull의 로직 처리
 * 변경이력    :
 * - 2026.01.02 : 윤동수 (최초작성)
 */
package com.ocic.onerp.common.util;

import java.util.Collections;
import java.util.Set;

import org.springframework.format.AnnotationFormatterFactory;
import org.springframework.format.Parser;
import org.springframework.format.Printer;

public class StringTrimAndReplcEtyToNullFormatter implements
    AnnotationFormatterFactory<StringTrimAndReplcEtyToNull> {
  @Override
  public Set<Class<?>> getFieldTypes() {
    // 이 어노테이션은 오직 String 타입의 필드/파라미터에만 적용되도록 제한합니다.
    return Collections.singleton(String.class);
  }

  @Override
  public Printer<?> getPrinter(StringTrimAndReplcEtyToNull annotation, Class<?> fieldType) {
    return (object, locale) -> (String) object;
  }

  @Override
  public Parser<?> getParser(StringTrimAndReplcEtyToNull annotation, Class<?> fieldType) {
    return (text, locale) -> {
      if (text == null || text.isBlank()) return null;
      return text.trim();
    };
  }
}

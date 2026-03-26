/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ISODateValidator.java (fcm-service)
 * 설명        : ISO-8601(yyyy-MM-dd) 형식 검증
 * 변경이력    :
 * - 2025.12.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ISODateValidator implements ConstraintValidator<ISODate, String> {

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    /*
      null을 허용하지 않으려면 필드에 @NotNull을 함께 사용하는 것으로 검증.
      @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)를 함께 사용 권장
     */
    if (value == null) {
      return true;
    }
    if (value.length() != 10) {
      return false;
    }
    try {
      DateTimeFormatter.ISO_LOCAL_DATE.parse(value);
    } catch (DateTimeParseException e) {
      return false;
    }
    return true;
  }
}

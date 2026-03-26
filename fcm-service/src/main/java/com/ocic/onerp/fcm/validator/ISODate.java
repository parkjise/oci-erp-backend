/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ISODate.java (fcm-service)
 * 설명        : ISO-8601(yyyy-MM-dd) 형식 검증
 * 변경이력    :
 * - 2025.12.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * null이어도 통과하도록 구현되어 있으므로(필수값이 아니도록),
 * null을 허용하지 않으려면 필드에 @NotNull을 함께 사용하는 것으로 검증.
 * @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)를 함께 사용 권장
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ISODateValidator.class)
public @interface ISODate {
  String message() default "ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.";
  Class<?>[] groups() default {};
  Class<? extends Payload>[] payload() default {};
}

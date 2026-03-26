/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StringTrimAndReplcEtyToNull.java (common-lib)
 * 설명        : Controller의 GetMapping의 String RequestParam에 또는
 *              ParameterObject인 클래스의 String 멤버변수에
 *              해당 어노테이션을 붙여두면 Blank일 때 null로 들어오게 해준다.
 * 변경이력    :
 * - 2026.01.02 : 윤동수 (최초작성)
 */
package com.ocic.onerp.common.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface StringTrimAndReplcEtyToNull {
}

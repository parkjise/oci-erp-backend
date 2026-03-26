/**
 * 프로젝트 명 : ONERP
 * 파일 명 : CustomAnnotationProcessor.java (common-lib)
 * 설명 : 특정 어노테이션이 지정한 타입에만 사용되었는지 컴파일 단계에서 검증한다.
 * 변경이력 :
 * - 2026.01.02 : 윤동수 (최초작성)
 */
package com.ocic.onerp.common.processor;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import javax.tools.Diagnostic;
import java.util.Set;

// 커스텀 어노테이션들 목록으로 추가
@SupportedAnnotationTypes({
    "com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull",
})
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class CustomAnnotationProcessor extends AbstractProcessor {

  private static final String TYPE_NAME_STRING = "java.lang.String";

  @Override
  public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
    TypeElement stringType = processingEnv.getElementUtils().getTypeElement(TYPE_NAME_STRING);
    if (stringType == null) {
      return false;
    }
    TypeMirror stringMirror = stringType.asType();

    // 어노테이션별로 for문 추가 작성
    for (Element element : roundEnv.getElementsAnnotatedWith(StringTrimAndReplcEtyToNull.class)) {
      TypeMirror elementType = element.asType();

      // 타입이 String이 아니면 에러 발생
      if (!processingEnv.getTypeUtils().isSameType(elementType, stringMirror)) {
        processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR,
            "@StringTrimAndReplcEtyToNull은 String에만 붙일 수 있습니다.",
            element);
      }
    }
    return true;
  }
}

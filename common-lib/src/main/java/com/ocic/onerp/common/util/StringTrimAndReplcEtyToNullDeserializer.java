/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StringTrimAndReplcEtyToNullDeserializer.java (common-lib)
 * 설명        : JSON Request Body를 가져올 때, String 필드를 Trim하고, 비어있다면 대신 null로 치환한 결과를 사용.
 * 변경이력    :
 * - 2025.12.05 : 윤동수 (최초작성)
 */
package com.ocic.onerp.common.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;

public class StringTrimAndReplcEtyToNullDeserializer extends JsonDeserializer<String> {

  @Override
  public String deserialize(
      JsonParser jsonParser,
      DeserializationContext deserializationContext) throws IOException {
    String value = jsonParser.getValueAsString();
    if (value == null) {
      return null;
    }
    if (value.isBlank()) {
      return null;
    }
    return value.trim();
  }
}

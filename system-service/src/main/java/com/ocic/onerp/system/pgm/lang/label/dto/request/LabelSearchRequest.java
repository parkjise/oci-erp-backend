/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LabelSearchRequest.java (system-service)
 * 설명        : 다국어 라벨 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성, LanguageLabelSearchRequest에서 LabelSearchRequest로 변경)
 */
package com.ocic.onerp.system.pgm.lang.label.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 다국어 라벨 검색 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "다국어 라벨 검색 요청 DTO")
public class LabelSearchRequest {

  @Schema(description = "언어 코드", example = "ko")
  private String asLang;

  @Schema(description = "레이블 키", example = "menu.login")
  private String asKey;

  @Schema(description = "레이블 단어", example = "로그인")
  private String asWord;
}


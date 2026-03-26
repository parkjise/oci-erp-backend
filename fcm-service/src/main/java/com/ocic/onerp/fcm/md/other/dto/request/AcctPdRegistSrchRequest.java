/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistSrchRequest.java (fcm-service)
 * 설명        : 회계기간 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "회계기간 등록 검색 요청 DTO")
public class AcctPdRegistSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "연도", example = "2025")
  @Pattern(regexp = "^(\\d{4})$", message = "asYear: 4자리 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asYear;
  
  @Schema(description = "다음연도", example = "2026")
  @Pattern(regexp = "^(\\d{4})$", message = "asNextYear: 4자리 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asNextYear;
}

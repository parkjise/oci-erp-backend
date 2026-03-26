/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAFixCodeSrchRequest.java (fcm-service)
 * 설명        : 고정자산 분류 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@Schema(description = "고정자산 분류 검색 요청 DTO")
public class FAFixCodeSrchRequest {

  @Schema(description = "사무소ID", example = "OSE")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "검색어(세부분류, 세부분류명)", example = "1")
  @StringTrimAndReplcEtyToNull
  private String asKeyword;

  @Schema(description = "고정자산 세부분류", example = "001")
  @StringTrimAndReplcEtyToNull
  private String asScode;

  @Schema(description = "고정자산 대분류", example = "A1")
  @StringTrimAndReplcEtyToNull
  private String asLcode;

  @Schema(description = "고정자산 세부분류명", example = "토지 001")
  @StringTrimAndReplcEtyToNull
  private String asScodeName;

  @JsonIgnore
  public String getAsLikeKeyword() {
    if (this.asKeyword == null) {
      return null;
    }
    return "%" + this.asKeyword + "%";
  }

}

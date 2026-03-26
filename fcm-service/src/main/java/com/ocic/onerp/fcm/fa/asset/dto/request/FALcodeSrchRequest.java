/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FALcodeSrchRequest.java (fcm-service)
 * 설명        : 고정자산 대분류 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Schema(description = "고정자산 대분류 검색 요청 DTO")
public class FALcodeSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "검색어", example = "A1")
  private String asKeyword;

  @JsonIgnore
  private String asLcode;

  // ------------------------------

  @JsonIgnore
  public String getAsLikeKeyword() {
    if (this.asKeyword == null) {
      return null;
    }
    return "%" + this.asKeyword + "%";
  }

  // ------------------------------

  public FALcodeSrchRequest(FAScodeSaveData scodeSaveData) {
    this.asOfficeId = scodeSaveData.getOfficeId();
    this.asLcode = scodeSaveData.getLcode();
  }

}

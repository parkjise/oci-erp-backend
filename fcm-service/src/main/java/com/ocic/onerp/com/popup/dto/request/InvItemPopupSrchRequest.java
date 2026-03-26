/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvItemPopupSrchRequest.java (fcm-service)
 * 설명        : 품목 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.23 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;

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
@Schema(description = "품목 조회 팝업 검색 요청 DTO")
public class InvItemPopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  @NotBlank(message = "asOfficeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "조직ID", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "검색어", example = "")
  @StringTrimAndReplcEtyToNull
  private String asKeyword;

  @JsonIgnore
  public String getAsLikeKeyword() {
    if (this.asKeyword == null) {
      return null;
    }
    return "%" + this.asKeyword + "%";
  }

}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAAssetMasterSrchRequest.java (fcm-service)
 * 설명        : 고정자산 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : 윤동수 (최초 작성)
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
@Schema(description = "고정자산 팝업 검색 요청 DTO")
public class FAAssetMasterSrchRequest {

  @Schema(description = "사무소ID", example = "OSE")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "사업장", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "검색어(자산코드, 자산명)", example = "1")
  @StringTrimAndReplcEtyToNull
  private String asFixcde;

  @Schema(description = "자산코드", example = "Q10010001")
  @StringTrimAndReplcEtyToNull
  private String asAssetCode;

  @JsonIgnore
  public String getAsLikeFixcde() {
    if (this.asFixcde == null) {
      return null;
    }
    return "%" + this.asFixcde.toUpperCase() + "%";
  }

}

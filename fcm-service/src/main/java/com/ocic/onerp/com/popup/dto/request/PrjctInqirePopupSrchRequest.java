/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrjctInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 프로젝트 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "프로젝트 조회 팝업 검색 요청 DTO")
public class PrjctInqirePopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;

  @Schema(description = "조직ID", example = "")
  private String asOrgId;

  @Schema(description = "검색어", example = "")
  private String asFind;

  @Schema(description = "사용여부", example = "Y")
  private String asUseYn;

  @Schema(description = "실프로젝트여부", example = "Y")
  @StringTrimAndReplcEtyToNull
  private String asActPjYn;

  @Schema(description = "진행중여부", example = "Y")
  @StringTrimAndReplcEtyToNull
  private String asDateIngYn;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProcsCodePopupSrchRequest.java (fcm-service)
 * 설명        : 공정코드 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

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
@Schema(description = "공정코드 조회 팝업 검색 요청 DTO")
public class ProcsCodePopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;

  @Schema(description = "조직ID", example = "")
  private String asOrgId;

  @Schema(description = "공정코드", example = "")
  private String asCostCode;

  @Schema(description = "공정레벨", example = "")
  private String asCostLevel;

  @Schema(description = "공정부문", example = "")
  private String asCostPart;

  @Schema(description = "상위공정코드1", example = "")
  private String asHighCostCode1;

  @Schema(description = "사용여부", example = "Y")
  private String asEnabledFlag;

  @Schema(description = "인사 사용여부", example = "Y")
  private String asPaySet;
}

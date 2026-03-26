/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProcsCodePopupListResponse.java (fcm-service)
 * 설명        : 공정코드 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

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
@Schema(description = "공정코드 조회 팝업 목록 응답 DTO")
public class ProcsCodePopupListResponse {

  @Schema(description = "대표사무소", example = "OSE")
  private String officeId;

  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;

  @Schema(description = "공정코드", example = "CST001")
  private String costCode;

  @Schema(description = "공정코드명", example = "제조공정")
  private String costCodeName;

  @Schema(description = "공정레벨", example = "1")
  private String costLevel;

  @Schema(description = "공정부문", example = "01")
  private String costPart;

  @Schema(description = "사용여부", example = "Y")
  private String enabledFlag;
}

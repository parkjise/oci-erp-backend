/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrjctInqirePopupListResponse.java (fcm-service)
 * 설명        : 프로젝트 조회 팝업 목록 응답 DTO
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
@Schema(description = "프로젝트 조회 팝업 목록 응답 DTO")
public class PrjctInqirePopupListResponse {

  @Schema(description = "프로젝트ID", example = "PRJ001")
  private String projectId;

  @Schema(description = "프로젝트명", example = "신규 프로젝트")
  private String projectName;

  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;
}

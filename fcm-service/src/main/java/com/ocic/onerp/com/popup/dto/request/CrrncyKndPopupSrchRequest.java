/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CrrncyKndPopupSrchRequest.java (fcm-service)
 * 설명        : 화폐종류 팝업 검색 요청 DTO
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
@Schema(description = "화폐종류 팝업 검색 요청 DTO")
public class CrrncyKndPopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;

  @Schema(description = "모듈", example = "")
  private String asModule;

  @Schema(description = "타입", example = "")
  private String asType;

  @Schema(description = "코드", example = "")
  private String asCode;
}

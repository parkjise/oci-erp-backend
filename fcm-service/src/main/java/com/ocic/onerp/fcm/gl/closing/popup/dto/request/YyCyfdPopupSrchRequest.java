/*
 * 프로젝트 명  : ONERP
 * 파일 명     : YyCyfdPopupSrchRequest.java (fcm-service)
 * 설명        : 연이월 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "연이월 팝업 검색 요청")
public class YyCyfdPopupSrchRequest {

  @Schema(description = "대표사업장 ID", example = "HO")
  private String asRpsnOfficeId;

  @Schema(description = "사업장 ID", example = "HO")
  private String asOfficeId;

  @Schema(description = "회계연도(시작)", example = "2024")
  private String asYearFr;

  @Schema(description = "회계연도(종료)", example = "2025")
  private String asYearTo;

  @Schema(description = "사용자 ID", example = "USER01")
  private String asUserId;

  @Schema(description = "프로그램 ID", example = "YyCyfdPopup")
  private String asProgramId;

  @Schema(description = "터미널 ID", example = "TERM01")
  private String asTerminalId;
}



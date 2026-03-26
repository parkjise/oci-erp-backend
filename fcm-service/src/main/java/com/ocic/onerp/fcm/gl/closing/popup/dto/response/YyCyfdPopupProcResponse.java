/*
 * 프로젝트 명  : ONERP
 * 파일 명     : YyCyfdPopupProcResponse.java (fcm-service)
 * 설명        : 연이월 팝업 처리 응답 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "연이월 팝업 처리 응답")
public class YyCyfdPopupProcResponse {

  @Schema(description = "처리 결과", example = "OK")
  private String pResult;
}



/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtClosPopupProcResponse.java (fcm-service)
 * 설명        : 월마감 팝업 프로시저 응답 DTO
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
@Schema(description = "월마감 팝업 프로시저 응답")
public class MtClosPopupProcResponse {

  @Schema(description = "결과", example = "OK")
  private String result;
}



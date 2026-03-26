/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrdlstSeInqirePopupListResponse.java (fcm-service)
 * 설명        : 품목군 조회 팝업 목록 응답 DTO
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
@Schema(description = "품목군 조회 팝업 목록 응답 DTO")
public class PrdlstSeInqirePopupListResponse {

  @Schema(description = "품목군", example = "RM")
  private String itemGroup;

  @Schema(description = "품목군명", example = "원자재")
  private String itemGroupName;
}

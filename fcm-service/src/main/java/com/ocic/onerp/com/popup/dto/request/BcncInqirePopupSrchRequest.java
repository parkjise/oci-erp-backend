/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BcncInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 거래처 조회 팝업 검색 요청 DTO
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
@Schema(description = "거래처 조회 팝업 검색 요청 DTO")
public class BcncInqirePopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;

  @Schema(description = "사용여부", example = "Y")
  private String asUseYno;

  @Schema(description = "거래처구분", example = "")
  private String asCustType;

  @Schema(description = "거래처번호", example = "")
  private String asCustno;
}

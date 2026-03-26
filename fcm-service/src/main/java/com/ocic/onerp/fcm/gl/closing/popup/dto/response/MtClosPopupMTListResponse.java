/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtClosPopupMTListResponse.java (fcm-service)
 * 설명        : 월마감 팝업 월 목록 응답 DTO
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
@Schema(description = "월마감 팝업 월 목록 응답")
public class MtClosPopupMTListResponse {

  @Schema(description = "사업장 ID")
  private String officeId;

  @Schema(description = "회계연도")
  private String accYear;

  @Schema(description = "기간번호")
  private String periodNum;

  @Schema(description = "기간명")
  private String periodName;

  @Schema(description = "시작일")
  private String dateF;

  @Schema(description = "종료일")
  private String dateT;

  @Schema(description = "조정여부")
  private String adjustFlag;

  @Schema(description = "연월")
  private String yymm;
}



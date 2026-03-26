/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtClosPopupSrchRequest.java (fcm-service)
 * 설명        : 월마감 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "월마감 팝업 검색 요청")
public class MtClosPopupSrchRequest {

  @Schema(description = "사업장 ID", example = "HO")
  @NotBlank(message = "사업장 ID는 필수입니다.")
  private String officeId;

  @Schema(description = "회계연도", example = "2025")
  private String year;

  @Schema(description = "기간명", example = "202501")
  private String periodName;

  @Schema(description = "조정여부", example = "N")
  private String adjustFlag;
}



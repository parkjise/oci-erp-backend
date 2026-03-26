/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrdlstCodeInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 품목코드 조회 팝업 검색 요청 DTO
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
@Schema(description = "품목코드 조회 팝업 검색 요청 DTO")
public class PrdlstCodeInqirePopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;

  @Schema(description = "조직ID", example = "")
  private String asOrgId;

  @Schema(description = "품목코드", example = "")
  private String asMatcode;

  @Schema(description = "품목군", example = "")
  private String asMatclass;

  @Schema(description = "사용여부", example = "Y")
  private String asEnabledFlag;
}

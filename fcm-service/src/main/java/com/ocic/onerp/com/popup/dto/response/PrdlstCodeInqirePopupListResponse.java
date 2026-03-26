/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrdlstCodeInqirePopupListResponse.java (fcm-service)
 * 설명        : 품목코드 조회 팝업 목록 응답 DTO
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
@Schema(description = "품목코드 조회 팝업 목록 응답 DTO")
public class PrdlstCodeInqirePopupListResponse {

  @Schema(description = "품목코드ID", example = "1")
  private String matcodeId;

  @Schema(description = "품목코드", example = "MAT001")
  private String matcode;

  @Schema(description = "품목명", example = "원자재")
  private String matname;

  @Schema(description = "단위", example = "EA")
  private String matunit;

  @Schema(description = "품목군", example = "RM")
  private String matclass;

  @Schema(description = "사용여부", example = "Y")
  private String enabledFlag;
}

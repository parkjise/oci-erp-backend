/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WrterInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 작성자 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.18 : LeeSangChan (최초 작성)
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
@Schema(description = "작성자 조회 팝업 검색 요청 DTO")
public class WrterInqirePopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;

  @Schema(description = "부서코드", example = "")
  private String asDeptCode;

  @Schema(description = "사용자ID", example = "")
  private String asUserId;
}

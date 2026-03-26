/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 부서 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "부서 조회 팝업 검색 요청 DTO")
public class DeptInqirePopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;

  @Schema(description = "검색어", example = "")
  private String asFind;

  @Schema(description = "기준일자", example = "20251211")
  private String asStndDate;

  @JsonIgnore
  private String asDeptCde;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkOrderInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 작업지시(W/O) 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.05 : (최초 작성)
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
@Schema(description = "작업지시(W/O) 조회 팝업 검색 요청 DTO")
public class WorkOrderInqirePopupSrchRequest {

  @Schema(description = "대표사무소", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  private String asOfficeId;

  @Schema(description = "사업장ID", example = "1000", requiredMode = Schema.RequiredMode.REQUIRED)
  private String asOrgId;

  @Schema(description = "요청부서", example = "")
  private String asReqDept;

  @Schema(description = "검색어(제목)", example = "")
  private String asFind;

  @Schema(description = "조회시작일(YYYYMMDD)", example = "20260101")
  private String asFrDate;

  @Schema(description = "조회종료일(YYYYMMDD)", example = "20261231")
  private String asToDate;
}

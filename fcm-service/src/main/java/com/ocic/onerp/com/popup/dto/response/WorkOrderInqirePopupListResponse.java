/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkOrderInqirePopupListResponse.java (fcm-service)
 * 설명        : 작업지시(W/O) 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.05 : (최초 작성)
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
@Schema(description = "작업지시(W/O) 조회 팝업 목록 응답 DTO")
public class WorkOrderInqirePopupListResponse {

  @Schema(description = "작업지시ID", example = "12345")
  private String woId;

  @Schema(description = "작업지시번호", example = "1001")
  private String woNo;

  @Schema(description = "요청부서코드", example = "DEPT001")
  private String reqDept;

  @Schema(description = "요청부서명", example = "생산부")
  private String reqDeptName;

  @Schema(description = "요청담당", example = "홍길동")
  private String reqCharge;

  @Schema(description = "요청자사번", example = "EMP001")
  private String reqEmpCode;

  @Schema(description = "요청자명", example = "홍길동")
  private String reqEmpName;

  @Schema(description = "요청일자(YYYYMMDD)", example = "20260205")
  private String reqDate;

  @Schema(description = "요청제목", example = "설비 점검 요청")
  private String reqTitle;
}

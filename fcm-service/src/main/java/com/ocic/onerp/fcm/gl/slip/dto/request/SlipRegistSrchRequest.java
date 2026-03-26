/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistSrchRequest.java (fcm-service)
 * 설명        : 전표 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.request;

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
@Schema(description = "전표 등록 검색 요청 DTO")
public class SlipRegistSrchRequest {
  
  @Schema(description = "대표사무소", example = "OSE")
  private String asRpsnOffice;
  
  @Schema(description = "회계전표ID", example = "")
  private String slpHeaderId;
  
  @Schema(description = "시산사업장", example = "")
  private String dvs;
  
  @Schema(description = "전표일자 시작", example = "20251101")
  private String dateFr;
  
  @Schema(description = "전표일자 종료", example = "20251124")
  private String dateTr;
  
  @Schema(description = "전표일자", example = "20251124")
  private String asBltDate;
  
  @Schema(description = "전표구분", example = "")
  private String slipType;
  
  @Schema(description = "이체원천", example = "")
  private String slipExptnSrc;
  
  @Schema(description = "화폐", example = "")
  private String currency;
  
  @Schema(description = "화폐명", example = "")
  private String currencyNme;
  
  @Schema(description = "작성부서", example = "")
  private String makeDept;
  
  @Schema(description = "작성부서명", example = "")
  private String makeDeptName;
  
  @Schema(description = "전기여부", example = "")
  private String posted;
  
  @Schema(description = "적요", example = "")
  private String description;
  
  @Schema(description = "작성자", example = "")
  private String makeUser;
  
  @Schema(description = "작성자명", example = "")
  private String makeUserName;
  
  @Schema(description = "기준화폐", example = "KRW")
  private String asGCurr;
  
  @Schema(description = "기준화폐 소수점", example = "0")
  private String asGCurrDeci;
  
  @Schema(description = "기준화폐 포맷", example = "###,###,###")
  private String asGCurrFormat;
}




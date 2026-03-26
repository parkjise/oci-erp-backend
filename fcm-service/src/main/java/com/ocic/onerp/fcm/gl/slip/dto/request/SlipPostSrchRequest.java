/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostSrchRequest.java (fcm-service)
 * 설명        : 전표 전기 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.02 : LeeSangChan (최초 작성)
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
@Schema(description = "전표 전기 검색 요청 DTO")
public class SlipPostSrchRequest {

  @Schema(description = "대표사무소ID", example = "OSE")
  private String asRpsnOfficeId;

  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;

  @Schema(description = "부서", example = "%")
  private String asDept;

  @Schema(description = "시작일자", example = "20251201")
  private String asFrDate;

  @Schema(description = "종료일자", example = "20251231")
  private String asToDate;

  @Schema(description = "전기여부 (Y: 전기, N: 미전기)", example = "Y")
  private String asTgt;

  @Schema(description = "전표유형", example = "")
  private String asSlipType;

  @Schema(description = "사업부", example = "")
  private String asDvs;

  @Schema(description = "전표발생원천", example = "")
  private String asSlipExptnSrc;

  @Schema(description = "적요", example = "")
  private String asRem;

  @Schema(description = "기준화폐", example = "KRW")
  private String asGCurr;

  @Schema(description = "기준화폐 소수점", example = "0")
  private String asGCurrDeci;

  @Schema(description = "기준화폐 포맷", example = "###,###,###")
  private String asGCurrFormat;

  @Schema(description = "전표번호", example = "")
  private String asSlipNo;
}




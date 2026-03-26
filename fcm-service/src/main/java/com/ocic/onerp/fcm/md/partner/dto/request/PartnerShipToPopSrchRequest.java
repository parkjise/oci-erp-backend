/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToPopSrchRequest.java (fcm-service)
 * 설명        : 팝업 검색 - 거래처 Ship To 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "팝업 검색 - 거래처 Ship To 검색 요청 DTO")
public class PartnerShipToPopSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;

  @Schema(description = "영업사원", example = "")
  private String asSalesMan;

  @Schema(description = "사업장", example = "HO")
  private String asOrgId;
  
  @Schema(description = "검색어", example = "000001")
  private String asCustno;
  
  @Schema(description = "거래처구분 (A:매출, B:매입, C:매출+매입)", example = "C")
  private String asCustnoGb;
}





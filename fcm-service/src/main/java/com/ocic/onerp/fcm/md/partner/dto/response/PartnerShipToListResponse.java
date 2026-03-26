/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToListResponse.java (fcm-service)
 * 설명        : 거래처 SHIP TO 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.response;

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
@Schema(description = "거래처 SHIP TO 등록 목록 응답 DTO")
public class PartnerShipToListResponse {
  
  @Schema(description = "거래처명", example = "테스트 거래처")
  private String custname;
  
  @Schema(description = "Site Name", example = "본사")
  private String shipName;
  
  @Schema(description = "거래처코드", example = "000001")
  private String custno;
  
  @Schema(description = "SHIP CUSTNO", example = "")
  private String shipCustno;
  
  @Schema(description = "SHIP_TO ID(Sequence) STRING", example = "1")
  private String shipIdstring;
  
  @Schema(description = "SHIP_TO ID(Sequence)", example = "1")
  private String shipId;
  
  @Schema(description = "사업자번호", example = "123-45-67890")
  private String regtno;
  
  @Schema(description = "Primary", example = "Y")
  private String primaryChk;
  
  @Schema(description = "주소", example = "서울시 강남구")
  private String shipAddr;
}





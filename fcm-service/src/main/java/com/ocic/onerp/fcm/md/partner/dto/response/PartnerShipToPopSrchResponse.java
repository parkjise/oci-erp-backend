/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToPopSrchResponse.java (fcm-service)
 * 설명        : 팝업 검색 - 거래처 SHIP TO 검색 DTO
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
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
@Schema(description = "팝업 검색 - 거래처 SHIP TO 검색 DTO")
public class PartnerShipToPopSrchResponse {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "거래처코드", example = "000001")
  private String custno;
  
  @Schema(description = "거래처명", example = "테스트 거래처")
  private String custname;
  
  @Schema(description = "거래처 영문명", example = "Test Customer")
  private String custename;

  @Schema(description = "SHIP CUSTNO", example = "")
  private String shipCustno;

  @Schema(description = "Site Name", example = "본사")
  private String shipName;

  @Schema(description = "Primary", example = "Y")
  private String primaryChk;

  @Schema(description = "국가코드", example = "")
  private String nationalCde;

  @Schema(description = "조직ID", example = "MHD")
  private String orgId;

  @Schema(description = "조직명", example = "")
  private String orgName;

  @Schema(description = "영업사원", example = "EMP001")
  private String salesMan;

  @Schema(description = "SALE_GB", example = "")
  private String saleGb;

  @Schema(description = "화폐단위", example = "KRW")
  private String currency;

  @Schema(description = "매출부가세타입", example = "")
  private String vatType2;

  @Schema(description = "", example = "")
  private String vatType2Nme;

  @Schema(description = "", example = "")
  private String deptCde;

  @Schema(description = "", example = "")
  private String deptNme;

  @Schema(description = "사업자번호", example = "123-45-67890")
  private String regtno;

  @Schema(description = "업태", example = "도매 및 소매업")
  private String uptae;

  @Schema(description = "종목", example = "01")
  private String jong;

  @Schema(description = "사용여부", example = "Y")
  private String useYno;

  @Schema(description = "거래처구분", example = "A")
  private String custnoGb;

  @Schema(description = "", example = "")
  private String custnoGbNme;

  @Schema(description = "", example = "")
  private String ordType;

  @Schema(description = "", example = "")
  private String shipId;

  @Schema(description = "", example = "")
  private String shipAddr;

  @Schema(description = "", example = "")
  private String stlmTermAr;

  @Schema(description = "GST No.", example = "")
  private String binNo;

  @Schema(description = "", example = "")
  private String custAbbrv;

  @Schema(description = "CHANNEL1", example = "CH1")
  private String channel;

  @Schema(description = "CHANNEL2", example = "CH2")
  private String channel2;

  @Schema(description = "CHANNEL3", example = "CH3")
  private String channel3;

  @Schema(description = "CATEGORY1", example = "CAT1")
  private String category1;

  @Schema(description = "CATEGORY2", example = "CAT2")
  private String category2;

  @Schema(description = "CATEGORY3", example = "CAT3")
  private String category3;

  @Schema(description = "CATEGORY4", example = "CAT4")
  private String category4;

  @Schema(description = "BILL_TO", example = "")
  private String billToCust;

  @Schema(description = "PAY_TO", example = "")
  private String payToCust;

  @Schema(description = "전자세금계산서 e-Mail")
  private String emailId;
}





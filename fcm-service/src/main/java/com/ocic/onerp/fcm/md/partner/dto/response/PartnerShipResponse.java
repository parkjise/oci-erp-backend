/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipResponse.java (fcm-service)
 * 설명        : 거래처 등록 배송지 응답 DTO
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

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
@Schema(description = "거래처 등록 배송지 응답 DTO")
public class PartnerShipResponse {
  
  @Schema(description = "배송지ID", example = "")
  private String shipId;
  
  @Schema(description = "배송지거래처코드", example = "")
  private String shipCustno;
  
  @Schema(description = "배송지명", example = "")
  private String shipName;
  
  @Schema(description = "주요배송지여부", example = "Y")
  private String primaryChk;
  
  @Schema(description = "배송지주소", example = "")
  private String shipAddr;
  
  @Schema(description = "영업사원", example = "")
  private String salesMan;
  
  @Schema(description = "영업사원명", example = "")
  private String salesName;
  
  @Schema(description = "사용여부", example = "Y")
  private String useYn;
  
  @Schema(description = "채널1", example = "")
  private String channel;
  
  @Schema(description = "채널2", example = "")
  private String channel2;
  
  @Schema(description = "채널3", example = "")
  private String channel3;
  
  @Schema(description = "Territory1", example = "")
  private String category1;
  
  @Schema(description = "Territory2", example = "")
  private String category2;
  
  @Schema(description = "Territory3", example = "")
  private String category3;
  
  @Schema(description = "Territory4", example = "")
  private String category4;
  
  @Schema(description = "국가(country)", example = "")
  private String country;

  @Schema(description = "국가명", example = "대한민국")
  private String nationName;

  @Schema(description = "조직ID", example = "MHD")
  private String orgId;

  @Schema(description = "계약일", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate contractFrom;

  @Schema(description = "계약만료일", example = "2025-12-31")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate contractTo;

  @Schema(description = "담당자", example = "홍길동")
  private String chargeMan;

  @Schema(description = "전화번호", example = "02-1234-5678")
  private String phoneNum;

  @Schema(description = "DISPOSAL ORG ID", example = "")
  private String disposalOrgId;

  @Schema(description = "ATTRIBUTE1", example = "")
  private String attribute1;

  @Schema(description = "ATTRIBUTE2", example = "")
  private String attribute2;

  @Schema(description = "SITE FAX NO", example = "")
  private String siteFaxNo;

  @Schema(description = "CHARGE NUMBER", example = "")
  private String chargeNumber;

  @Schema(description = "화폐단위", example = "KRW")
  private String currency;
}






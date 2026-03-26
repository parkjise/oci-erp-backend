/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToShipResponse.java (fcm-service)
 * 설명        : 거래처 SHIP TO 등록 SHIP 정보 응답 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "거래처 SHIP TO 등록 SHIP 정보 응답 DTO")
public class PartnerShipToShipResponse {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "조직ID", example = "MHD")
  private String orgId;
  
  @Schema(description = "거래처코드", example = "000001")
  private String custno;
  
  @Schema(description = "거래처명", example = "테스트 거래처")
  private String custNme;
  
  @Schema(description = "SHIP_TO ID(Sequence)", example = "1")
  private String shipId;
  
  @Schema(description = "Primary", example = "Y")
  private String primaryChk;
  
  @Schema(description = "Site Name", example = "본사")
  private String shipName;
  
  @Schema(description = "Location", example = "")
  private String location;
  
  @Schema(description = "SHIP 주소", example = "서울시 강남구")
  private String shipAddr;
  
  @Schema(description = "REPORT YN", example = "N")
  private String reportYn;
  
  @Schema(description = "REPORT NUM", example = "")
  private String reportNum;
  
  @Schema(description = "계약일", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate contractFrom;
  
  @Schema(description = "계약만료일", example = "2025-12-31")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate contractTo;
  
  @Schema(description = "BILL YN", example = "N")
  private String billYn;
  
  @Schema(description = "GRADE", example = "")
  private String grade;
  
  @Schema(description = "영업사원", example = "EMP001")
  private String salesMan;
  
  @Schema(description = "영업사원명", example = "홍길동")
  private String salesNme;
  
  @Schema(description = "담당자", example = "홍길동")
  private String chargeMan;
  
  @Schema(description = "전화번호", example = "02-1234-5678")
  private String phoneNum;
  
  @Schema(description = "지급조건", example = "")
  private String paymentTerms;
  
  @Schema(description = "DISPOSAL ORG ID", example = "")
  private String disposalOrgId;
  
  @Schema(description = "HANDOVER", example = "")
  private String handover;
  
  @Schema(description = "ATTRIBUTE1", example = "")
  private String attribute1;
  
  @Schema(description = "ATTRIBUTE2", example = "")
  private String attribute2;
  
  @Schema(description = "ATTRIBUTE3", example = "")
  private String attribute3;
  
  @Schema(description = "ATTRIBUTE4", example = "")
  private String attribute4;
  
  @Schema(description = "ATTRIBUTE5", example = "")
  private String attribute5;
  
  @Schema(description = "ATTRIBUTE6", example = "")
  private String attribute6;
  
  @Schema(description = "ATTRIBUTE7", example = "")
  private String attribute7;
  
  @Schema(description = "ATTRIBUTE8", example = "")
  private String attribute8;
  
  @Schema(description = "ATTRIBUTE9", example = "")
  private String attribute9;
  
  @Schema(description = "ATTRIBUTE10", example = "")
  private String attribute10;

  @Schema(description = "최종수정일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastUpdateDate;

  @Schema(description = "최종수정자", example = "")
  private String lastUpdatedBy;

  @Schema(description = "", example = "")
  private String lastUpdatedIp;

  @Schema(description = "생성일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime creationDate;

  @Schema(description = "", example = "")
  private String createdBy;

  @Schema(description = "", example = "")
  private String createdIp;

  @Schema(description = "", example = "")
  private String programId;

  @Schema(description = "", example = "")
  private String terminalId;

  @Schema(description = "", example = "")
  private String disposalMathed;
  
  @Schema(description = "Site No.", example = "")
  private String shipCustno;
  
  @Schema(description = "사용여부", example = "Y")
  private String useYn;
  
  @Schema(description = "BIN BOX NAME", example = "")
  private String binBoxName;
  
  @Schema(description = "BIN BOX NAME2", example = "")
  private String binBoxName2;
  
  @Schema(description = "BIN BOX NAME3", example = "")
  private String binBoxName3;
  
  @Schema(description = "CONTRACT NAME", example = "")
  private String contractName;
  
  @Schema(description = "SITE GB", example = "")
  private String siteGb;
  
  @Schema(description = "SITE FAX NO", example = "")
  private String siteFaxNo;
  
  @Schema(description = "THROW OUT ADDR", example = "")
  private String throwOutAddr;
  
  @Schema(description = "BIN BOX TYPE2", example = "")
  private String binBoxType2;
  
  @Schema(description = "BIN BOX TYPE3", example = "")
  private String binBoxType3;
  
  @Schema(description = "CHARGE NUMBER", example = "")
  private String chargeNumber;
  
  @Schema(description = "YSALE", example = "1")
  private String ysale;
  
  @Schema(description = "CHANNEL", example = "CH1")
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
  
  @Schema(description = "우편번호", example = "")
  private String binBoxType;
  
  @Schema(description = "국가코드", example = "KOR")
  private String country;
  
  @Schema(description = "화폐단위", example = "KRW")
  private String currency;
  
  @Schema(description = "국가명", example = "대한민국")
  private String nationName;
  
  @Schema(description = "영업사원명", example = "홍길동")
  private String salesManName;
}





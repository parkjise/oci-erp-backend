/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToSaveData.java (fcm-service)
 * 설명        : 거래처 SHIP TO 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
@Schema(description = "거래처 SHIP TO 등록 데이터 DTO")
public class PartnerShipToSaveData {

  @Schema(description = "행 상태 (C:생성, U:수정)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U 중 하나여야 합니다.")
  @Pattern(regexp = "^([CU])$", message = "rowStatus: C/U 중 하나여야 합니다.")
  private String rowStatus;
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;
  
  @Schema(description = "조직ID", example = "MHD")
  private String orgId;
  
  @Schema(description = "거래처코드", example = "000001")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String custno;

  @Schema(description = "SHIP ID", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "shipId: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String shipId;
  
  @Schema(description = "Primary 체크", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "primaryChk: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String primaryChk;
  
  @Schema(description = "Site Name", example = "본사")
  private String shipName;
  
  @Schema(description = "Location", example = "")
  private String location;
  
  @Schema(description = "SHIP 주소", example = "서울시 강남구")
  private String shipAddr;
  
  @Schema(description = "REPORT YN", example = "N")
  @Pattern(regexp = "^([NY])$", message = "reportYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String reportYn;
  
  @Schema(description = "REPORT NUM", example = "")
  private String reportNum;

  @Schema(description = "계약일", example = "2025-12-01")
  @ISODate(message = "contractFrom: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String contractFrom;

  @Schema(description = "계약만료일", example = "2025-12-31")
  @ISODate(message = "contractTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String contractTo;
  
  @Schema(description = "BILL YN", example = "N")
  @Pattern(regexp = "^([NY])$", message = "billYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String billYn;
  
  @Schema(description = "GRADE", example = "")
  @Length(max = 1, message = "grade: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String grade;
  
  @Schema(description = "영업사원", example = "EMP001")
  private String salesMan;
  
  @Schema(description = "담당자", example = "홍길동")
  private String chargeMan;
  
  @Schema(description = "전화번호", example = "02-1234-5678")
  private String phoneNum;
  
  @Schema(description = "PAYMENT TERMS", example = "")
  private String paymentTerms;
  
  @Schema(description = "DISPOSAL ORG ID", example = "")
  @Length(max = 3, message = "disposalOrgId: 최대 3자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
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

  // SHIP_CUSTNO 는 SHIP_ID 와 동일하며, 임의로 바꾸지 않도록 해 둠.
//  @Schema(description = "SHIP CUSTNO", example = "")
//  private String shipCustno;
  
  @Schema(description = "사용구분", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "useYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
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
  @Length(max = 1, message = "ysale: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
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
  
  @Schema(description = "BIN BOX TYPE", example = "")
  private String binBoxType;
  
  @Schema(description = "국가코드", example = "KOR")
  private String country;
  
  @Schema(description = "화폐단위", example = "KRW")
  private String currency;
  
  @Schema(description = "DISPOSAL MATHED", example = "")
  private String disposalMathed;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  private String programId = "FCM-SERVICE";

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    if (this.programId == null) {
      return "FCM-SERVICE";
    }
    return this.programId;
  }

  // ------------------------------

  @JsonIgnore
  public LocalDate getDateContractFrom() {
    if (this.contractFrom == null) {
      return null;
    }
    return LocalDate.parse(this.contractFrom, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateContractTo() {
    if (this.contractTo == null) {
      return null;
    }
    return LocalDate.parse(this.contractTo, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public Long getLongShipId() {
    if (this.shipId == null) {
      return null;
    }
    return Long.parseLong(this.shipId);
  }
}


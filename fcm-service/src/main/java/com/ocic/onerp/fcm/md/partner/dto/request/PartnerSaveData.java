/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerSaveData.java (fcm-service)
 * 설명        : 거래처 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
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
@Schema(description = "거래처 등록 데이터 DTO")
public class PartnerSaveData {

  @Schema(description = "행 상태 (C:생성, U:수정)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U 중 하나여야 합니다.")
  @Pattern(regexp = "^([CU])$", message = "rowStatus: C/U 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;
  
  @Schema(description = "거래처코드", example = "")
  @NotBlank(message = "custno: 필수 입력 항목입니다.")
  private String custno;
  
  @Schema(description = "거래처명", example = "")
  private String custname;
  
  @Schema(description = "거래처대외명", example = "")
  private String custename;
  
  @Schema(description = "거래처약명", example = "")
  private String custAbbrv;
  
  @Schema(description = "대륙코드", example = "")
  private String rArea;
  
  @Schema(description = "대표자", example = "")
  private String pname;
  
  @Schema(description = "법인번호", example = "")
  private String pidno;
  
  @Schema(description = "사업자번호", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String regtno;

  @Schema(description = "운송사코드(SNF는 납기시간)", example = "")
  private String carno;
  
  @Schema(description = "우편번호", example = "")
  private String zipcode;
  
  @Schema(description = "주소(매출거래처)", example = "")
  private String addr;

  @Schema(description = "", example = "")
  private String paddr;
  
  @Schema(description = "팩스", example = "")
  private String fax;
  
  @Schema(description = "업태", example = "")
  private String uptae;
  
  @Schema(description = "종목", example = "")
  private String jong;

  @Schema(description = "사업장개업일", example = "2025-12-01")
  @ISODate(message = "odate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String odate;

  @Schema(description = "계약일(거래개시일자)", example = "2025-12-01")
  @ISODate(message = "sdate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String sdate;

  @Schema(description = "", example = "")
  @Length(max = 1, message = "engage: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String engage;

  @Schema(description = "", example = "2025-12-01")
  @ISODate(message = "cdate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cdate;

  @Schema(description = "", example = "")
  @Length(max = 1, message = "discount: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String discount;

  @Schema(description = "점장 or 거래처담당자", example = "")
  private String charger;

  @Schema(description = "직원코드", example = "")
  private String business;

  @Schema(description = "주소(매입거래처)", example = "")
  private String baddr;

  @Schema(description = "모대리점코드(End User)", example = "")
  private String pcustno;

  @Schema(description = "", example = "2025-12-01")
  @ISODate(message = "eidate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String eidate;

  @Schema(description = "", example = "")
  private String dman;

  @Schema(description = "연세우유 사용  우유, 두유 대리점 구분", example = "")
  private String ysale;

  @Schema(description = "대리점구분", example = "")
  private String handle;

  @Schema(description = "", example = "")
  private String other;

  @Schema(description = "", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "msale: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String msale;

  @Schema(description = "", example = "")
  @Length(max = 1, message = "credit: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String credit;

  @Schema(description = "", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "mpower: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String mpower;

  @Schema(description = "", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "car: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String car;

  @Schema(description = "NOA 매출채권 보험가입여부(Y 가입, N 미가입)", example = "")
  @Length(max = 1, message = "etc: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String etc;

  @Schema(description = "", example = "")
  @Length(max = 1, message = "openstn: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String openstn;

  @Schema(description = "신용카드사", example = "")
  private String dscr1;

  @Schema(description = "유형", example = "")
  private String dscr2;

  @Schema(description = "은행, 계좌번호", example = "")
  private String dscr3;

  @Schema(description = "", example = "")
  private String dscr4;

  @Schema(description = "전화번호", example = "")
  private String tel;

  @Schema(description = "PAY GROUP", example = "")
  private String method;
  
  @Schema(description = "거래처구분 (A:매출, B:매입, C:매출+매입)", example = "A")
  @Pattern(regexp = "^([ABC])$", message = "custnoGb: A/B/C 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String custnoGb;

  @Schema(description = "", example = "")
  @Length(max = 1, message = "regtnoGb: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String regtnoGb;

  @Schema(description = "", example = "")
  @Length(max = 1, message = "endGb: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String endGb;

  @Schema(description = "", example = "")
  @Length(max = 2, message = "demdType: 최대 2자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String demdType;
  
  @Schema(description = "지역", example = "")
  private String ntnlCde;

  @Schema(description = "사용안함", example = "")
  @Length(max = 3, message = "currUnit: 최대 3자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String currUnit;
  
  @Schema(description = "지급조건", example = "")
  private String stlmTerm;

  @Schema(description = "지급계좌번호", example = "")
  private String acctNbr;
  
  @Schema(description = "매입부가세타입", example = "")
  private String vatType;
  
  @Schema(description = "사용여부", example = "Y")
  @Pattern(regexp = "^([NOY])$", message = "useYno: Y/N/O 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String useYno;

  @Schema(description = "", example = "Y")
  @Pattern(regexp = "^([NOY])$", message = "gbocexpnYno: Y/N/O 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String gbocexpnYno;

  @Schema(description = "", example = "")
  private String saleGb;
  
  @Schema(description = "예금주", example = "")
  private String depositor;

  @Schema(description = "SHIP_TO", example = "")
  private String shipToCust;

  @Schema(description = "여신기본정책 적용 여부 'Y' 'N'", example = "")
  @Length(max = 1, message = "tuk: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String tuk;

  @Schema(description = "방면코드", example = "")
  private String dpart;

  @Schema(description = "", example = "")
  private String dname;

  @Schema(description = "", example = "")
  private String dtitle;

  @Schema(description = "", example = "")
  @Length(max = 2, message = "purGb: 최대 2자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String purGb;
  
  @Schema(description = "미지급금계정", example = "")
  private String acctNum1;
  
  @Schema(description = "선지급금계정", example = "")
  private String acctNum2;

  @Schema(description = "사업장(Default : HO)", example = "")
  @Length(max = 3, message = "orgId: 최대 3자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String orgId;
  
  @Schema(description = "국가코드", example = "")
  private String nationalCde;

  @Schema(description = "GST No.", example = "")
  private String binNo;

  @Schema(description = "쇼핑몰ID", example = "")
  private String cikNo;

  @Schema(description = "고객사 로그인 패스워드", example = "")
  private String rnnNo;

  @Schema(description = "화폐단위", example = "KRW")
  @Length(max = 10, message = "currency: 최대 10자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String currency;

  @Schema(description = "", example = "")
  private String taxRegNo;
  
  @Schema(description = "개인여부", example = "N")
  @Pattern(regexp = "^([NY])$", message = "personYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String personYn;
  
  @Schema(description = "매출부가세타입", example = "")
  private String vatType2;
  
  @Schema(description = "BILL_TO", example = "")
  private String billToCust;
  
  @Schema(description = "PAY_TO", example = "")
  private String payToCust;

  @Schema(description = "영업관리프로그램 구분, 연세 사용안함", example = "")
  private String prmShopcd;
  
  @Schema(description = "이메일", example = "")
  private String emailId;

  @Schema(description = "구매입처코드", example = "")
  private String oldVendor;

  @Schema(description = "구매출처코드", example = "")
  private String oldCustno;

  @Schema(description = "구매입처Site코드", example = "")
  private String oldVendorSite;

  @Schema(description = "구매출처Site코드", example = "")
  private String oldCustSite;

  @Schema(description = "채널1", example = "")
  private String channel;

  @Schema(description = "매출 담당자, 연락처", example = "")
  private String phoneMobile1;

  @Schema(description = "매입 담당자, 연락처", example = "")
  private String phoneMobile2;

  @Schema(description = "영업사원", example = "")
  private String salesMan;

  @Schema(description = "수금조건", example = "")
  private String stlmTermAr;

  @Schema(description = "종사업장번호", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "regtnoNo: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String regtnoNo;

  @Schema(description = "보험한도", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "creditSurety: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String creditSurety;

  @Schema(description = "여신한도", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "creditLimit: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String creditLimit;
  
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

  @Schema(description = "담보설정액", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "collateralAmount: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String collateralAmount;

  @Schema(description = "공정위보고 관련 거래처여부", example = "N")
  @Pattern(regexp = "^([NY])$", message = "outsourcingYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String outsourcingYn;

  @Schema(description = "여신관리월수", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "creditLimitMonths: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String creditLimitMonths;

  @Schema(description = "Priority", example = "")
  private String priority;

  @Schema(description = "거래처타입", example = "")
  private String custType;
  
  @Schema(description = "국내/해외", example = "")
  private String custArea;
  
  @Schema(description = "거래처유형", example = "")
  private String custClass;

  @Schema(description = "", example = "")
  @Length(max = 1, message = "custSpecialRel: 최대 1자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String custSpecialRel;

  @Schema(description = "거래처상태", example = "")
  private String custStatus;
  
  @Schema(description = "ICONS_CODE", example = "")
  private String iconsCode;

  @Schema(description = "대기업/중소기업구분(Y중소기업)", example = "")
  private String smallBusinessFlag;

  @Schema(description = "", example = "")
  private String attribute1;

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
  public LocalDate getDateOdate() {
    if (this.odate == null) {
      return null;
    }
    return LocalDate.parse(this.odate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateSdate() {
    if (this.sdate == null) {
      return null;
    }
    return LocalDate.parse(this.sdate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateCdate() {
    if (this.cdate == null) {
      return null;
    }
    return LocalDate.parse(this.cdate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateEidate() {
    if (this.eidate == null) {
      return null;
    }
    return LocalDate.parse(this.eidate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public Long getLongMsale() {
    if (this.msale == null) {
      return null;
    }
    return Long.parseLong(this.msale);
  }

  @JsonIgnore
  public Long getLongMpower() {
    if (this.mpower == null) {
      return null;
    }
    return Long.parseLong(this.mpower);
  }

  @JsonIgnore
  public Long getLongCar() {
    if (this.car == null) {
      return null;
    }
    return Long.parseLong(this.car);
  }

  @JsonIgnore
  public Long getLongRegtnoNo() {
    if (this.regtnoNo == null) {
      return null;
    }
    return Long.parseLong(this.regtnoNo);
  }

  @JsonIgnore
  public Long getLongCreditSurety() {
    if (this.creditSurety == null) {
      return null;
    }
    return Long.parseLong(this.creditSurety);
  }

  @JsonIgnore
  public Long getLongCreditLimit() {
    if (this.creditLimit == null) {
      return null;
    }
    return Long.parseLong(this.creditLimit);
  }

  @JsonIgnore
  public Long getLongCollateralAmount() {
    if (this.collateralAmount == null) {
      return null;
    }
    return Long.parseLong(this.collateralAmount);
  }

  @JsonIgnore
  public Long getLongCreditLimitMonths() {
    if (this.creditLimitMonths == null) {
      return null;
    }
    return Long.parseLong(this.creditLimitMonths);
  }
}






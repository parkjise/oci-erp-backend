/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToCustResponse.java (fcm-service)
 * 설명        : 거래처 SHIP TO 등록 거래처 정보 응답 DTO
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
@Schema(description = "거래처 SHIP TO 등록 거래처 정보 응답 DTO")
public class PartnerShipToCustResponse {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "조직ID", example = "MHD")
  private String orgId;
  
  @Schema(description = "거래처코드", example = "000001")
  private String custno;
  
  @Schema(description = "거래처명", example = "테스트 거래처")
  private String custname;
  
  @Schema(description = "거래처 영문명", example = "Test Customer")
  private String custename;
  
  @Schema(description = "대륙코드", example = "ASIA")
  private String rArea;
  
  @Schema(description = "대표자명", example = "홍길동")
  private String pname;
  
  @Schema(description = "법인번호", example = "123456-1234567")
  private String pidno;
  
  @Schema(description = "사업자번호", example = "123-45-67890")
  private String regtno;
  
  @Schema(description = "우편번호", example = "12345")
  private String zipcode;
  
  @Schema(description = "주소(매출거래처)", example = "서울시 강남구")
  private String addr;
  
  @Schema(description = "FAX", example = "02-1234-5678")
  private String fax;
  
  @Schema(description = "업태", example = "도매 및 소매업")
  private String uptae;
  
  @Schema(description = "종목", example = "01")
  private String jong;
  
  @Schema(description = "종목명", example = "도매업")
  private String jongName;

  @Schema(description = "사업장개업일", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate odate;

  @Schema(description = "계약일(거래개시일자)", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate sdate;

  @Schema(description = "ENGAGE", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate engage;

  @Schema(description = "CDATE", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate cdate;

  @Schema(description = "DISCOUNT", example = "")
  private String discount;

  @Schema(description = "점장 or 거래처담당자", example = "")
  private String charger;

  @Schema(description = "BUSINESS", example = "")
  private String business;

  @Schema(description = "주소(매입거래처)", example = "")
  private String baddr;

  @Schema(description = "모대리점코드", example = "")
  private String pcustno;

  @Schema(description = "모대리점명", example = "")
  private String pcustname;

  @Schema(description = "EIDATE", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate eidate;

  @Schema(description = "은행코드", example = "")
  private String bank;

  @Schema(description = "DMAN", example = "")
  private String dman;

  @Schema(description = "YSALE", example = "")
  private String ysale;

  @Schema(description = "대리점구분", example = "")
  private String handle;

  @Schema(description = "OTHER", example = "")
  private String other;

  @Schema(description = "MSALE", example = "")
  private String msale;

  @Schema(description = "CREDIT", example = "")
  private String credit;

  @Schema(description = "MPOWER", example = "")
  private String mpower;

  @Schema(description = "CAR", example = "")
  private String car;

  @Schema(description = "NOA 매출채권 보험가입여부", example = "")
  private String etc;

  @Schema(description = "OPENSTN", example = "")
  private String openstn;

  @Schema(description = "신용카드사", example = "")
  private String dscr1;

  @Schema(description = "유형", example = "")
  private String dscr2;

  @Schema(description = "은행, 계좌번호", example = "")
  private String dscr3;

  @Schema(description = "DSCR4", example = "")
  private String dscr4;

  @Schema(description = "사업장전화번호", example = "")
  private String tel;

  @Schema(description = "PAY GROUP", example = "")
  private String method;
  
  @Schema(description = "거래처구분", example = "A")
  private String custnoGb;

  @Schema(description = "REGTNO_GB", example = "")
  private String regtnoGb;

  @Schema(description = "END_GB", example = "")
  private String endGb;

  @Schema(description = "DEMD_TYPE", example = "")
  private String demdType;

  @Schema(description = "지역", example = "")
  private String ntnlCde;

  @Schema(description = "CURR_UNIT", example = "")
  private String currUnit;

  @Schema(description = "지급조건", example = "")
  private String stlmTerm;

  @Schema(description = "거래처 계좌번호", example = "")
  private String acctNbr;

  @Schema(description = "매입부가세타입", example = "")
  private String vatType;

  @Schema(description = "사용여부", example = "Y")
  private String useYno;

  @Schema(description = "GBOCEXPN_YNO", example = "")
  private String gbocexpnYno;

  @Schema(description = "SALE_GB", example = "")
  private String saleGb;

  @Schema(description = "예금주", example = "")
  private String depositor;

  @Schema(description = "TUK", example = "")
  private String tuk;

  @Schema(description = "방면코드", example = "")
  private String dpart;

  @Schema(description = "DNAME", example = "")
  private String dname;

  @Schema(description = "DTITLE", example = "")
  private String dtitle;

  @Schema(description = "PUR_GB", example = "")
  private String purGb;

  @Schema(description = "미지급금계정", example = "")
  private String acctNum1;

  @Schema(description = "선지급금계정", example = "")
  private String acctNum2;

  @Schema(description = "국가코드", example = "")
  private String nationalCde;

  @Schema(description = "GST No.", example = "")
  private String binNo;

  @Schema(description = "쇼핑몰ID", example = "")
  private String cikNo;

  @Schema(description = "고객사 로그인 패스워드", example = "")
  private String rnnNo;

  @Schema(description = "화폐단위", example = "KRW")
  private String currency;

  @Schema(description = "TAX_REG_NO", example = "")
  private String taxRegNo;

  @Schema(description = "개인여부", example = "N")
  private String personYn;
  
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
  
  @Schema(description = "영업사원", example = "EMP001")
  private String salesMan;
  
  @Schema(description = "PHONE MOBILE1", example = "010-1234-5678")
  private String phoneMobile1;

  @Schema(description = "생성자", example = "")
  private String createdBy;

  @Schema(description = "생성일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime creationDate;

  @Schema(description = "최종수정자", example = "")
  private String lastUpdatedBy;

  @Schema(description = "최종수정일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastUpdateDate;
}





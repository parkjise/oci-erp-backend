/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerDetailResponse.java (fcm-service)
 * 설명        : 거래처 등록 상세 응답 DTO
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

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
@Schema(description = "거래처 등록 상세 응답 DTO")
public class PartnerDetailResponse {

  public static final String CUSTNO_GB___ONLY_SELLING = "A";
  public static final String CUSTNO_GB___ONLY_PURCHASE = "B";
  public static final String CUSTNO_GB___ALL = "C";

  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "거래처코드", example = "")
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
  private String regtno;
  
  @Schema(description = "운송사코드", example = "")
  private String carno;
  
  @Schema(description = "우편번호", example = "")
  private String zipcode;
  
  @Schema(description = "주소(매출거래처)", example = "")
  private String addr;
  
  @Schema(description = "주소(매입거래처)", example = "")
  private String paddr;
  
  @Schema(description = "팩스", example = "")
  private String fax;
  
  @Schema(description = "업태", example = "")
  private String uptae;
  
  @Schema(description = "종목", example = "")
  private String jong;
  
  @Schema(description = "종목명", example = "")
  private String jongName;
  
  @Schema(description = "사업장개업일", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDateTime odate;
  
  @Schema(description = "계약일(거래개시일자)", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDateTime sdate;
  
  @Schema(description = "ENGAGE", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDateTime engage;
  
  @Schema(description = "CDATE", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDateTime cdate;
  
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
  private LocalDateTime eidate;
  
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
  
  @Schema(description = "거래처 계좌번호", example = "")
  private String acctNbr;
  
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
  
  @Schema(description = "PAY GROUP명", example = "")
  private String mthdName;
  
  @Schema(description = "거래처구분", example = "A")
  private String custnoGb;

  @Schema(description = "거래처구분명", example = "")
  private String custnoGbName;
  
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
  
  @Schema(description = "SHIP_TO", example = "")
  private String shipToCust;
  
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
  
  @Schema(description = "미지급금계정명", example = "")
  private String acctName1;
  
  @Schema(description = "선지급금계정", example = "")
  private String acctNum2;
  
  @Schema(description = "선지급금계정명", example = "")
  private String acctName2;
  
  @Schema(description = "사업장(Default : MHD)", example = "")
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
  private String currency;
  
  @Schema(description = "담당자명", example = "")
  private String empyNme;
  
  @Schema(description = "TAX_REG_NO", example = "")
  private String taxRegNo;
  
  @Schema(description = "개인여부", example = "N")
  private String personYn;
  
  @Schema(description = "매출부가세타입", example = "")
  private String vatType2;
  
  @Schema(description = "매입부가세명", example = "")
  private String vatNmeAp;
  
  @Schema(description = "매출부가세명", example = "")
  private String vatNmeAr;
  
  @Schema(description = "BILL_TO", example = "")
  private String billToCust;
  
  @Schema(description = "PAY_TO", example = "")
  private String payToCust;

  @Schema(description = "영업관리프로그램 구분, 연세 사용안함")
  private String prmShopcd;

  @Schema(description = "전자세금계산서 e-Mail")
  private String emailId;
  
  @Schema(description = "BILL_TO명", example = "")
  private String billToName;
  
  @Schema(description = "PAY_TO명", example = "")
  private String payToName;
  
  @Schema(description = "SHIP_TO명", example = "")
  private String shipToName;
  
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
  
  @Schema(description = "영업사원명", example = "")
  private String salesManName;
  
  @Schema(description = "수금은행코드", example = "")
  private String receiptBank;
  
  @Schema(description = "수금은행", example = "")
  private String receiptBankBranch;
  
  @Schema(description = "수금조건", example = "")
  private String stlmTermAr;
  
  @Schema(description = "수금업체계좌번호", example = "")
  private String receiptBankAccount;
  
  @Schema(description = "종사업장번호", example = "")
  private String regtnoNo;
  
  @Schema(description = "보험한도", example = "")
  private String creditSurety;
  
  @Schema(description = "여신한도", example = "")
  private String creditLimit;
  
  @Schema(description = "DUMMY", example = "")
  private String dummy;
  
  @Schema(description = "Swift Code", example = "")
  private String swiftCode;
  
  @Schema(description = "채널2", example = "")
  private String channel2;
  
  @Schema(description = "채널3", example = "")
  private String channel3;
  
  @Schema(description = "Territory1", example = "")
  private String category1;
  
  @Schema(description = "은행명", example = "")
  private String bankName;
  
  @Schema(description = "Territory2", example = "")
  private String category2;
  
  @Schema(description = "Territory3", example = "")
  private String category3;
  
  @Schema(description = "Territory4", example = "")
  private String category4;
  
  @Schema(description = "담보설정액", example = "")
  private String collateralAmount;
  
  @Schema(description = "공정위보고 관련 거래처여부", example = "N")
  private String outsourcingYn;
  
  @Schema(description = "여신관리월수", example = "")
  private String creditLimitMonths;
  
  @Schema(description = "Priority", example = "")
  private String priority;
  
  @Schema(description = "거래처타입", example = "")
  private String custType;
  
  @Schema(description = "국내/해외", example = "")
  private String custArea;
  
  @Schema(description = "거래처유형", example = "")
  private String custClass;
  
  @Schema(description = "CUST_SPECIAL_REL", example = "")
  private String custSpecialRel;
  
  @Schema(description = "거래처상태", example = "")
  private String custStatus;
  
  @Schema(description = "ICONS_CODE", example = "")
  private String iconsCode;
  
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
  
  @Schema(description = "프로그램ID", example = "")
  private String programId;
  
  @Schema(description = "터미널ID", example = "")
  private String terminalId;
  
  @Schema(description = "국가명", example = "")
  private String nationName;
  
  @Schema(description = "CO_UPLOAD", example = "")
  private String coUpload;
  
  @Schema(description = "대기업/중소기업구분", example = "")
  private String smallBusinessFlag;
  
  @Schema(description = "ATTRIBUTE1", example = "")
  private String attribute1;
}






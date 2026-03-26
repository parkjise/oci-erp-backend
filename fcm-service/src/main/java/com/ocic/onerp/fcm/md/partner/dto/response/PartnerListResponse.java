/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerListResponse.java (fcm-service)
 * 설명        : 거래처 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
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
@Schema(description = "거래처 등록 목록 응답 DTO")
public class PartnerListResponse {
  
  @Schema(description = "회사코드", example = "OSE")
  private String officeId;
  
  @Schema(description = "거래처코드", example = "")
  private String custno;
  
  @Schema(description = "거래처명", example = "")
  private String custname;
  
  @Schema(description = "거래처대외명", example = "")
  private String custename;
  
  @Schema(description = "거래처타입", example = "")
  private String custType;
  
  @Schema(description = "국내/해외", example = "")
  private String custArea;
  
  @Schema(description = "거래처유형", example = "")
  private String custClass;
  
  @Schema(description = "대표자", example = "")
  private String pname;
  
  @Schema(description = "사업자번호", example = "")
  private String regtno;
  
  @Schema(description = "우편번호", example = "")
  private String zipcode;
  
  @Schema(description = "주소", example = "")
  private String addr;
  
  @Schema(description = "팩스", example = "")
  private String fax;
  
  @Schema(description = "업태", example = "")
  private String uptae;
  
  @Schema(description = "종목", example = "")
  private String jong;
  
  @Schema(description = "계약일", example = "")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate sdate;
  
  @Schema(description = "영업사원", example = "")
  private String salesMan;
  
  @Schema(description = "모대리점명", example = "")
  private String pcustname;
  
  @Schema(description = "지급은행", example = "")
  private String bank;
  
  @Schema(description = "지급은행명", example = "")
  private String bankName;
  
  @Schema(description = "수금은행", example = "")
  private String receiptBank;

  @Schema(description = "수금은행지점")
  private String receiptBankBranch;
  
  @Schema(description = "수금은행명", example = "")
  private String receiptBankName;
  
  @Schema(description = "전화번호", example = "")
  private String tel;
  
  @Schema(description = "거래처구분", example = "A")
  private String custnoGb;
  
  @Schema(description = "지역", example = "")
  private String ntnlCde;
  
  @Schema(description = "지급조건", example = "")
  private String stlmTerm;
  
  @Schema(description = "수금조건", example = "")
  private String stlmTermAr;
  
  @Schema(description = "거래처 계좌번호", example = "")
  private String acctNbr;
  
  @Schema(description = "수금업체계좌번호", example = "")
  private String receiptBankAccount;
  
  @Schema(description = "매입부가세타입", example = "")
  private String vatType;
  
  @Schema(description = "사용여부", example = "Y")
  private String useYno;
  
  @Schema(description = "예금주", example = "")
  private String depositor;
  
  @Schema(description = "미지급금계정", example = "")
  private String acctNum1;
  
  @Schema(description = "미지급금계정명", example = "")
  private String acctName1;
  
  @Schema(description = "선지급금계정", example = "")
  private String acctNum2;
  
  @Schema(description = "선지급금계정명", example = "")
  private String acctName2;
  
  @Schema(description = "국가코드", example = "")
  private String nationalCde;
  
  @Schema(description = "쇼핑몰ID", example = "")
  private String cikNo;
  
  @Schema(description = "화폐단위", example = "KRW")
  private String currency;
  
  @Schema(description = "담당자명", example = "")
  private String empyNme;
  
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
  
  @Schema(description = "전화번호(2)", example = "")
  private String shipToCust;

  @Schema(description = "영업관리프로그램 구분, 연세 사용안함")
  private String prmShopcd;

  @Schema(description = "전자세금계산서 e-Mail")
  private String mail;
  
  @Schema(description = "Bill To 명", example = "")
  private String billToName;
  
  @Schema(description = "Pay To 명", example = "")
  private String payToName;
  
  @Schema(description = "종사업장번호", example = "")
  private String regtnoNo;
  
  @Schema(description = "여신한도", example = "")
  private String creditLimit;
  
  @Schema(description = "채널1", example = "")
  private String channel;
  
  @Schema(description = "채널2", example = "")
  private String channel2;
  
  @Schema(description = "채널3", example = "")
  private String channel3;
  
  @Schema(description = "Territory1(가상계좌 은행)", example = "")
  private String category1;
  
  @Schema(description = "Territory2(가상계좌 계좌번호)", example = "")
  private String category2;
  
  @Schema(description = "Territory3", example = "")
  private String category3;
  
  @Schema(description = "Territory4(관계사여부)", example = "")
  private String category4;
  
  @Schema(description = "구매거래처코드", example = "")
  private String oldCustno;
  
  @Schema(description = "담보설정액", example = "")
  private String collateralAmount;
  
  @Schema(description = "공정위보고 관련 거래처여부", example = "N")
  private String outsourcingYn;
  
  @Schema(description = "거래처상태", example = "")
  private String custStatus;
  
  @Schema(description = "ICONS_CODE", example = "")
  private String iconsCode;
  
  @Schema(description = "생성일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime creationDate;
  
  @Schema(description = "생성자명", example = "")
  private String createdName;
  
  @Schema(description = "최종수정자명", example = "")
  private String lastUpdatedName;

  @Schema(description = "최종수정일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastUpdateDate;
}






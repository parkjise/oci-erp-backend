package com.ocic.onerp.tr.borrowing.borrowing.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * ACCT.CTR_LOAN_MASTER 테이블 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "차입금 헤더 정보 DTO")
public class CtrLoanMasterResponse {

  @Schema(description = "사업장ID")
  private String officeId;

  @Schema(description = "대출마스터ID")
  private BigDecimal loanMasterId;

  @Schema(description = "대출마스터번호")
  private String loanMasterNumber;

  @Schema(description = "대출명")
  private String loanName;

  @Schema(description = "최종수정일시")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastUpdateDate;

  @Schema(description = "최종수정자")
  private String lastUpdatedBy;

  @Schema(description = "최종수정로그인")
  private String lastUpdateLogin;

  @Schema(description = "생성일시")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime creationDate;

  @Schema(description = "생성자")
  private String createdBy;

  @Schema(description = "마스터종류")
  private String masterKind;

  @Schema(description = "변동금리여부")
  private String floatingYn;

  @Schema(description = "외화여부")
  private String foreignCurrYn;

  @Schema(description = "부서코드")
  private String deptCode;

  @Schema(description = "부서명")
  private String deptName;

  @Schema(description = "마스터계정")
  private String masterAcct;

  @Schema(description = "마스터계정명")
  private String masterAccNme;

  @Schema(description = "마스터변동계정")
  private String masterFloatingAcct;

  @Schema(description = "마스터변동계정명")
  private String masterFloatAccNme;

  @Schema(description = "입금계좌번호")
  private String inAccNbr;

  @Schema(description = "이자출금계좌번호")
  private String outIntAccNbr;

  @Schema(description = "원금출금계좌번호")
  private String outEndAccNbr;

  @Schema(description = "은행코드")
  private String bankCode;

  @Schema(description = "은행명")
  private String bankName;

  @Schema(description = "은행계좌번호")
  private String bankAccNbr;

  @Schema(description = "대출상태")
  private String loanStatus;

  @Schema(description = "대출일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate loanDate;

  @Schema(description = "만기일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate matureDate;

  @Schema(description = "대출목표")
  private String loanPurpose;

  @Schema(description = "통화")
  private String currency;

  @Schema(description = "환율")
  private BigDecimal exchangeRate;

  @Schema(description = "대출금액")
  private BigDecimal loanAmount;

  @Schema(description = "대출금액(KRW)")
  private BigDecimal loanAmountKrw;

  @Schema(description = "대출계약금액")
  private BigDecimal loanContractAmount;

  @Schema(description = "대출계약금액(KRW)")
  private BigDecimal loanContractAmountKrw;

  @Schema(description = "비고")
  private String remark;

  @Schema(description = "상환시작일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate refundBeginDate;

  @Schema(description = "상환주기")
  private BigDecimal refundCycle;

  @Schema(description = "상환횟수")
  private BigDecimal refundCount;

  @Schema(description = "단위상환금액")
  private BigDecimal unitRefundAmount;

  @Schema(description = "단위상환금액(KRW)")
  private BigDecimal unitRefundAmountKrw;

  @Schema(description = "지급시작일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate paymentBeginDate;

  @Schema(description = "지급주기")
  private BigDecimal paymentCycle;

  @Schema(description = "지급횟수")
  private BigDecimal paymentCount;

  @Schema(description = "지급유형")
  private String paymentType;

  @Schema(description = "이자유형")
  private String interestType;

  @Schema(description = "기간유형")
  private String periodType;

  @Schema(description = "연간일수")
  private BigDecimal daysPerYear;

  @Schema(description = "이자방법")
  private String interestMethod;

  @Schema(description = "이율")
  private BigDecimal interestRate;

  @Schema(description = "조직ID")
  private String orgId;

  @Schema(description = "속성1")
  private String attribute1;

  @Schema(description = "속성2")
  private String attribute2;

  @Schema(description = "속성3")
  private String attribute3;

  @Schema(description = "속성4")
  private String attribute4;

  @Schema(description = "속성5")
  private String attribute5;

  @Schema(description = "속성6")
  private String attribute6;

  @Schema(description = "속성7")
  private String attribute7;

  @Schema(description = "속성8")
  private String attribute8;

  @Schema(description = "속성9")
  private String attribute9;

  @Schema(description = "속성10")
  private String attribute10;

  @Schema(description = "고객번호")
  private String custNo;

  @Schema(description = "고객명")
  private String custName;

  @Schema(description = "추가이자금액")
  private BigDecimal addInterestAmount;

  @Schema(description = "대출계약금액(기타)")
  private BigDecimal loanContractAmountOth;

  @Schema(description = "대출금액(기타)")
  private BigDecimal loanAmountOth;

  @Schema(description = "단위상환금액(기타)")
  private BigDecimal unitRefundAmountOth;

  @Schema(description = "대출자")
  private String lender;

  @Schema(description = "환율일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate exchangeDate;

  @Schema(description = "환율유형")
  private String exchangeType;

  @Schema(description = "생성된 스케쥴 수")
  private BigDecimal scheduleCnt;

}

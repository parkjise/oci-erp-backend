package com.ocic.onerp.tr.borrowing.borrowing.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CtrLoanScheduleVResponse {
  private String officeId;
  private BigDecimal loanScheduleId;
  private BigDecimal loanMasterId;
  private BigDecimal loanScheduleNum;
  private LocalDate scheduleDate;
  private String scheduleType;
  private String scheduleTypeName;
  private LocalDate lastUpdateDate;
  private String lastUpdatedBy;
  private String lastUpdateLogin;
  private LocalDate creationDate;
  private String createdBy;
  private String currency;
  private BigDecimal exchangeRate;
  private BigDecimal interestRate;
  private BigDecimal amountDebit;
  private BigDecimal amountDebitKrw;
  private BigDecimal amountCredit;
  private BigDecimal amountCreditKrw;
  private String remark;
  private BigDecimal principal;
  private BigDecimal principalKrw;
  private LocalDate beginDate;
  private LocalDate endDate;
  private BigDecimal days;
  private BigDecimal settlementAmount;
  private BigDecimal settlementAmountKrw;
  private String inAcctNbr;
  private String inBankCde;
  private String inAcctCde;
  private String outAcctNbr;
  private String outBankCde;
  private String outAcctCde;
  private String confirmFlag;
  private BigDecimal accSlpId;
  private String attribute1;
  private String attribute2;
  private String attribute3;
  private String attribute4;
  private String attribute5;
  private String attribute6;
  private String attribute7;
  private String attribute8;
  private String attribute9;
  private String attribute10;
}

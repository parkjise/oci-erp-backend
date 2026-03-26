package com.ocic.onerp.tr.borrowing.borrowing.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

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
 * ACCT.CTR_LOAN_SCHEDULE 테이블 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "대출 상환 스케줄 정보 DTO")
public class CtrLoanSlipResponse {

  @Schema(description = "사업장ID")
  private String officeId;

  @Schema(description = "대출스케줄ID")
  private BigDecimal loanScheduleId;

  @Schema(description = "대출마스터ID")
  private BigDecimal loanMasterId;

  @Schema(description = "대출스케줄번호")
  private BigDecimal loanScheduleNum;

  @Schema(description = "스케줄일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate scheduleDate;

  @Schema(description = "스케줄유형")
  private String scheduleType;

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

  @Schema(description = "통화")
  private String currency;

  @Schema(description = "환율")
  private BigDecimal exchangeRate;

  @Schema(description = "이율")
  private BigDecimal interestRate;

  @Schema(description = "차변금액")
  private BigDecimal amountDebit;

  @Schema(description = "차변금액(KRW)")
  private BigDecimal amountDebitKrw;

  @Schema(description = "대변금액")
  private BigDecimal amountCredit;

  @Schema(description = "대변금액(KRW)")
  private BigDecimal amountCreditKrw;

  @Schema(description = "비고")
  private String remark;

  @Schema(description = "법인세")
  private BigDecimal corporationTax;

  @Schema(description = "법인세(KRW)")
  private BigDecimal corporationTaxKrw;

  @Schema(description = "원금")
  private BigDecimal principal;

  @Schema(description = "원금(KRW)")
  private BigDecimal principalKrw;

  @Schema(description = "시작일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate beginDate;

  @Schema(description = "종료일자")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate endDate;

  @Schema(description = "일수")
  private BigDecimal days;

  @Schema(description = "정산금액")
  private BigDecimal settlementAmount;

  @Schema(description = "정산금액(KRW)")
  private BigDecimal settlementAmountKrw;

  @Schema(description = "입금계좌번호")
  private String inAcctNbr;

  @Schema(description = "출금계좌번호")
  private String outAcctNbr;

  @Schema(description = "확정여부")
  private String confirmFlag;

  @Schema(description = "회계전표ID")
  private BigDecimal accSlpId;

  @Schema(description = "회계전표 생성여부")
  public String getAccSlpYn() {
    return (this.accSlpId == null) ? "N" : "Y";
  }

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

  @Schema(description = "속성6(Batch ID)")
  private String attribute6;

  @Schema(description = "속성7")
  private String attribute7;

  @Schema(description = "속성8")
  private String attribute8;

  @Schema(description = "속성9")
  private String attribute9;

  @Schema(description = "속성10")
  private String attribute10;

  @Schema(description = "프로그램ID")
  private String programId;

  @Schema(description = "터미널ID")
  private String terminalId;

  @Schema(description = "기본여부")
  private String basicFlag;

  // ------------------------------
  // ACCT.CTR_LOAN_MASTER INNER JOIN

  @Schema(description = "대출마스터번호")
  private String loanMasterNumber;

  @Schema(description = "대출명")
  private String loanName;

  @Schema(description = "대출상태")
  private String loanStatus;

  // ------------------------------
  // ACCT.TR_ACACKSLPH LEFT JOIN

  @JsonIgnore
  private String bltDeptAckSlp;

  @JsonIgnore
  private String bltDateAckSlp;

  @JsonIgnore
  private BigDecimal serAckSlp;

  @Schema(description = "SLP_NUMBER")
  public String getSlpNumber() {
    String thisBltDeptAckSlp = (this.bltDeptAckSlp != null) ? this.bltDeptAckSlp : "";
    String dashOrEmpty = (this.accSlpId != null) ? "-" : "";
    String thisBltDateAckSlp = (this.bltDateAckSlp != null) ? this.bltDateAckSlp : "";
    String thisSerAckSlp = (this.serAckSlp != null) ? this.serAckSlp.toPlainString() : "";
    return thisBltDeptAckSlp + dashOrEmpty + thisBltDateAckSlp + dashOrEmpty + thisSerAckSlp;
  }

  @Schema(description = "등재여부")
  private String postYn;

  private String description;

  // ------------------------------

  @JsonIgnore
  private BigDecimal rn;

}

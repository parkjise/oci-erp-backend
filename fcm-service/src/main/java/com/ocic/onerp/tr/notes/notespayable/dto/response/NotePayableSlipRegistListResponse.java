package com.ocic.onerp.tr.notes.notespayable.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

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
public class NotePayableSlipRegistListResponse {

  private BigDecimal notePayableId;

//  private BigDecimal receiptId;

  private String notePayableNumber;

  private String officeId;

//  private LocalDateTime lastUpdateDate;

//  private String lastUpdatedBy;

//  private String lastUpdateLogin;

//  private LocalDateTime creationDate;

//  private String createdBy;

  private String notePayableStatus;

//  private LocalDate statusDate;

  private String confirmFlag;

//  private String printedFlag;

  private String noteKind;

  private String department;

  private String payPurpose;

  private String clearingBank;

//  private BigDecimal vendorId;

  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate issueDate;

  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate matureDate;

  private BigDecimal issueAmount;
  private String remark;

  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate valueDate;

  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate withdrawDate;

  private BigDecimal transId;

  private String orgId;

  private String dvs;

//  private String basicUpload;

  private BigDecimal paymentId;

//  private String attribute1;
  private String acctNbr;

//  private String attribute2;

//  private String attribute3;

//  private String attribute4;

//  private String attribute5;

//  private String attribute6;

//  private String attribute7;

  private String attribute8;

//  private String attribute9;

//  private String attribute10;

  private String custno;

  private LocalDate noDate;

//  private String programId;

//  private String terminalId;

//  private String matureDateConfirm;

//  private String approveYn;

//  private String insidebankYn;

  // ------------------------------

  private String payMth;

  private String orgName;

  // ------------------------------
  // ACCT.CMETC LEFT JOIN

  private String custname;

  // ------------------------------
  // APPS.CD_CUSTOMER LEFT JOIN

  private String clearingBankNm;

  // ------------------------------
  // ACCT.TR_ACACKSLPH LEFT JOIN

  @JsonIgnore
  private String bltDeptAckSlp;

  @JsonIgnore
  private String bltDateAckSlp;

  @JsonIgnore
  private BigDecimal serAckSlp;

  private String exptnTgt;

  // ------------------------------

  public String getGlSlipNo() {
    if (this.transId == null) {
      return null;
    }
    String thisBltDeptAckSlp = (this.bltDeptAckSlp != null) ? this.bltDeptAckSlp : "";
    String thisBltDateAckSlp = (this.bltDateAckSlp != null) ? this.bltDateAckSlp : "";
    String thisSerAckSlp = (this.serAckSlp != null) ? this.serAckSlp.toPlainString() : "";
    return thisBltDeptAckSlp + "-" + thisBltDateAckSlp + "-" + thisSerAckSlp;
  }

  // ------------------------------

  @JsonIgnore
  private BigDecimal rn;

}

package com.ocic.onerp.tr.notes.notespayable.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class CtrNotePayableDto {
  private BigDecimal notePayableId;
  private BigDecimal receiptId;
  private String notePayableNumber;
  private String officeId;
  private LocalDateTime lastUpdateDate;
  private String lastUpdatedBy;
  private String lastUpdateLogin;
  private LocalDateTime creationDate;
  private String createdBy;
  private String notePayableStatus;
  private LocalDate statusDate;
  private String confirmFlag;
  private String printedFlag;
  private String noteKind;
  private String department;
  private String payPurpose;
  private String clearingBank;
  private BigDecimal vendorId;
  private LocalDate issueDate;
  private LocalDate matureDate;
  private BigDecimal issueAmount;
  private String remark;
  private LocalDate valueDate;
  private LocalDate withdrawDate;
  private BigDecimal transId;
  private String orgId;
  private String dvs;
  private String basicUpload;
  private BigDecimal paymentId;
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
  private String custno;
  private LocalDate noDate;
  private String programId;
  private String terminalId;
  private String matureDateConfirm;
  private String approveYn;
  private String insidebankYn;
}

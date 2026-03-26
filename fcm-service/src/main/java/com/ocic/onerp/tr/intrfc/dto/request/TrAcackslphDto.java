package com.ocic.onerp.tr.intrfc.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrAcackslphDto {
  private String bltOfficeId;
  private String bltDeptAckSlp;
  private String bltDateAckSlp;
  private BigDecimal serAckSlp;
  private String makeDept;
  private String slipType;
  private BigDecimal sumTotAmt;
  private String firstInput;
  private BigDecimal crDbCnt;
  private BigDecimal udateFrq;
  private String ackPer;
  private String ackDate;
  private String exptnTgt;
  private String slipExptnSrc;
  private String mkOfficeId;
  private String mkDeptActCertf;
  private String mkDateActCertf;
  private BigDecimal serActCertf;
  private String orgId;
  private String userId;
  private LocalDateTime wrkDate;
  private BigDecimal ackSeq;
  private BigDecimal slpHeaderId;
  private String sourceTable;
  private String keyFieldNames;
  private String keyDataType;
  private String keyValue;
  private String reference1;
  private String reference2;
  private String reference3;
  private String reference4;
  private String reference5;
  private BigDecimal reference6;
  private BigDecimal reference7;
  private BigDecimal reference8;
  private BigDecimal reference9;
  private String reference10;
  private String curUnit;
  private String exchgRateType;
  private BigDecimal exchgRate;
  private String description;
  private String cashFlowCode;
  private String dvs;
  private String bankCode;
  private String bankAccount;
  private String accMgmtNbr2;
  private String accMgmtNbr2Type;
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
  private String createdBy;
  private LocalDateTime creationDate;
  private String lastUpdatedBy;
  private LocalDateTime lastUpdateDate;
  private String programId;
  private String terminalId;
  private BigDecimal eatKey;
  private BigDecimal docId;
  private BigDecimal appSeq;
  private BigDecimal reverseId;
  private BigDecimal eatKey2;
  private BigDecimal docId2;
  private BigDecimal eatKey3;
  private BigDecimal docId3;
}

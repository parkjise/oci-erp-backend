package com.ocic.onerp.fcm.ap.evidence.dto.request;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcpayctfhSrchRequest {
  private BigDecimal docId;
  private BigDecimal invoiceId;
  private String mkOfficeId;
  private String mkDeptPayCertf;
  private String mkDatePayCertf;
  private BigDecimal serPayCertf;
}

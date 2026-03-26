package com.ocic.onerp.tr.notes.notespayable.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrAcackslphInfoResponse {
  private BigDecimal slpHeaderId;
  private String bltOfficeId;
  private String bltDeptAckSlp;
  private String bltDateAckSlp;
  private BigDecimal serAckSlp;
  private String exptnTgt;
}

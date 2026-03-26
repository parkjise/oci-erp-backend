package com.ocic.onerp.tr.notes.notespayable.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcacccdeInfoResponse {
  private String accMgmtNbr1Opt;
  private String accMgmtNbr1Type;
  private String accMgmtNbr2Opt;
  private String accMgmtNbr2Type;
}

package com.ocic.onerp.tr.notes.notespayable.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcpaymentInfoResponse {
  private String mkDept;
  private String accCode;
}

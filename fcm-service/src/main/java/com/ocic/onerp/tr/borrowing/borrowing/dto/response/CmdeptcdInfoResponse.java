package com.ocic.onerp.tr.borrowing.borrowing.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmdeptcdInfoResponse {
  private String orgId;
  private String highLvlExptnDept;
  private String deptCde;
}

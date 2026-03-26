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
public class MaxInterestScheduleResponse {
  private LocalDate maxScheduleDateInt;
  private BigDecimal maxInterestCount;
}

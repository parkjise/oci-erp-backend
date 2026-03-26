package com.ocic.onerp.tr.borrowing.borrowing.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanBalanceResponse {
  private BigDecimal amountBalance;
  private BigDecimal amountBalanceKrw;
}

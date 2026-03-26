package com.ocic.onerp.tr.borrowing.borrowing.dto.response;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BeginEndDateResponse {
  private LocalDate beginDate;
  private LocalDate endDate;
}

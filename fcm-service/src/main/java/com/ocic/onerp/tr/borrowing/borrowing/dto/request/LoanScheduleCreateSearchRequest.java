package com.ocic.onerp.tr.borrowing.borrowing.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanScheduleCreateSearchRequest {

  @Schema(description = "사무소ID", example = "OSE")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "헤더PK", example = "111")
  @NotNull(message = "asLoanMasterId: 필수 입력 항목입니다.")
  private BigDecimal asLoanMasterId;

}

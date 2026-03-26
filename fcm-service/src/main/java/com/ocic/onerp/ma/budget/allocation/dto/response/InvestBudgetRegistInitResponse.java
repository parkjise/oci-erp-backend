package com.ocic.onerp.ma.budget.allocation.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "투자예산 등록 초기화 응답")
public class InvestBudgetRegistInitResponse {
    @Schema(description = "예산통제ID")
    private String bgCodeId;
    @Schema(description = "예산통제코드")
    private String bgCode;
}

package com.ocic.onerp.ma.budget.allocation.dto.request;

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
@Schema(description = "투자예산 등록 초기화 요청")
public class InvestBudgetRegistInitRequest {

    @Schema(description = "회사코드", example = "C001")
    private String asOfficeId;

    @Schema(description = "예산년도", example = "2026")
    private String asBgYear;
}

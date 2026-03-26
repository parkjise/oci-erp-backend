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
@Schema(description = "투자예산 등록 통제코드 목록 조회 요청")
public class InvestBudgetRegistControlCodeRequest {

    @Schema(description = "회사코드", example = "C001")
    private String officeId;

    @Schema(description = "예산유형 (I: 투자)", example = "I")
    private String asType;
}

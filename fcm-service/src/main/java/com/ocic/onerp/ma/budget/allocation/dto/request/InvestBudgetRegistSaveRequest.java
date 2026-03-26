package com.ocic.onerp.ma.budget.allocation.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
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
@Schema(description = "투자예산 등록 저장 요청")
public class InvestBudgetRegistSaveRequest {

    @NotEmpty(message = "저장할 데이터가 없습니다.")
    @Schema(description = "투자예산 저장 목록")
    private List<InvestBudgetRegistData> list;
}

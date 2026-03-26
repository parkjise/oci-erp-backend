/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistHistorySaveRequest.java
 * 설명        : 예산통제 이력 생성 요청 DTO (View로부터)
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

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
@Schema(description = "예산통제 이력 생성 요청")
public class BudgetCtrlRegistHistorySaveRequest {

    @Schema(description = "뷰 이름", example = "bg_all_org_v1")
    private String viewName;

    @Schema(description = "예산통제 ID", example = "100")
    private Long ctlId;
}

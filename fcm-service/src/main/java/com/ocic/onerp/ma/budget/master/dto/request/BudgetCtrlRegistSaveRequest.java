/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistSaveRequest.java
 * 설명        : 예산통제 등록 저장 요청 DTO
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "예산통제 등록 저장 요청")
public class BudgetCtrlRegistSaveRequest {

    @NotEmpty(message = "저장할 데이터가 없습니다.")
    @Schema(description = "예산통제 저장 목록")
    private List<BudgetCtrlRegistData> list;
}


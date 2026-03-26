/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistHierResponse.java
 * 설명        : 예산통제 등록 계층 조회 응답 DTO
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.response;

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
@Schema(description = "예산통제 등록 계층 조회 응답")
public class BudgetCtrlRegistHierResponse {

    @Schema(description = "통제명")
    private String bgCtlName;
}


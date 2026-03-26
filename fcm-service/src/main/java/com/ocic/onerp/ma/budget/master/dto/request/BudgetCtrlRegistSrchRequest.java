/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistSrchRequest.java
 * 설명        : 예산통제 등록 목록 조회 요청 DTO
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
@Schema(description = "예산통제 등록 목록 조회 요청")
public class BudgetCtrlRegistSrchRequest {

    @Schema(description = "사업장 ID", example = "C001")
    private String asOfficeId;

    @Schema(description = "예산년도", example = "2025")
    private String asBgYear;
}


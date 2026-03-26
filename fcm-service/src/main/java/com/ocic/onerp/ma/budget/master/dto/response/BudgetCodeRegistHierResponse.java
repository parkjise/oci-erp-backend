/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistHierResponse.java
 * 설명        : 예산코드 등록 계층 응답 DTO
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "예산코드 등록 계층 응답 DTO")
public class BudgetCodeRegistHierResponse {

    @Schema(description = "부서명", example = "본사")
    private String deptName;

    @Schema(description = "부서코드", example = "DEPT001")
    private String deptCode;
}


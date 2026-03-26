/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistSrchRequest.java
 * 설명        : 예산코드 등록 조회 조건 DTO
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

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
@Schema(description = "예산코드 등록 조회 조건 DTO")
public class BudgetCodeRegistSrchRequest {

    @Schema(description = "사업장ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "예산부서명", example = "본사")
    private String asBgCtlName;
}


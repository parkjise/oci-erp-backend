/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistOrgIdResponse.java
 * 설명        : 예산코드 등록 사업장 응답 DTO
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
@Schema(description = "예산코드 등록 사업장 응답 DTO")
public class BudgetCodeRegistOrgIdResponse {

    @Schema(description = "사업장ID", example = "OSE")
    private String orgId;

    @Schema(description = "사업장명", example = "본사")
    private String orgNme;
}


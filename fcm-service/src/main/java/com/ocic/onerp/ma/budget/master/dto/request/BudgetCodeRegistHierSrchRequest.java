/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistHierSrchRequest.java
 * 설명        : 예산코드 등록 계층 조회 조건 DTO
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
@Schema(description = "예산코드 등록 계층 조회 조건 DTO")
public class BudgetCodeRegistHierSrchRequest {

    @Schema(description = "사업장ID", example = "OSE")
    private String asOfficeId;
}


/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistSrchRequest.java
 * 설명        : 비용예산 등록 목록 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.19 : TO-BE 생성
 */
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
@Schema(description = "비용예산 등록 목록 조회 요청")
public class ExpenseBudgetRegistSrchRequest {

    @Schema(description = "회사코드", example = "C001")
    private String asOfficeId;

    @Schema(description = "예산년도", example = "2026")
    private String asBgYear;

    @Schema(description = "예산통제코드", example = "BG001")
    private String asBgCode;

    @Schema(description = "부서코드")
    private String asDeptCode;

    @Schema(description = "계정코드")
    private String asAcctCode;

    @Schema(description = "프로젝트코드")
    private String asProjectCode;

    @Schema(description = "예산통제ID")
    private String asBgCodeId;
}


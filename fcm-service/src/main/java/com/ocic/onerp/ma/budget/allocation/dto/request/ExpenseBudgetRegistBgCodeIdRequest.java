/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistBgCodeIdRequest.java
 * 설명        : 비용예산 등록 통제코드 ID 조회 요청 DTO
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
@Schema(description = "비용예산 등록 통제코드 ID 조회 요청")
public class ExpenseBudgetRegistBgCodeIdRequest {

    @Schema(description = "회사코드", example = "C001")
    private String asOfficeId;

    @Schema(description = "예산년도", example = "2026")
    private String asBgYear;

    @Schema(description = "통제코드", example = "BG001")
    private String asBgCode;
}


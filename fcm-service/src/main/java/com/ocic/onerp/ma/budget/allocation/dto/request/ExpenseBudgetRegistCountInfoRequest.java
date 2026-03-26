/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistCountInfoRequest.java
 * 설명        : 비용예산 등록 연도복사 중복 확인 요청 DTO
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
@Schema(description = "비용예산 등록 연도복사 중복 확인 요청")
public class ExpenseBudgetRegistCountInfoRequest {

    @Schema(description = "복사 To 년도", example = "2027")
    private String asCopyTo;

    @Schema(description = "통제코드", example = "BG001")
    private String asBgCode;

    @Schema(description = "부서코드")
    private String asDeptCode;

    @Schema(description = "계정코드")
    private String asAcctCode;
}


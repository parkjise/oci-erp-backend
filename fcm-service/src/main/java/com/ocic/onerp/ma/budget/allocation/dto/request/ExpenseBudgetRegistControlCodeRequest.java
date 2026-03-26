/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistControlCodeRequest.java
 * 설명        : 비용예산 등록 통제코드 목록 조회 요청 DTO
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
@Schema(description = "비용예산 등록 통제코드 목록 조회 요청")
public class ExpenseBudgetRegistControlCodeRequest {

    @Schema(description = "회사코드", example = "C001")
    private String officeId;

    @Schema(description = "예산유형 (E: 비용, I: 투자, %: 전체)", example = "E")
    private String asType;
}


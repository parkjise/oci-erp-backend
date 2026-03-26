/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistBgCodeIdResponse.java
 * 설명        : 비용예산 등록 통제코드 ID 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.19 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.allocation.dto.response;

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
@Schema(description = "비용예산 등록 통제코드 ID 조회 응답")
public class ExpenseBudgetRegistBgCodeIdResponse {

    @Schema(description = "예산통제ID")
    private String bgCodeId;

    @Schema(description = "통제코드")
    private String bgCode;
}


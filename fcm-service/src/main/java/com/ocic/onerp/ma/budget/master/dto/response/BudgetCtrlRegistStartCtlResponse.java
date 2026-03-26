/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistStartCtlResponse.java
 * 설명        : 예산통제 시작 결과 응답 DTO
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@Schema(description = "예산통제 시작 결과 응답")
public class BudgetCtrlRegistStartCtlResponse {

    @Schema(description = "처리결과", example = "OK")
    @JsonProperty("pResult")
    private String pResult;

    @Schema(description = "에러메시지")
    @JsonProperty("pErrBuff")
    private String pErrBuff;
}


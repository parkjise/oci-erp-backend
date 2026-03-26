/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistStartCtlRequest.java
 * 설명        : 예산통제 시작 요청 DTO
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "예산통제 시작 요청")
public class BudgetCtrlRegistStartCtlRequest {

    @NotBlank(message = "예산코드 ID는 필수입니다.")
    @Schema(description = "예산코드 ID", example = "1")
    private String asBgCodeId;
}


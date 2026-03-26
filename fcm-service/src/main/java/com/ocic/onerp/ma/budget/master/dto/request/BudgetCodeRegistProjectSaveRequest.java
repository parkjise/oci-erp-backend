/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistProjectSaveRequest.java
 * 설명        : 예산코드 등록 프로젝트 저장 요청 DTO
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "예산코드 등록 프로젝트 저장 요청 DTO")
public class BudgetCodeRegistProjectSaveRequest {

    @Schema(description = "저장할 프로젝트 목록", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "저장할 데이터가 없습니다.")
    @Valid
    private List<BudgetCodeRegistProjectData> list;
}


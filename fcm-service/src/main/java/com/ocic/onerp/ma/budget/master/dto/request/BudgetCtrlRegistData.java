/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistData.java
 * 설명        : 예산통제 등록 데이터 DTO
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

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
@Schema(description = "예산통제 등록 데이터")
public class BudgetCtrlRegistData {

    @Schema(description = "행 상태 (C:신규, U:수정, D:삭제)", example = "C")
    private String rowStatus;

    @Schema(description = "예산코드 ID")
    private Long bgCodeId;

    @Schema(description = "사업장 ID", example = "C001")
    private String officeId;

    @Schema(description = "예산코드", example = "BG001")
    private String bgCode;

    @Schema(description = "예산부서")
    private String bgDept;

    @Schema(description = "예산계정")
    private String bgAcct;

    @Schema(description = "예산프로젝트")
    private String bgProject;

    @Schema(description = "예산년도", example = "2025")
    private String bgYear;

    @Schema(description = "예산기간")
    private String bgPeriod;

    @Schema(description = "예산통제", example = "Y")
    private String bgControl;

    @Schema(description = "이월여부", example = "N")
    private String forwardYn;

    @Schema(description = "주예산여부")
    private String primaryChk;

    @Schema(description = "비용여부", example = "Y")
    private String expenseYn;

    @Schema(description = "투자여부", example = "N")
    private String investYn;

    @Schema(description = "상태", example = "New")
    private String status;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "속성3")
    private String attribute3;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "단말기 ID")
    private String terminalId;
}


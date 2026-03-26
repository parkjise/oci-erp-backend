/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistBgCodeResponse.java
 * 설명        : 예산통제 상세 조회 응답 DTO
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "예산통제 상세 조회 응답")
public class BudgetCtrlRegistBgCodeResponse {

    @Schema(description = "예산코드 ID")
    private Long bgCodeId;

    @Schema(description = "사업장 ID")
    private String officeId;

    @Schema(description = "예산코드")
    private String bgCode;

    @Schema(description = "예산부서")
    private String bgDept;

    @Schema(description = "예산계정")
    private String bgAcct;

    @Schema(description = "예산프로젝트")
    private String bgProject;

    @Schema(description = "예산연도")
    private String bgYear;

    @Schema(description = "예산기간")
    private String bgPeriod;

    @Schema(description = "예산통제명")
    private String bgControl;

    @Schema(description = "이월여부")
    private String forwardYn;

    @Schema(description = "필수체크여부")
    private String primaryChk;

    @Schema(description = "비용여부")
    private String expenseYn;

    @Schema(description = "투자여부")
    private String investYn;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "속성3")
    private String attribute3;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime creationDate;

    @Schema(description = "수정자")
    private String lastUpdatedBy;

    @Schema(description = "수정일시")
    private LocalDateTime lastUpdateDate;
}

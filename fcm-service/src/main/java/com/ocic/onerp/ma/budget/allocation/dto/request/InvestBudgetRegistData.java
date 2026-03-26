package com.ocic.onerp.ma.budget.allocation.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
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
@Schema(description = "투자예산 등록 저장 데이터")
public class InvestBudgetRegistData {

    @Schema(description = "행 상태 (C:신규, U:수정, D:삭제)", example = "C")
    private String rowStatus;
    private String officeId;
    private String bgYear;
    private String bgCode;
    private String deptCode;
    private String acctCode;
    private String projectCode;
    private BigDecimal mth01;
    private BigDecimal mth02;
    private BigDecimal mth03;
    private BigDecimal mth04;
    private BigDecimal mth05;
    private BigDecimal mth06;
    private BigDecimal mth07;
    private BigDecimal mth08;
    private BigDecimal mth09;
    private BigDecimal mth10;
    private BigDecimal mth11;
    private BigDecimal mth12;
    private String bgCodeId;
    private String attribute10;
    private String oriProjectCode;
    private String oriDeptCode;
    private String oriAcctCode;

    @Schema(hidden = true)
    private String lastUpdatedBy;
    @Schema(hidden = true)
    private String programId;
    @Schema(hidden = true)
    private String terminalId;
}

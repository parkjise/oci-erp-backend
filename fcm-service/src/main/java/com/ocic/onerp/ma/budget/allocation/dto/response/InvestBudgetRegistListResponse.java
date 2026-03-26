package com.ocic.onerp.ma.budget.allocation.dto.response;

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
@Schema(description = "투자예산 등록 목록 조회 응답")
public class InvestBudgetRegistListResponse {
    private String officeId;
    private String bgYear;
    private String bgCode;
    private String deptCode;
    private String deptName;
    private String acctCode;
    private String accountName;
    private String projectCode;
    private String projectName;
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
    private String createdBy;
    private String creationDate;
    private String lastUpdatedBy;
    private String lastUpdateDate;
    private String programId;
    private String terminalId;
    private String bgCodeId;
    private String attribute10;
    private String oriProjectCode;
    private String oriDeptCode;
    private String oriAcctCode;
}

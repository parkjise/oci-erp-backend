/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistListResponse.java
 * 설명        : 비용예산 등록 목록 조회 응답 DTO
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

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "비용예산 등록 목록 조회 응답")
public class ExpenseBudgetRegistListResponse {

    @Schema(description = "회사코드")
    private String officeId;

    @Schema(description = "예산년도")
    private String bgYear;

    @Schema(description = "예산통제코드")
    private String bgCode;

    @Schema(description = "부서코드")
    private String deptCode;

    @Schema(description = "부서명")
    private String deptName;

    @Schema(description = "계정코드")
    private String acctCode;

    @Schema(description = "계정명")
    private String accountName;

    @Schema(description = "프로젝트코드")
    private String projectCode;

    @Schema(description = "1월 예산")
    private BigDecimal mth01;

    @Schema(description = "2월 예산")
    private BigDecimal mth02;

    @Schema(description = "3월 예산")
    private BigDecimal mth03;

    @Schema(description = "4월 예산")
    private BigDecimal mth04;

    @Schema(description = "5월 예산")
    private BigDecimal mth05;

    @Schema(description = "6월 예산")
    private BigDecimal mth06;

    @Schema(description = "7월 예산")
    private BigDecimal mth07;

    @Schema(description = "8월 예산")
    private BigDecimal mth08;

    @Schema(description = "9월 예산")
    private BigDecimal mth09;

    @Schema(description = "10월 예산")
    private BigDecimal mth10;

    @Schema(description = "11월 예산")
    private BigDecimal mth11;

    @Schema(description = "12월 예산")
    private BigDecimal mth12;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "터미널ID")
    private String terminalId;

    @Schema(description = "예산통제ID")
    private String bgCodeId;

    @Schema(description = "ATTRIBUTE10 (사유)")
    private String attribute10;

    @Schema(description = "기존 부서코드 (update, delete용)")
    private String oriDeptCode;

    @Schema(description = "기존 계정코드 (update, delete용)")
    private String oriAcctCode;
}


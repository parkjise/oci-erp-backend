/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistUnassignedListResponse.java
 * 설명        : 예산코드 등록 미할당부서 목록 응답 DTO
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "예산코드 등록 미할당부서 목록 응답 DTO")
public class BudgetCodeRegistUnassignedListResponse {

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

    @Schema(description = "부서코드", example = "DEPT001")
    private String deptCde;

    @Schema(description = "부서명", example = "본사")
    private String deptNme;

    @Schema(description = "예산부서명", example = "본사")
    private String bgCtlName;

    @Schema(description = "상위코드", example = "DEPT001")
    private String parentCode;

    @Schema(description = "상위명", example = "상위부서명")
    private String parentName;

    @Schema(description = "하위코드", example = "DEPT002")
    private String childCode;

    @Schema(description = "하위코드명", example = "하위부서명")
    private String childName;
}


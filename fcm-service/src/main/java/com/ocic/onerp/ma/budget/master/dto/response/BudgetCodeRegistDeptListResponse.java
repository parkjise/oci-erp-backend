/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistDeptListResponse.java
 * 설명        : 예산코드 등록 부서 목록 응답 DTO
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
import com.fasterxml.jackson.annotation.JsonProperty;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "예산코드 등록 부서 목록 응답 DTO")
public class BudgetCodeRegistDeptListResponse {

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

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

    @Schema(description = "임시 예산부서명")
    @JsonProperty("tBgCtlName")
    private String tBgCtlName;

    @Schema(description = "임시 상위코드")
    @JsonProperty("tParentCode")
    private String tParentCode;

    @Schema(description = "임시 하위코드")
    @JsonProperty("tChildCode")
    private String tChildCode;
}


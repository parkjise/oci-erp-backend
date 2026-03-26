/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistProjectData.java
 * 설명        : 예산코드 등록 프로젝트 저장 데이터 DTO
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "예산코드 등록 프로젝트 저장 데이터 DTO")
public class BudgetCodeRegistProjectData {

    @Schema(
            description = "행 상태 (C: 생성, U: 수정, D: 삭제)",
            example = "C",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "rowStatus는 필수입니다.")
    @Pattern(regexp = "^([CUD])$", message = "rowStatus는 C/U/D 중 하나여야 합니다.")
    private String rowStatus;

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

    @Schema(description = "예산 프로젝트명", example = "프로젝트A")
    private String bgCtlName;

    @Schema(description = "상위코드", example = "PRJ001")
    private String parentCode;

    @Schema(description = "상위명", example = "상위프로젝트명")
    private String parentName;

    @Schema(description = "하위코드", example = "PRJ002")
    private String childCode;

    @Schema(description = "하위코드명", example = "하위프로젝트명")
    private String childName;

    @Schema(description = "사업장", example = "OSE")
    private String attribute1;

    @Schema(description = "임시 예산 프로젝트명")
    @JsonProperty("tBgCtlName")
    private String tBgCtlName;

    @Schema(description = "임시 상위코드")
    @JsonProperty("tParentCode")
    private String tParentCode;

    @Schema(description = "임시 하위코드")
    @JsonProperty("tChildCode")
    private String tChildCode;

    @JsonIgnore
    @Schema(description = "최종변경자ID")
    private String lastUpdatedBy;

    @JsonIgnore
    @Schema(description = "작업자IP")
    private String terminalId;

    @JsonIgnore
    @Schema(description = "프로그램ID")
    private String programId = "FCM-SERVICE";
}


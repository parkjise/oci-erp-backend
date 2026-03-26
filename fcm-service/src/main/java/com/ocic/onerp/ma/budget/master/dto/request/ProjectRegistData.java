/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistData.java
 * 설명        : 프로젝트 등록 저장 데이터 DTO
 * AS-IS      : ACAC108E0 (dlt_header)
 * 변경이력    :
 * - 2026.02.11 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Schema(description = "프로젝트 등록 저장 데이터 DTO")
public class ProjectRegistData {

    @Schema(
            description = "행 상태 (C: 생성, U: 수정, D: 삭제)",
            example = "C",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "rowStatus는 필수입니다.")
    @Pattern(regexp = "^([CUD])$", message = "rowStatus는 C/U/D 중 하나여야 합니다.")
    private String rowStatus;

    @Schema(description = "회사코드", example = "OSE")
    private String officeId;

    @Schema(description = "사업장코드", example = "OSE")
    private String orgId;

    @Schema(description = "기존사업장코드(update용)", example = "OSE")
    private String oriOrgId;

    @Schema(description = "프로젝트ID", example = "PJ001")
    @NotBlank(message = "프로젝트ID는 필수입니다.")
    private String projectId;

    @Schema(description = "기존프로젝트ID(update용)", example = "PJ001")
    private String oriProjectId;

    @Schema(description = "프로젝트명", example = "프로젝트A")
    private String projectName;

    @Schema(description = "실프로젝트여부", example = "Y")
    private String actPjYn;

    @Schema(description = "상위프로젝트ID", example = "T")
    private String parentPjId;

    @Schema(description = "PARENT 여부", example = "N")
    private String summaryYn;

    @Schema(description = "예산통제여부", example = "N")
    private String budgetControlYn;

    @Schema(description = "사용여부", example = "Y")
    private String useYn;

    @Schema(description = "비고", example = "비고내용")
    private String rem;

    @Schema(description = "AP 금액")
    private String apamt;

    @Schema(description = "AR 금액")
    private String aramt;

    @Schema(description = "공정코드", example = "CC001")
    private String costCode;

    @Schema(description = "시작일자", example = "2026-01-01")
    private String startDate;

    @Schema(description = "종료일자", example = "2026-12-31")
    private String endDate;

    @Schema(description = "유효일(실제 투자종료일)", example = "2026-12-31")
    private String effective;

    @Schema(description = "투자구분", example = "신규착공")
    private String projectGubun;

    @Schema(description = "투자분류", example = "신규사업")
    private String projectType;

    @Schema(description = "투자목적", example = "신규사업")
    private String projectPurpose;

    @Schema(description = "ATTRIBUTE1")
    private String attribute1;

    @Schema(description = "ATTRIBUTE2")
    private String attribute2;

    @Schema(description = "ATTRIBUTE3")
    private String attribute3;

    @Schema(description = "ATTRIBUTE4 (승인자ID)")
    private String attribute4;

    @Schema(description = "ATTRIBUTE5")
    private String attribute5;

    @Schema(description = "ATTRIBUTE6")
    private String attribute6;

    @Schema(description = "ATTRIBUTE7")
    private String attribute7;

    @Schema(description = "ATTRIBUTE8")
    private String attribute8;

    @Schema(description = "ATTRIBUTE9")
    private String attribute9;

    @Schema(description = "ATTRIBUTE10")
    private String attribute10;

    @Schema(description = "첨부파일key")
    private String eatKey;

    @Schema(description = "전자결재 key")
    private String docId;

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


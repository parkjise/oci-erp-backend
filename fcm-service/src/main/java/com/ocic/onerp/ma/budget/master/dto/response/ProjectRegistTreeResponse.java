/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistTreeResponse.java
 * 설명        : 프로젝트 등록 트리 응답 DTO
 * AS-IS      : ACAC108E0 (dlt_tree)
 * 변경이력    :
 * - 2026.02.11 : TO-BE 생성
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
@Schema(description = "프로젝트 등록 트리 응답 DTO")
public class ProjectRegistTreeResponse {

    @Schema(description = "회사코드", example = "OSE")
    private String officeId;

    @Schema(description = "프로젝트ID", example = "PJ001")
    private String projectId;

    @Schema(description = "프로젝트명", example = "프로젝트A")
    private String projectName;

    @Schema(description = "상위프로젝트ID", example = "T")
    private String parentPjId;

    @Schema(description = "트리 레벨", example = "1")
    private Integer level;
}


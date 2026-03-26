/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistSrchRequest.java
 * 설명        : 프로젝트 등록 조회 조건 DTO
 * AS-IS      : ACAC108E0 (dma_search)
 * 변경이력    :
 * - 2026.02.11 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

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
@Schema(description = "프로젝트 등록 조회 조건 DTO")
public class ProjectRegistSrchRequest {

    @Schema(description = "회사코드(사무소ID)", example = "OSE")
    private String asOfficeId;

    @Schema(description = "사업장코드", example = "OSE")
    private String asOrgId;

    @Schema(description = "프로젝트코드", example = "PJ001")
    private String asPjId;

    @Schema(description = "프로젝트명", example = "프로젝트A")
    private String asPjName;
}


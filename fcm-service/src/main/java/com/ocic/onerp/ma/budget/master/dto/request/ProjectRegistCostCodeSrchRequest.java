/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistCostCodeSrchRequest.java
 * 설명        : 프로젝트 등록 공정코드 조회 조건 DTO
 * AS-IS      : ACAC108E0 (dma_reqCostCode)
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
@Schema(description = "프로젝트 등록 공정코드 조회 조건 DTO")
public class ProjectRegistCostCodeSrchRequest {

    @Schema(description = "회사코드(사무소ID)", example = "OSE")
    private String asOfficeId;

    @Schema(description = "사업장코드", example = "OSE")
    private String asOrgId;

    @Schema(description = "공정레벨", example = "%")
    private String asCostLevel;

    @Schema(description = "공정파트", example = "%")
    private String asCostPart;

    @Schema(description = "사용여부", example = "Y")
    private String asEnabledFlag;
}


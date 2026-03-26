/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistCostCodeListResponse.java
 * 설명        : 프로젝트 등록 공정코드 목록 응답 DTO
 * AS-IS      : ACAC108E0 (dlt_resCostCode)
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
@Schema(description = "프로젝트 등록 공정코드 목록 응답 DTO")
public class ProjectRegistCostCodeListResponse {

    @Schema(description = "공정코드", example = "CC001")
    private String costCode;

    @Schema(description = "공정코드명", example = "공정A")
    private String costCodeName;

    @Schema(description = "공정레벨", example = "1")
    private String costLevel;
}


package com.ocic.onerp.hr.management.basic.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 인사마스터 검색 요청 DTO
 */
@Data
public class HrMastrSrchRequest {

    @Schema(description = "사업장 ID")
    private String asOfficeId;

    @Schema(description = "조직 ID")
    private String asOrgId;

    @Schema(description = "사원 번호")
    private String asEmpyId;

    @Schema(description = "재직 상태")
    private String asEmpyStts;

    @Schema(description = "자격 선임 상세 ID")
    private String asPaqllcsId;

    @Schema(description = "기준 년도")
    private String asStnYear;

}

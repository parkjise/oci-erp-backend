package com.ocic.onerp.system.org.dept.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "부서 트리 DTO")
public class DeptTreeDto extends DeptDto {

    @Schema(description = "상위부서코드", example = "DEPT01")
    private String parentDeptCode;

    @Schema(description = "레벨", example = "1")
    private Integer lvl;

    @Schema(description = "정렬순서", example = "00001")
    private String orderP;

    @Schema(description = "단계별 부서명 (Indent)", example = "  경영지원팀")
    private String deptNmeStep;
}

package com.ocic.onerp.appr.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "결재 양식 레이아웃 코드 DTO (MCF_CODES)")
public class AppMcfCodeDto {

    @Schema(description = "양식코드 (PK)", example = "00000172")
    private String mcfCode;

    @Schema(description = "부모 양식코드", example = "LAYOUT")
    private String mcfParentCode;

    @Schema(description = "양식코드 ID (영문/식별자)", example = "header")
    private String mcfCodeId;

    @Schema(description = "양식코드 ID 길이", example = "30")
    private Integer mcfCodeIdLength;

    @Schema(description = "양식코드 명 (한글/출력용)", example = "HEADER")
    private String mcfCodeName;

    @Schema(description = "정렬 순서", example = "1")
    private Integer mcfCodeSort;

    @Schema(description = "실행문 / HTML 태그 내용", example = "<!--[header]-->...")
    private String mcfExec;

    @Schema(description = "사용여부 (Y/N)", example = "Y")
    private String mcfUsecode;

    @Schema(description = "계층 레벨 (Optional)", example = "1")
    private Integer level;

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
    private String rowStatus;
}

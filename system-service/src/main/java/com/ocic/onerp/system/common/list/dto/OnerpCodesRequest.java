/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OnerpCodesRequest.java (system-service)
 * 설명        : ONERP 코드 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.12 : Antigravity (범용 조회용으로 생성)
 */
package com.ocic.onerp.system.common.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "ONERP 코드 조회 요청 DTO")
public class OnerpCodesRequest {
    @Schema(description = "사무실 ID", example = "OFFICE001")
    private String officeId;

    @Schema(description = "모듈", example = "AR")
    private String module;

    @Schema(description = "유형", example = "TYPE001")
    private String type;

    @Schema(description = "코드", example = "CODE001")
    private String code;

    @Schema(description = "이름1", example = "NAME1")
    private String name1;

    @Schema(description = "이름2", example = "NAME2")
    private String name2;

    @Schema(description = "이름 설명", example = "NAME_DESC")
    private String nameDesc;

    @Schema(description = "세그먼트1", example = "SEG1")
    private String segment1;

    @Schema(description = "세그먼트2", example = "SEG2")
    private String segment2;

    @Schema(description = "세그먼트3", example = "SEG3")
    private String segment3;

    @Schema(description = "세그먼트4", example = "SEG4")
    private String segment4;

    @Schema(description = "세그먼트5", example = "SEG5")
    private String segment5;

    @Schema(description = "세그먼트6", example = "SEG6")
    private String segment6;

    @Schema(description = "세그먼트7", example = "SEG7")
    private String segment7;

    @Schema(description = "세그먼트8", example = "SEG8")
    private String segment8;

    @Schema(description = "세그먼트9", example = "SEG9")
    private String segment9;

    @Schema(description = "세그먼트10", example = "SEG10")
    private String segment10;

    @Schema(description = "세그먼트11", example = "SEG11")
    private String segment11;

    @Schema(description = "세그먼트12", example = "SEG12")
    private String segment12;

    @Schema(description = "세그먼트13", example = "SEG13")
    private String segment13;

    @Schema(description = "세그먼트14", example = "SEG14")
    private String segment14;

    @Schema(description = "세그먼트15", example = "SEG15")
    private String segment15;

    @Schema(description = "사용여부", example = "Y")
    private String enabledFlag;

    @Schema(description = "시작일", example = "2026-01-01")
    private String startDate;

    @Schema(description = "종료일", example = "2026-12-31")
    private String endDate;

    @Schema(description = "조직 ID", example = "ORG001")
    private String orgId;
}

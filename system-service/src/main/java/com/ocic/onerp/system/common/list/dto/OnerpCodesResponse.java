/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OnerpCodesResponse.java (system-service)
 * 설명        : ONERP 코드 조회 응답 DTO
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
@Schema(description = "ONERP 코드 조회 응답 DTO")
public class OnerpCodesResponse {
    @Schema(description = "사무실 ID")
    private String officeId;

    @Schema(description = "모듈")
    private String module;

    @Schema(description = "유형")
    private String type;

    @Schema(description = "코드")
    private String code;

    @Schema(description = "이름1")
    private String name1;

    @Schema(description = "이름2")
    private String name2;

    @Schema(description = "이름 설명")
    private String nameDesc;

    @Schema(description = "이름 약어")
    private String nameAbbrv;

    @Schema(description = "세그먼트1")
    private String segment1;

    @Schema(description = "세그먼트2")
    private String segment2;

    @Schema(description = "세그먼트3")
    private String segment3;

    @Schema(description = "세그먼트4")
    private String segment4;

    @Schema(description = "세그먼트5")
    private String segment5;

    @Schema(description = "세그먼트6")
    private String segment6;

    @Schema(description = "세그먼트7")
    private String segment7;

    @Schema(description = "세그먼트8")
    private String segment8;

    @Schema(description = "세그먼트9")
    private String segment9;

    @Schema(description = "세그먼트10")
    private String segment10;

    @Schema(description = "세그먼트11")
    private String segment11;

    @Schema(description = "세그먼트12")
    private String segment12;

    @Schema(description = "세그먼트13")
    private String segment13;

    @Schema(description = "세그먼트14")
    private String segment14;

    @Schema(description = "세그먼트15")
    private String segment15;

    @Schema(description = "사용여부")
    private String enabledFlag;

    @Schema(description = "시작일")
    private String startDate;

    @Schema(description = "종료일")
    private String endDate;

    @Schema(description = "조직 ID")
    private String orgId;
}

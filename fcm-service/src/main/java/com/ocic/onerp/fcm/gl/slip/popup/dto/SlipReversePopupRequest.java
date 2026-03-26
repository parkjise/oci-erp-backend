package com.ocic.onerp.fcm.gl.slip.popup.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "전표 역분개 요청")
public class SlipReversePopupRequest {

    @Schema(description = "원본 전표 헤더 ID")
    private String sourceSlpHeaderId;

    @Schema(description = "새 회계 일자")
    private String newGlDate;

    @Schema(description = "새 작성 부서")
    private String newDept;

    @Schema(description = "새 적요")
    private String newDescription;

    @Schema(description = "변경 전 문자열")
    private String changeFrom;

    @Schema(description = "변경 후 문자열")
    private String changeTo;

    @Schema(description = "역분개 유형 (1: Sign, 2: Switch)")
    private String reverseType;
}

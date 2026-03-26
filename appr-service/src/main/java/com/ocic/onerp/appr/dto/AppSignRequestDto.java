/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppSignRequestDto.java
 * 설명        : 결재 처리(승인/반려) 요청 DTO
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "결재 처리 요청")
public class AppSignRequestDto {

    @Schema(description = "결재 처리 코드 (APPROVE: 승인, REJECT: 반려)", example = "APPROVE", requiredMode = Schema.RequiredMode.REQUIRED)
    private String actionCode;

    @Schema(description = "결재 의견", example = "승인합니다.")
    private String comment;
}

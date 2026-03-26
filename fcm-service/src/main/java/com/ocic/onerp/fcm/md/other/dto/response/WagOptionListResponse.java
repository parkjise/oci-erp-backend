/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WagOptionListResponse.java
 * 설명        : 출장비 추가항목 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.21 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "출장비 추가항목 조회 응답 DTO")
public class WagOptionListResponse {

    @Schema(description = "출장비추가항목ID")
    private String bizTripWageItemId;

    @Schema(description = "출장비항목ID")
    private String bizTripWageId;

    @Schema(description = "추가항목코드")
    private String addItemCode;

    @Schema(description = "계산식(+,-,*,/,고정)")
    private String calType;

    @Schema(description = "금액")
    private String amount;

    @Schema(description = "ATTRIBUTE1")
    private String attribute1;

    @Schema(description = "ATTRIBUTE2")
    private String attribute2;

    @Schema(description = "ATTRIBUTE3")
    private String attribute3;

    @Schema(description = "ATTRIBUTE4")
    private String attribute4;

    @Schema(description = "ATTRIBUTE5")
    private String attribute5;
}


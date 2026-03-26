/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WagOptionListData.java
 * 설명        : 출장비 추가항목 저장 데이터 DTO
 * 변경이력    :
 * - 2026.01.21 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "출장비 추가항목 저장 데이터 DTO")
public class WagOptionListData {

    // ======================
    // 제어 필드
    // ======================

    @Schema(
            description = "행 상태 (C: 생성, U: 수정, D: 삭제)",
            example = "C",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "rowStatus는 필수입니다.")
    @Pattern(regexp = "^([CUD])$", message = "rowStatus는 C/U/D 중 하나여야 합니다.")
    private String rowStatus;

    // ======================
    // 데이터 필드
    // ======================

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

    // ======================
    // 저장 공통 필드 (서비스에서 세팅)
    // ======================

    @JsonIgnore
    @Schema(description = "최종변경자ID")
    private String lastUpdatedBy;

    @JsonIgnore
    @Schema(description = "작업자IP")
    private String terminalId;

    @JsonIgnore
    @Schema(description = "프로그램ID")
    private String programId = "FCM-SERVICE";
}


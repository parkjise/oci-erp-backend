/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WagOptionListSrchRequest.java
 * 설명        : 출장비 추가항목 조회 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "출장비 추가항목 조회 요청 DTO")
public class WagOptionListSrchRequest {

    @NotBlank(message = "출장비항목ID는 필수입니다.")
    @Schema(description = "출장비항목ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private String asBizTripWageId;
}


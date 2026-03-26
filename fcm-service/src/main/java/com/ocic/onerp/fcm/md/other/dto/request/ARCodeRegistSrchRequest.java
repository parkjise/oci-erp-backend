/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistSrchRequest.java
 * 설명        : 코드등록 조회 조건 DTO
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.dto.request;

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
@Schema(description = "코드등록 검색 요청 DTO")
public class ARCodeRegistSrchRequest {

    @Schema(description = "사업장ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "코드타입", example = "ACCDMG")
    private String asCdeType;
}


/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EtcCodeRegistSrchRequest.java
 * 설명        : 기타코드 조회 조건 DTO
 * 변경이력    :
 * - 2026.01.21 : 박지연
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
@Schema(description = "기타코드 등록 검색 요청 DTO")
public class EtcCodeRegistSrchRequest {

    @Schema(description = "사업장ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "타입", example = "ACCDMG")
    private String asType;
}
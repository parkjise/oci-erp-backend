/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeRegistSrchRequest.java
 * 설명        : 거래유형 등록 조회 조건 DTO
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
@Schema(description = "거래유형 등록 검색 요청 DTO")
public class TransTypeRegistSrchRequest {

    @Schema(description = "사업장ID", example = "OSE")
    private String asOfficeId;
}


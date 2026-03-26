/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PossibleGlDateResponse.java (fcm-service)
 * 설명        : 가능한 회계일자 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "가능한 회계일자 조회 응답")
public class PossibleGlDateResponse {

    @Schema(description = "가능한 회계일자 (YYYYMMDD)", example = "20260116")
    private String glDate;
}

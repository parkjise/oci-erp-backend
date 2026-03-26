/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PossibleGlDateRequest.java (fcm-service)
 * 설명        : 가능한 회계일자 조회 요청 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "가능한 회계일자 조회 요청")
public class PossibleGlDateRequest {

    @NotBlank
    @Schema(description = "사무소 ID", example = "1000")
    private String officeId;

    @NotBlank
    @Schema(description = "회계일자 (YYYYMMDD)", example = "20260116")
    private String glDate;
}

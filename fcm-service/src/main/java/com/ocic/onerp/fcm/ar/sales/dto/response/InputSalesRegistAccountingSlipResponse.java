/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistAccountingSlipResponse.java (fcm-service)
 * 설명        : 입력매출 회계전표 생성 응답 DTO
 * 변경이력    :
 * - 2026.01.15 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 회계전표 생성 응답")
public class InputSalesRegistAccountingSlipResponse {

    @Schema(description = "전표 헤더 ID")
    private Long slpHeaderId;

    @Schema(description = "메시지")
    private String message;
}

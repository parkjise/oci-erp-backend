/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessCanclPopupResponse.java (fcm-service)
 * 설명        : 지급처리 취소 팝업 응답 DTO
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "지급처리 취소 팝업 응답 DTO")
public class PaymentProcessCanclPopupResponse {

    @Schema(description = "신규 지급ID")
    private Long newPaymentId;

    @Schema(description = "신규 인보이스ID")
    private Long newInvoiceId;

    @Schema(description = "처리결과")
    private String result;

    @Schema(description = "에러메시지")
    private String errBuff;
}

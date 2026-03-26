/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessCanclPopupRequest.java (fcm-service)
 * 설명        : 지급처리 취소 팝업 요청 DTO
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "지급처리 취소 팝업 요청 DTO")
public class PaymentProcessCanclPopupRequest {

    @Schema(description = "지급ID", example = "12345")
    private Long paymentId;

    @Schema(description = "신규 회계일자", example = "20260223")
    private String glDate;

    @Schema(description = "신규 통화", example = "KRW")
    private String curr;

    @Schema(description = "신규 환율일자", example = "20260223")
    private String exDate;

    @Schema(description = "신규 환율타입", example = "Daily Rate")
    private String exType;

    @Schema(description = "신규 환율", example = "1")
    private BigDecimal exRate;

    @Schema(description = "사용자ID")
    private String userId;

    @Schema(description = "언어코드")
    private String lang;

    @Schema(description = "기능통화")
    private String funcCurr;

    @Schema(description = "사무소ID")
    private String officeId;
}

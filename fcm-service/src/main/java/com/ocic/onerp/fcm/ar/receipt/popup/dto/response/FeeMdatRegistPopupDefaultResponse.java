/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupDefaultResponse.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 초기값 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "수수료/조정 등록 팝업 초기값 조회 응답")
public class FeeMdatRegistPopupDefaultResponse {

    @Schema(description = "매출 번호")
    private String salesNo;

    @Schema(description = "매출 일자")
    private String saleDate;

    @Schema(description = "가능 금액 (잔액)")
    private BigDecimal possibleAmt;

    @Schema(description = "가능 금액 원화 (잔액 원화)")
    private BigDecimal janKr;

    @Schema(description = "청구 거래처 번호")
    private String billCustNo;

    @Schema(description = "지급 거래처 번호")
    private String payCustNo;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "환율 유형")
    private String exRateType;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "평가금액 원화")
    private BigDecimal evaluAmtKr;

    @Schema(description = "평가환율")
    private BigDecimal evaluExRate;

    @Schema(description = "평가존재여부")
    private String evaluExistYn;
}

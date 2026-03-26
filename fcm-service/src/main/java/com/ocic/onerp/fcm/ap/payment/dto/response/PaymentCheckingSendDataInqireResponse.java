/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCheckingSendDataInqireResponse.java (fcm-service)
 * 설명        : 당좌송부용자료 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.19 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 당좌송부용자료 조회 응답 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "당좌송부용자료 조회 응답 DTO")
public class PaymentCheckingSendDataInqireResponse {

    /** 은행코드 */
    @Schema(description = "입금은행코드")
    private String bankCode;

    /** 은행명 */
    @Schema(description = "입금은행")
    private String bankName;

    /** 거래처은행코드 */
    @Schema(description = "거래처은행코드")
    private String custBankCode;

    /** 거래처은행명 */
    @Schema(description = "거래처은행명")
    private String custBankName;

    /** 입금계좌번호 */
    @Schema(description = "입금계좌번호")
    private String custAcctNbr;

    /** 입금액 */
    @Schema(description = "입금액")
    private BigDecimal accountedAmt;

    /** 예금주 */
    @Schema(description = "예금주")
    private String bankDeposit;

    /** 입금통장표시 */
    @Schema(description = "입금통장표시")
    private String bankDisp;

    /** 출금통장표시 */
    @Schema(description = "출금통장표시")
    private String accountDisp;

    /** 메모 */
    @Schema(description = "메모")
    private String bigo;

    /** 지급방법명 */
    @Schema(description = "지급방법")
    private String payMthName;

    /** 문서ID */
    @Schema(description = "문서ID")
    private Long docId;
}


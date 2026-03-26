/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLiabilityBalanceInqireResponse.java (fcm-service)
 * 설명        : 거래처별 채무잔액 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.26 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 거래처별 채무잔액 조회 응답 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "거래처별 채무잔액 조회 응답 DTO")
public class VendorLiabilityBalanceInqireResponse {

    /** 거래처번호 */
    @Schema(description = "거래처번호")
    private String custNo;

    /** 거래처명 */
    @Schema(description = "거래처명")
    private String custName;

    /** 통화단위 */
    @Schema(description = "통화단위")
    private String currUnit;

    /** 계정코드 */
    @Schema(description = "계정코드")
    private String accCde;

    /** 계정명 */
    @Schema(description = "계정명")
    private String accName;

    /** 청구금액 */
    @Schema(description = "청구금액")
    private BigDecimal reqAmt;

    /** 지급금액 */
    @Schema(description = "지급금액")
    private BigDecimal paidAmt;

    /** 적용금액 */
    @Schema(description = "적용금액")
    private BigDecimal appliedAmt;

    /** 미지급금액 */
    @Schema(description = "미지급금액")
    private BigDecimal unpaidAmt;

    /** 청구금액(원화) */
    @Schema(description = "청구금액(원화)")
    private BigDecimal reqAmtKr;

    /** 지급금액(원화) */
    @Schema(description = "지급금액(원화)")
    private BigDecimal paidAmtKr;

    /** 적용금액(원화) */
    @Schema(description = "적용금액(원화)")
    private BigDecimal appliedAmtKr;

    /** 미지급금액(원화) */
    @Schema(description = "미지급금액(원화)")
    private BigDecimal unpaidAmtKr;

    /** 지급증명서 작성부서 */
    @Schema(description = "지급증명서 작성부서")
    private String mkDeptPayCertf;

    /** 지급증명서 작성일자 */
    @Schema(description = "지급증명서 작성일자")
    private String mkDatePayCertf;

    /** 지급증명서 일련번호 */
    @Schema(description = "지급증명서 일련번호")
    private String serPayCertf;

    /** 외화 형식 */
    @Schema(description = "외화 형식")
    private String eCurrFormat;

    /** 외화 소수점 자릿수 */
    @Schema(description = "외화 소수점 자릿수")
    private Integer eCurrDeci;

    /** 통화 */
    @Schema(description = "통화")
    private String asGCurr;

    /** 통화 소수점 자릿수 */
    @Schema(description = "통화 소수점 자릿수")
    private Integer asGCurrDeci;

    /** 통화 형식 */
    @Schema(description = "통화 형식")
    private String asGCurrFormat;
}

/*
 * Project     : ONERP
 * File Name   : ErnCalcInputDetailResponse.java
 * Description : 수익률재계산 입력 - 상세 조회 응답 DTO
 * AS-IS Ref   : W_TR_BA204E0 (dw_2 SELECT)
 * History     :
 * - 2026.03.19 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "수익률재계산 입력 - 상세 조회 응답")
public class ErnCalcInputDetailResponse extends ErnCalcInputListResponse {

    /* === 예치금 계정 === */
    @Schema(description = "예치금 계정코드")
    private String accCode;

    /* === 출금 은행 상세 === */
    @Schema(description = "출금 은행코드")
    private String bankCodeD;

    @Schema(description = "출금 은행명")
    private String bankNameD;

    @Schema(description = "출금 계좌번호")
    private String accNbrCodeD;

    /* === 환율 === */
    @Schema(description = "환율일자")
    private String exchgDate;

    /* === 환차손익 (편집 가능) === */
    @Schema(description = "환차손익")
    private BigDecimal gainLoss;

    @Schema(description = "외화수입이자")
    private BigDecimal gainLossFr;

    @Schema(description = "출금환율")
    private BigDecimal exchgRateD;

    /* === 계산기간 === */
    @Schema(description = "계산기간 (YYYYMMDD, NULL이면 인출일)")
    private String attribute4D;

    @Schema(description = "차익/차손 구분 (화면 표시용, DB 미저장)")
    private String attribute8;

    /* === 출금계정명 === */
    @Schema(description = "출금계정명 (F_GET_ACC_NAME)")
    private String accCodeNameD;
}

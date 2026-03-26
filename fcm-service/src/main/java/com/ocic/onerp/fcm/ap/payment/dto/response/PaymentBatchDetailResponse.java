/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchDetailResponse.java
 * 설명        : 지급처리(일괄) 상세 목록 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.26 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리(일괄) 상세 목록 조회 응답")
public class PaymentBatchDetailResponse {

    @Schema(description = "송장 번호")
    private String apInvoiceNo;

    @Schema(description = "송장 거래처 번호")
    private String invCusCde;

    @Schema(description = "송장 거래처 명")
    private String invCusNme;

    @Schema(description = "송장 통화")
    private String invCurr;

    @Schema(description = "송장 환율 구분")
    private String invExType;

    @Schema(description = "송장 환율")
    private Double invExRate;

    @Schema(description = "송장 외화 금액")
    private Double invEntAmt;

    @Schema(description = "송장 원화 금액")
    private Double invAcctAmt;

    @Schema(description = "환차익 금액")
    private Double gainLossAmt;

    @Schema(description = "송장 계정 코드")
    private String invAccCde;

    @Schema(description = "송장 계정 명")
    private String invAccNme;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "귀속 부서")
    private String pssnDept;

    @Schema(description = "지급 임시 ID")
    private Long payTempId;

    @Schema(description = "작성 부서")
    private String mkDept;

    @Schema(description = "작성 일자")
    private String mkDate;

    @Schema(description = "작성 순번")
    private Integer mkSer;

    @Schema(description = "지급 조건")
    private String terms;

    @Schema(description = "지급 방법")
    private String payMthd;

    @Schema(description = "외화 포맷")
    private String eCurrFormat;

    @Schema(description = "외화 소수점")
    private Integer eCurrDeci;

    @Schema(description = "기준 통화")
    private String gCurr;

    @Schema(description = "기준 통화 소수점")
    private Integer gCurrDeci;

    @Schema(description = "기준 통화 포맷")
    private String gCurrFormat;
}

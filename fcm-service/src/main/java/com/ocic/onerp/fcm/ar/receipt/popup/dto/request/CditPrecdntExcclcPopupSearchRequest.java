/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CditPrecdntExcclcPopupSearchRequest.java (fcm-service)
 * 설명        : 채권선수금정산 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class CditPrecdntExcclcPopupSearchRequest {
    @Schema(description = "사업장 ID")
    private String officeId;

    @Schema(description = "부서 ID")
    private String orgId;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "거래처번호")
    private String custNo;

    @Schema(description = "거래처명")
    private String custName;

    @Schema(description = "관련 거래처번호")
    private String conCustNo;

    @Schema(description = "조회일자 구분 (S: 매출일, R: 회계일)")
    private String dateType;

    @Schema(description = "조회 시작일")
    private String dateFr;

    @Schema(description = "조회 종료일")
    private String dateTo;

    @Schema(description = "수금금액")
    private BigDecimal receiptAmt;

    @Schema(description = "수금금액(원화)")
    private BigDecimal receiptAmtKr;

    @Schema(description = "영업사원")
    private String salesMan;

    @Schema(description = "기타 구분")
    private String miscType;

    @Schema(description = "수금일자")
    private String receiptDate;

    @Schema(description = "수금부서")
    private String receiptDept;

    @Schema(description = "수금부서명")
    private String receiptDeptName;

    @Schema(description = "환율유형")
    private String exRateType;

    @Schema(description = "수금정산유형")
    private String receiptApplyType;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "수금통화")
    private String rCurr;

    @Schema(description = "수금통화 자릿수", defaultValue = "2")
    private Integer rCurrDeci;

    @Schema(description = "수금통화 포맷")
    private String rCurrFormat;

    @Schema(description = "기준통화")
    private String gCurr;

    @Schema(description = "기준통화 자릿수", defaultValue = "0")
    private Integer gCurrDeci;

    @Schema(description = "기준통화 포맷")
    private String gCurrFormat;

    // Additional fields for query logic if needed
    @Schema(description = "코드")
    private String code;

    @Schema(description = "모듈")
    private String module;

    @Schema(description = "유형")
    private String type;
}

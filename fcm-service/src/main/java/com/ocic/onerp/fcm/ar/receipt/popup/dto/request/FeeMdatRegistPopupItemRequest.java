/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupItemRequest.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 저장 항목 요청 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.request;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "수수료/조정 등록 팝업 저장 항목 요청")
public class FeeMdatRegistPopupItemRequest {

    @Schema(description = "행 상태 (C:생성, U:수정, D:삭제)")
    private String rowStatus;

    @Schema(description = "적용 ID")
    private String applyId;

    @Schema(description = "매출 마스터 ID")
    private Long slsMstId;

    @Schema(description = "수금 ID")
    private Long receiptId;

    @Schema(description = "매출 번호")
    private String salesNo;

    @Schema(description = "적용 유형")
    private String applyType; // 'Adjust'

    @Schema(description = "매출 통화")
    private String saleCurr;

    @Schema(description = "매출 환율 유형")
    private String saleExType;

    @Schema(description = "매출 환율")
    private BigDecimal saleExRate;

    @Schema(description = "수금 통화")
    private String receiptCurr;

    @Schema(description = "수금 환율 유형")
    private String receiptExType;

    @Schema(description = "수금 환율")
    private BigDecimal receiptExRate;

    @Schema(description = "비용 금액(발생)")
    private BigDecimal applyAmt;

    @Schema(description = "비용 금액(원화)")
    private BigDecimal applyAmtKr;

    @Schema(description = "환산 원화")
    private BigDecimal salesApplyAmtKr;

    @Schema(description = "환차손익")
    private BigDecimal gainLossAmt;

    @Schema(description = "회계 일자")
    private String glDate;

    @Schema(description = "수금 일자")
    private String receiptDate;

    @Schema(description = "매출 일자")
    private String saleDate;

    @Schema(description = "정산 항목")
    private String attribute1;

    @Schema(description = "관리 항목")
    private String attribute6;

    @Schema(description = "관리 항목명")
    private String accMgmtNbr2Nme; // This might not be saved, but kept for UI

    @Schema(description = "이종통화율")
    private BigDecimal crossCurrRate;

    @Schema(description = "수금 정산액")
    private BigDecimal allocatedReceiptAmt;

    @Schema(description = "수금 정산액(원화)")
    private BigDecimal allocatedReceiptAmtKr;

    // Attributes
    private String attribute2;
    private String attribute3;
    private String attribute4;
    private String attribute5;
    private String attribute7;
    private String attribute8;
    private String attribute9;
    private String attribute10;

    private String userId;

    private String payCustNo;
}

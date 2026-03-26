/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupResponse.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 응답 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.response;

import java.math.BigDecimal; // Import BigDecimal
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "수수료/조정 등록 팝업 응답 DTO")
public class FeeMdatRegistPopupResponse {

    @Schema(description = "정산 ID")
    private Long applyId;

    @Schema(description = "매출마스터 ID")
    private Long slsMstId;

    @Schema(description = "매출번호")
    private String salesNo;

    @Schema(description = "수금 ID")
    private Long receiptId;

    @Schema(description = "정산타입")
    private String applyType;

    @Schema(description = "매출일자")
    private String saleDate;

    @Schema(description = "매출화폐")
    private String saleCurr;

    @Schema(description = "정산금액(발생)")
    private BigDecimal applyAmt;

    @Schema(description = "정산금액(원화)")
    private BigDecimal applyAmtKr;

    @Schema(description = "환차손익")
    private BigDecimal gainLossAmt;

    @Schema(description = "전표 ID")
    private Long slpHeaderId;

    @Schema(description = "회계전표번호")
    private String glSlipNo;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "상태 클래스")
    private String statusClass;

    @Schema(description = "귀속부서")
    private String attribute9;

    @Schema(description = "귀속부서명")
    private String attribute9Name;

    @Schema(description = "매출환율유형")
    private String saleExType;

    @Schema(description = "매출환율")
    private BigDecimal saleExRate;

    @Schema(description = "수금일자")
    private String receiptDate;

    @Schema(description = "수금통화")
    private String receiptCurr;

    @Schema(description = "수금환율유형")
    private String receiptExType;

    @Schema(description = "수금환율")
    private BigDecimal receiptExRate;

    @Schema(description = "청구처번호")
    private String billCustno;

    @Schema(description = "지불처번호")
    private String payCustno;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "작업일자")
    private String wrkDate;

    @Schema(description = "전표예외대상")
    private String exptnTgt;

    @Schema(description = "전표라인 ID")
    private Long slpLineId;

    @Schema(description = "속성1")
    private String attribute1;
    @Schema(description = "속성2")
    private String attribute2;
    @Schema(description = "속성3")
    private String attribute3;
    @Schema(description = "속성4")
    private String attribute4;
    @Schema(description = "속성5")
    private String attribute5;
    @Schema(description = "속성6")
    private String attribute6;
    @Schema(description = "속성7")
    private String attribute7;
    @Schema(description = "속성8")
    private String attribute8;
    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "반제여부")
    private String reverseFlag;

    @Schema(description = "선수금정산금액")
    private BigDecimal onacctApplyAmt;

    @Schema(description = "선수금정산 ID")
    private Long onacctApplyId;

    @Schema(description = "선수금미정산금액")
    private BigDecimal onacctUnapplyAmt;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "매출정산금액(원화)")
    private BigDecimal salesApplyAmtKr;

    @Schema(description = "전표처리버튼")
    private String pCrtSlp;

    @Schema(description = "통화포맷")
    private String eCurrFormat;

    @Schema(description = "통화소수점")
    private Integer eCurrDeci;

    @Schema(description = "배부수금액")
    private BigDecimal allocatedReceiptAmt;

    @Schema(description = "배부수금액(원화)")
    private BigDecimal allocatedReceiptAmtKr;

    @Schema(description = "교차환율")
    private BigDecimal crossCurrRate;

    @Schema(description = "조정금액")
    private BigDecimal adjAmt;

    @Schema(description = "조정금액(원화)")
    private BigDecimal adjAmtKr;

    @Schema(description = "신고금액(원화)")
    private BigDecimal applyEvaluAmtKr;

    @Schema(description = "외화평가손익")
    private BigDecimal evaluGainLossAmt;

    @Schema(description = "평가환율")
    private BigDecimal evaluExRate;
}

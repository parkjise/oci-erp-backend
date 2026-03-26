/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CditPrecdntExcclcPopupResponse.java (fcm-service)
 * 설명        : 채권선수금정산 팝업 응답 DTO
 * 변경이력    :
 * - 2026.01.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "채권선수금정산 팝업 응답 DTO")
public class CditPrecdntExcclcPopupResponse {

    @Schema(description = "순번")
    private String seq;

    @Schema(description = "선택여부")
    private String chk;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "매출일자")
    private String salesDate;

    @Schema(description = "매출번호")
    private String salesNo;

    @Schema(description = "매출통화")
    private String saleCurr;

    @Schema(description = "잔액")
    private BigDecimal remainAmt;

    @Schema(description = "미정산금액")
    private BigDecimal unappliedAmt;

    @Schema(description = "미정산금액(당월)")
    private BigDecimal cUnappliedAmtJan;

    @Schema(description = "배부수금액")
    private BigDecimal allocatedReceiptAmt;

    @Schema(description = "교차환율")
    private BigDecimal crossCurrRate;

    @Schema(description = "적요1")
    private String rem1;

    @Schema(description = "PO 번호")
    private String poNo;

    @Schema(description = "매출부서명")
    private String salesDeptName;

    @Schema(description = "거래처명")
    private String custName;

    @Schema(description = "청구처명")
    private String billCustName;

    @Schema(description = "납품처명")
    private String shipCustName;

    @Schema(description = "진행률")
    private String percent;

    @Schema(description = "만기일자")
    private String dueDate;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "입금계정코드")
    private String recAccCde;

    @Schema(description = "매출부서")
    private String salesDept;

    @Schema(description = "환율유형")
    private String exRateType;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "사업자등록번호")
    private String vatNumber;

    @Schema(description = "사업자명")
    private String vatName;

    @Schema(description = "CI 번호")
    private String ciNumber;

    @Schema(description = "속성7")
    private String attribute7;

    @Schema(description = "BL 번호")
    private String blNumber;

    @Schema(description = "속성6")
    private String attribute6;

    @Schema(description = "미정산금액 체크")
    private BigDecimal unappliedAmtChk;

    @Schema(description = "미정산금액(원화) 체크")
    private BigDecimal unappliedAmtKrChk;

    @Schema(description = "잔액 체크")
    private BigDecimal remainAmtChk;

    @Schema(description = "잔액(원화) 체크")
    private BigDecimal remainAmtKrChk;

    @Schema(description = "잔액 미정산금액")
    private BigDecimal unappliedAmtRem;

    @Schema(description = "영업사원")
    private String salesPerson;

    @Schema(description = "미수금액(원화)")
    private BigDecimal receivableAmtKr;

    @Schema(description = "수금금액(원화)")
    private BigDecimal receiptAmtKr;

    @Schema(description = "잔액(원화)")
    private BigDecimal remainAmtKr;

    @Schema(description = "수금통화")
    private String receiptCurr;

    @Schema(description = "수금통화 자릿수")
    private Integer receiptCurrDeci;

    @Schema(description = "수금통화 포맷")
    private String receiptCurrFormat;

    @Schema(description = "배부수금액(원화)")
    private BigDecimal allocatedReceiptAmtKr;

    @Schema(description = "평가금액(원화)")
    private BigDecimal evaluAmtKr;

    @Schema(description = "평가통화 환산율")
    private BigDecimal eCurrConvRate;

    @Schema(description = "미수금액")
    private BigDecimal receivableAmt;

    @Schema(description = "평가금액")
    private BigDecimal evaluAmt;

    @Schema(description = "평가환율")
    private BigDecimal evaluExRate;

    @Schema(description = "평가존재여부")
    private String evaluExistYn;

    @Schema(description = "미수금액1")
    private BigDecimal receivableAmt1;

    @Schema(description = "수금금액")
    private BigDecimal receiptAmt;

    @Schema(description = "매출마스터 ID")
    private String slsMstId;

    @Schema(description = "거래처번호")
    private String custNo;

    @Schema(description = "청구처번호")
    private String billCustNo;

    @Schema(description = "청구등록번호")
    private String billRegtNo;

    @Schema(description = "납품처번호")
    private String shipCustNo;

    @Schema(description = "지불처번호")
    private String payCustNo;

    @Schema(description = "지불처명")
    private String payCustName;

    @Schema(description = "입금계정명")
    private String recAccNme;

    @Schema(description = "사업장 ID")
    private String officeId;

    @Schema(description = "구분")
    private String dvs;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "속성3")
    private String attribute3;

    @Schema(description = "미정산금액(원화)")
    private BigDecimal unappliedAmtKr;

    @Schema(description = "주문순번")
    private String orderSeq;

    @Schema(description = "평가통화 포맷")
    private String eCurrFormat;

    @Schema(description = "평가통화 자릿수")
    private Integer eCurrDeci;

    @Schema(description = "기준통화")
    private String gCurr;

    @Schema(description = "기준통화 자릿수")
    private Integer gCurrDeci;

    @Schema(description = "기준통화 포맷")
    private String gCurrFormat;

    @Schema(description = "부호")
    private String sign;

    // Alias fields from XML mapping if needed
    // private BigDecimal cUnappliedAmt;
    // private BigDecimal cRemainAmt;
    // private BigDecimal cRemainAmtKr;
    // private BigDecimal cEvaluAmtKrPer;
    // private BigDecimal cUnappliedAmtKr;
    // private BigDecimal cAllocatedReceiptAmtS;
}

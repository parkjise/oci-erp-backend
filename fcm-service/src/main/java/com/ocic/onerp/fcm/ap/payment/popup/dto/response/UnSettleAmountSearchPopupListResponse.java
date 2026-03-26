/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnSettleAmountSearchPopupListResponse.java (fcm-service)
 * 설명        : 미정산금액찾기 팝업 검색 결과 DTO
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "미정산금액찾기 팝업 검색 결과 DTO")
public class UnSettleAmountSearchPopupListResponse {

    @Schema(description = "선택여부")
    private String chk;

    @Schema(description = "사무소ID")
    private String mkOfficeId;

    @Schema(description = "지급품의결의부서")
    private String mkDeptPayCertf;

    @Schema(description = "지급품의결의일자")
    private String mkDatePayCertf;

    @Schema(description = "지급품의결의일련번호")
    private Integer serPayCertf;

    @Schema(description = "지급품의결의부서명")
    private String mkDeptName;

    @Schema(description = "구분")
    private String dvs;

    @Schema(description = "거래처번호")
    private String custNo;

    @Schema(description = "거래처명")
    private String custName;

    @Schema(description = "인보이스유형")
    private String invoiceType;

    @Schema(description = "승인금액")
    private BigDecimal reqAmt;

    @Schema(description = "외화금액")
    private BigDecimal frgnCurrAmt;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "지급희망일")
    private String hopeDate;

    @Schema(description = "지급수단")
    private String cstPayMthd;

    @Schema(description = "환율유형")
    private String exchangeRateType;

    @Schema(description = "환율")
    private BigDecimal exchangeRate;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "작성자ID")
    private String makeUserId;

    @Schema(description = "작성자명")
    private String makeUserName;

    @Schema(description = "인보이스번호")
    private String invoiceNo;

    @Schema(description = "인보이스ID")
    private Long invoiceId;

    @Schema(description = "미지급액")
    private BigDecimal janAmt;

    @Schema(description = "외화미지급액")
    private BigDecimal frgnJanAmt;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "사업장명")
    private String orgName;

    @Schema(description = "지급조건")
    private String paymentTerms;

    @Schema(description = "지급완료금액")
    private BigDecimal paidAmount;

    @Schema(description = "지급완료외화금액")
    private BigDecimal paidFrgnAmount;

    @Schema(description = "GL일자")
    private String glDate;

    @Schema(description = "정산가능액")
    private BigDecimal applyAmt;

    @Schema(description = "정산가능액(원화)")
    private BigDecimal applyAmtKr;

    @Schema(description = "미정산잔액")
    private BigDecimal unappliedAmtRem;

    @Schema(description = "승인미지급액")
    private BigDecimal reqJanAmt;

    @Schema(description = "승인외화미지급액")
    private BigDecimal reqFrgnJanAmt;

    @Schema(description = "통화포맷")
    private String eCurrFormat;

    @Schema(description = "통화소수점")
    private Integer eCurrDeci;

    @Schema(description = "기준통화")
    private String gCurr;

    @Schema(description = "기준통화소수점")
    private Integer gCurrDeci;

    @Schema(description = "기준통화포맷")
    private String gCurrFormat;

    @Schema(description = "평가금액")
    private BigDecimal evaluAmt;

    @Schema(description = "평가금액(원화)")
    private BigDecimal evaluAmtKr;

    @Schema(description = "평가환율")
    private BigDecimal evaluExRate;

    @Schema(description = "평가여부")
    private String evaluExistYn;

    @Schema(description = "귀속부서")
    private String pssnDept;

    @Schema(description = "귀속부서명")
    private String pssnDeptName;
}

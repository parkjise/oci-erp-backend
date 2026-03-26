/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatPopupResponse.java (fcm-service)
 * 설명        : 매출부가세 생성 팝업 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 * - 2026.02.24 : AS-IS selectPopUpDetailList 필드 전체 반영
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 생성 팝업 조회 응답 DTO")
public class SalesVatPopupResponse {

    @Schema(description = "선택여부", example = "N")
    private String chk;

    @Schema(description = "매출번호")
    private String salesNo;

    @Schema(description = "매출마스터ID")
    private String slsMstId;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "계약거래처코드")
    private String contCustno;

    @Schema(description = "계약거래처명")
    private String contCustName;

    @Schema(description = "청구거래처코드")
    private String custno;

    @Schema(description = "청구거래처명")
    private String custName;

    @Schema(description = "사업자번호")
    private String regtno;

    @Schema(description = "매출일자")
    private String salesDate;

    @Schema(description = "부서명")
    private String deptNme;

    @Schema(description = "영업사원")
    private String salesPerson;

    @Schema(description = "매출유형")
    private String salesType;

    @Schema(description = "인보이스유형")
    private String invoiceType;

    @Schema(description = "부가세코드")
    private String vatCode;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "영수구분")
    private String taxDemand;

    @Schema(description = "공급가액 (원화)")
    private BigDecimal supAmt;

    @Schema(description = "부가세액 (원화)")
    private BigDecimal taxAmt;

    @Schema(description = "품목명")
    private String matName;

    @Schema(description = "상세속성1")
    private String dAttribute1;

    @Schema(description = "수출서류번호")
    private String attribute3;

    @Schema(description = "주문번호")
    private String ordNo;

    @Schema(description = "공급가액 (외화)")
    private BigDecimal revenueAmtFr;

    @Schema(description = "부가세액 (외화)")
    private BigDecimal vatAmtFr;
}

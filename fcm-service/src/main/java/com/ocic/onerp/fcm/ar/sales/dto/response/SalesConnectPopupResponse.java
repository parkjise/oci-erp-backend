/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConnectPopupResponse.java (fcm-service)
 * 설명        : 매출연결 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.27 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Schema(description = "매출연결 팝업 목록 응답 DTO")
public class SalesConnectPopupResponse {

    @Schema(description = "매출마스터ID")
    private String slsMstId;

    @Schema(description = "매출번호")
    private String salesNo;

    @Schema(description = "사업장")
    private String orgId;

    @Schema(description = "계약거래처코드")
    private String contCustno;

    @Schema(description = "계약거래처명")
    private String contCustName;

    @Schema(description = "세금거래처코드")
    private String custno;

    @Schema(description = "세금거래처명")
    private String custName;

    @Schema(description = "사업자등록번호")
    private String regtno;

    @Schema(description = "매출일자")
    private String salesDate;

    @Schema(description = "영업부서명")
    private String deptNme;

    @Schema(description = "영업사원")
    private String salesPerson;

    @Schema(description = "매출타입")
    private String salesType;

    @Schema(description = "인보이스타입")
    private String invoiceType;

    @Schema(description = "부가세코드")
    private String vatCode;

    @Schema(description = "화폐")
    private String curr;

    @Schema(description = "세금계산서구분")
    private String taxDemand;

    @Schema(description = "공급가(원화)")
    private Long revenueAmt;

    @Schema(description = "부가세(원화)")
    private Long vatAmt;

    @Schema(description = "매출내역")
    private String matname;

    @Schema(description = "비고")
    private String dAttribute1;

    @Schema(description = "수출서류번호")
    private String attribute3;

    @Schema(description = "주문번호")
    private String ordNo;

    @Schema(description = "공급가(외화)")
    private Long revenueAmtFr;

    @Schema(description = "부가세(외화)")
    private Long vatAmtFr;
}

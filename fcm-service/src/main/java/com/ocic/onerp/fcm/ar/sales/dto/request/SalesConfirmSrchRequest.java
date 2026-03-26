/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmSrchRequest.java (fcm-service)
 * 설명        : 매출 확정 조회 요청 DTO
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출 확정 조회 요청")
public class SalesConfirmSrchRequest {

    // ==================== AS-IS 호환 파라미터 (실제 쿼리에서 사용) ====================
    
    @Schema(description = "법인코드 (AS-IS: AS_OFFICE_ID)", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
    private String asOfficeId;
    
    @Schema(description = "사업장 코드 (AS-IS: AS_ORG_ID)", example = "MHD")
    private String asOrgId;
    
    @Schema(description = "매출일자 시작 (AS-IS: AS_SALE_DATE_F)", example = "20260101", requiredMode = Schema.RequiredMode.REQUIRED)
    private String asSaleDateF;
    
    @Schema(description = "매출일자 종료 (AS-IS: AS_SALE_DATE_T)", example = "20260131", requiredMode = Schema.RequiredMode.REQUIRED)
    private String asSaleDateT;
    
    @Schema(description = "영업부서 (AS-IS: AS_SALE_DEPT)", example = "003821")
    private String asSaleDept;
    
    @Schema(description = "매출 타입 (AS-IS: AS_SALES_TYPE)", example = "Manual")
    private String asSalesType;
    
    @Schema(description = "거래처 코드 (AS-IS: AS_CUSTNO)", example = "0009505")
    private String asCustno;
    
    @Schema(description = "Invoice Type (AS-IS: AS_INVOICE_TYPE)", example = "Invoice")
    private String asInvoiceType;
    
    @Schema(description = "주문 유형 (AS-IS: AS_ORD_TYPE)", example = "1")
    private String asOrdType;
    
    @Schema(description = "주문번호 (AS-IS: AS_ORD_NO)", example = "ORD001")
    private String asOrdNo;
    
    @Schema(description = "계약번호 (AS-IS: AS_CONTRACT_NO)", example = "CNT001")
    private String asContractNo;
    
    @Schema(description = "적요 (AS-IS: AS_DESCRIPTION)", example = "매출")
    private String asDescription;
    
    @Schema(description = "영업사원 (AS-IS: AS_SALES_MAN)", example = "EMP001")
    private String asSalesMan;
    
    @Schema(description = "기준통화 (AS-IS: AS_G_CURR)", example = "KRW")
    private String asGCurr;
    
    @Schema(description = "기준통화 소수점 (AS-IS: AS_G_CURR_DECI)", example = "0")
    private Integer asGCurrDeci;
    
    @Schema(description = "기준통화 포맷 (AS-IS: AS_G_CURR_FORMAT)", example = "#,##0")
    private String asGCurrFormat;
}

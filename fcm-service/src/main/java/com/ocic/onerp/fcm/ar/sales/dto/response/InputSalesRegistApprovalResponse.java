/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistApprovalResponse.java (fcm-service)
 * 설명        : 입력매출 등록 전자결재 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.15 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 등록 전자결재 조회 응답")
public class InputSalesRegistApprovalResponse {

    @Schema(description = "순번")
    private Long seq;

    @Schema(description = "매출일자")
    private String salesDate;

    @Schema(description = "매출 마스터 ID")
    private Long slsMstId;

    @Schema(description = "부서")
    private String dept1;

    @Schema(description = "사용자명")
    private String username;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "오더번호")
    private String ordNo;

    @Schema(description = "거래처명")
    private String cust;

    @Schema(description = "수금예정일")
    private String dueDate;

    @Schema(description = "결제조건")
    private String paymentTerms;

    @Schema(description = "사업자등록번호")
    private String regtno;

    @Schema(description = "계정")
    private String account;

    @Schema(description = "부서명")
    private String dept;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "차변금액(외화)")
    private BigDecimal drAmtFr;

    @Schema(description = "대변금액(외화)")
    private BigDecimal crAmtFr;

    @Schema(description = "적요")
    private String bigo;

    @Schema(description = "세금코드")
    private String taxCode;

    @Schema(description = "환율")
    private BigDecimal rate;

    @Schema(description = "차변금액(원화)")
    private BigDecimal drAmtKr;

    @Schema(description = "대변금액(원화)")
    private BigDecimal crAmtKr;

    @Schema(description = "품목군코드")
    private String itemgrp2Cde;

    @Schema(description = "품목군명")
    private String itmgrp2Nme;
}

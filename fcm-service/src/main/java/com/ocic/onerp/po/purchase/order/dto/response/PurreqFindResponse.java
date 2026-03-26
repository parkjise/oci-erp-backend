/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurreqFindResponse.java
 * 설명        : 구매요청 검색 팝업 응답 DTO
 * 변경이력    :
 * - 2026.02.11 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매요청 검색 팝업 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매요청 검색 팝업 응답 DTO")
public class PurreqFindResponse {
    @Schema(description = "구매요청 헤더ID")
    private String purreqHId;

    @Schema(description = "회사ID")
    private String officeId;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "구매요청번호")
    private String reqNo;

    @Schema(description = "요청일자 (YYYYMMDD)")
    private String reqDate;

    @Schema(description = "비고 (요청명)")
    private String reqName;

    @Schema(description = "요청부서코드")
    private String reqDeptCode;

    @Schema(description = "요청부서명")
    private String reqDeptName;

    @Schema(description = "요청자코드")
    private String createdBy;

    @Schema(description = "요청자명")
    private String createdByName;

    @Schema(description = "구매요청 상세ID")
    private String purreqDId;

    @Schema(description = "순번")
    private Integer reqSeq;

    @Schema(description = "품목코드")
    private String matcode;

    @Schema(description = "품목명")
    private String matname;

    @Schema(description = "규격")
    private String spec;

    @Schema(description = "단위")
    private String matunit;

    @Schema(description = "재고구분 (INV/EXP)")
    private String matGb;

    @Schema(description = "요청수량")
    private BigDecimal reqQty;

    @Schema(description = "구매요청잔량")
    private BigDecimal remainQty;

    @Schema(description = "납기일자 (YYYYMMDD)")
    private String inDate;

    @Schema(description = "구매담당자")
    private String purChrgId;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "예산부서코드")
    private String deptCode;

    @Schema(description = "예산부서명")
    private String deptName;

    @Schema(description = "공정코드")
    private String costCode;

    @Schema(description = "예산코드")
    private String projectCode;

    @Schema(description = "입고사업장")
    private String inOrgId;

    @Schema(description = "예상단가")
    private BigDecimal expPrice;

    @Schema(description = "예상금액")
    private BigDecimal expAmt;

    @Schema(description = "작업지시ID")
    private String woId;

    @Schema(description = "수선비항목")
    private String repairingType1;

    @Schema(description = "수선비내용")
    private String repairingType2;

    @Schema(description = "지출증빙")
    private String expEvidence;

    @Schema(description = "지출구분")
    private String expType;

    @Schema(description = "첨부파일키")
    private String eatKey;

    @Schema(description = "구매요청 거래처")
    private String reqCustno;

    @Schema(description = "거래처 지정사유")
    private String custReason;
}

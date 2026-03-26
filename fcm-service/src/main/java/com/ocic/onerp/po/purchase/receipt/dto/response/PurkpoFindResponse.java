/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurkpoFindResponse.java
 * 설명        : 구매결의 검색 팝업 응답 DTO
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매결의 검색 팝업 응답 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매결의 검색 팝업 응답")
public class PurkpoFindResponse {

    @Schema(description = "구매결의 헤더 ID")
    private String purkpoHId;

    @Schema(description = "회사 ID")
    private String officeId;

    @Schema(description = "사업장 ID")
    private String orgId;

    @Schema(description = "PO번호 (구매결의번호)")
    private String kpoNo;

    @Schema(description = "오라클 PO번호")
    private String oracleKpoNo;

    @Schema(description = "RELEASE_NO")
    private String releaseNo;

    @Schema(description = "결의(선적)일자 (YYYYMMDD)")
    private String kpoDate;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "입고사업장")
    private String inOrgId;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    @Schema(description = "조달구분 (D:국내/I:해외)")
    private String diType;

    @Schema(description = "매칭옵션 (R: 일반, P: 선적연동)")
    private String matchOption;

    @Schema(description = "인도조건")
    private String deliveryTerms;

    @Schema(description = "구매요청 헤더 ID")
    private String purreqHId;

    @Schema(description = "헤더 비고")
    private String hRemark;

    @Schema(description = "PO명")
    private String kpoName;

    @Schema(description = "구매결의 상세 ID")
    private String purkpoDId;

    @Schema(description = "PO 순번")
    private Integer kpoSeq;

    @Schema(description = "품목코드")
    private String matcode;

    @Schema(description = "품목명")
    private String matname;

    @Schema(description = "입고창고")
    private String subinv;

    @Schema(description = "LOT 관리 여부 (Y/N)")
    private String lotGb;

    @Schema(description = "결의(선적) 수량")
    private BigDecimal qty;

    @Schema(description = "단가")
    private BigDecimal price;

    @Schema(description = "금액")
    private BigDecimal amount;

    @Schema(description = "세액")
    private BigDecimal taxAmt;

    @Schema(description = "세율")
    private BigDecimal taxRate;

    @Schema(description = "환산금액")
    private BigDecimal exchgAmt;

    @Schema(description = "재고구분 (INV/EXP)")
    private String matGb;

    @Schema(description = "단위")
    private String matunit;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "예산부서코드")
    private String deptCode;

    @Schema(description = "예산부서명")
    private String deptName;

    @Schema(description = "원가공정코드")
    private String costCode;

    @Schema(description = "원가공정명")
    private String costName;

    @Schema(description = "상세 비고")
    private String remark;

    @Schema(description = "BL 번호")
    private String blNo;

    @Schema(description = "Invoice 번호")
    private String invoiceNo;

    @Schema(description = "선적 헤더 ID")
    private String loadShipHId;

    @Schema(description = "송장 라인 ID")
    private String invoiceLineId;

    @Schema(description = "선적 번호")
    private String loadShipNo;

    @Schema(description = "선적 상세 ID")
    private String loadShipDId;

    @Schema(description = "선적수량")
    private BigDecimal blQty;

    @Schema(description = "결의(선적) 잔량")
    private BigDecimal remainQty;

    @Schema(description = "부모 구매결의 헤더 ID")
    private String pPurkpoHId;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsReceiptHeaderResponse.java
 * 설명        : 구매입고등록 헤더 응답 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매입고등록 헤더 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매입고등록 헤더 응답 DTO")
public class PurchsReceiptHeaderResponse {
    @Schema(description = "입고 헤더ID (PK)")
    private String inputSheetHId;

    @Schema(description = "회사ID")
    private String officeId;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "입고번호")
    private String inputNo;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "거래처명 (조회용)")
    private String custname;

    @Schema(description = "입고일자")
    private String inputDate;

    @Schema(description = "부서코드")
    private String deptCode;

    @Schema(description = "부서명 (조회용)")
    private String deptName;

    @Schema(description = "조달구분 (D:국내/I:해외)")
    private String diType;

    @Schema(description = "B/L 번호 (해외)")
    private String blNo;

    @Schema(description = "인보이스 번호 (해외)")
    private String invoiceNo;

    @Schema(description = "인도조건")
    private String deliveryTerms;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    @Schema(description = "구매결의 헤더ID (FK)")
    private String purkpoHId;

    @Schema(description = "선적 헤더ID (FK)")
    private String loadShipHId;

    @Schema(description = "전표 헤더ID")
    private String slpHeaderId;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "검수자")
    private String checkPerson;

    @Schema(description = "검수자명 (조회용)")
    private String checkPersonName;

    @Schema(description = "CC번호")
    private String ccNo;

    @Schema(description = "CC일자")
    private String ccDate;

    @Schema(description = "AP 인보이스 여부 (조회용)")
    private String apInvYn;

    @Schema(description = "선적번호 (조회용)")
    private String loadShipNo;

    @Schema(description = "원 구매결의ID (반품용, 조회용)")
    private String pPurkpoHId;

    @Schema(description = "PO번호 (조회용)")
    private String kpoNo;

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

    @Schema(description = "속성9")
    private String attribute9;

    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성자명 (조회용)")
    private String createdByName;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "단말기ID")
    private String terminalId;

    @Schema(description = "행상태 (C=생성, U=수정, D=삭제)")
    private String rowStatus;
}

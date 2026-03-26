/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderHeaderResponse.java
 * 설명        : 구매결의등록 헤더 응답 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매결의등록 헤더 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매결의등록 헤더 응답 DTO")
public class PurchsOrderHeaderResponse {
    @Schema(description = "구매결의 헤더ID (PK)")
    private String purkpoHId;

    @Schema(description = "회사ID")
    private String officeId;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "PO번호")
    private String kpoNo;

    @Schema(description = "구매요청 헤더ID (FK)")
    private String purreqHId;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "거래처명 (조회용)")
    private String custname;

    @Schema(description = "생성일자")
    private String kpoDate;

    @Schema(description = "납기일자")
    private String inDate;

    @Schema(description = "BPR 여부")
    private String bprYn;

    @Schema(description = "원 구매결의ID (반품용)")
    private String pPurkpoHId;

    @Schema(description = "결의부서코드")
    private String deptCode;

    @Schema(description = "결의부서명 (조회용)")
    private String deptName;

    @Schema(description = "매치옵션 (P/R/C)")
    private String matchOption;

    @Schema(description = "조달구분 (D:국내/I:해외)")
    private String diType;

    @Schema(description = "입고사업장")
    private String inOrgId;

    @Schema(description = "운송유형")
    private String cvyType;

    @Schema(description = "지급방법")
    private String payMethod;

    @Schema(description = "부가세유형")
    private String vatType;

    @Schema(description = "지급조건")
    private String payTerms;

    @Schema(description = "인도조건")
    private String deliveryTerms;

    @Schema(description = "전자결재약정여부")
    private String elecAgrYn;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    @Schema(description = "직송여부")
    private String dropShipYn;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "상태코드")
    private String status;

    @Schema(description = "첨부파일키")
    private String eatKey;

    @Schema(description = "전자결재문서ID")
    private String docId;

    @Schema(description = "구매요청거래처")
    private String reqCustno;

    @Schema(description = "거래처지정사유")
    private String custReason;

    @Schema(description = "종사업장")
    private String subOrgId;

    @Schema(description = "Release No.")
    private String releaseNo;

    @Schema(description = "구매결의명")
    private String kpoName;

    @Schema(description = "ETD 일자")
    private String etdDate;

    @Schema(description = "ETA 일자")
    private String etaDate;

    @Schema(description = "오라클 PO번호")
    private String oracleKpoNo;

    @Schema(description = "전자결재상태")
    private String cdStatus;

    @Schema(description = "상태명 (조회용)")
    private String statusName;

    @Schema(description = "선적여부 (조회용)")
    private String loadYn;

    @Schema(description = "입고여부 (조회용)")
    private String inputYn;

    @Schema(description = "다음결재자")
    private String nmSignNext;

    @Schema(description = "최종결재자")
    private String nmSignEnd;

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
    private String createdByNme;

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

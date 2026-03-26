/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestDetailResponse.java
 * 설명        : 구매요청등록 상세 응답 DTO
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매요청등록 상세 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매요청등록 상세 응답 DTO")
public class PurchsRequestDetailResponse {
    @Schema(description = "구매요청 상세 ID")
    private String purreqDId;

    @Schema(description = "구매요청 헤더 ID")
    private String purreqHId;

    @Schema(description = "순번")
    private Integer reqSeq;

    @Schema(description = "품목코드")
    private String matcode;

    @Schema(description = "품목명")
    private String matname;

    @Schema(description = "요청수량")
    private BigDecimal reqQty;

    @Schema(description = "재고수량")
    private BigDecimal onhandQty;

    @Schema(description = "용도")
    private String ussage;

    @Schema(description = "사업장 ID")
    private String orgId;

    @Schema(description = "입고예정일")
    private String inDate;

    @Schema(description = "품목구분")
    private String matGb;

    @Schema(description = "품목구분명")
    private String matGbName;

    @Schema(description = "품목구분(임시)")
    private String matGbTemp;

    @Schema(description = "단위")
    private String matunit;

    @Schema(description = "품목분류")
    private String matclass;

    @Schema(description = "예상품목명")
    private String expMatname;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "원가공정코드")
    private String costCode;

    @Schema(description = "원가공정명")
    private String costCodeName;

    @Schema(description = "취소여부")
    private String cancelYn;

    @Schema(description = "규격")
    private String spec;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "예상단가")
    private BigDecimal expPrice;

    @Schema(description = "예상금액")
    private BigDecimal expAmt;

    @Schema(description = "예산코드")
    private String projectCode;

    @Schema(description = "예산명")
    private String projectName;

    @Schema(description = "작업지시 ID")
    private String woId;

    @Schema(description = "정비유형1")
    private String repairingType1;

    @Schema(description = "정비유형2")
    private String repairingType2;

    @Schema(description = "구매담당자 ID")
    private String purChrgId;

    @Schema(description = "구매담당자명")
    private String purChrgName;

    @Schema(description = "구매결의 상세ID (FK)")
    private String purkpoDId;

    @Schema(description = "발주여부")
    private String purkpoYn;

    @Schema(description = "예산부서코드")
    private String deptCode;

    @Schema(description = "예산부서명")
    private String deptName;

    @Schema(description = "품목그룹")
    private String itemGroup;

    @Schema(description = "품목그룹명")
    private String itemGroupName;

    @Schema(description = "결재상태")
    private String status;

    @Schema(description = "증빙유형")
    private String expEvidence;

    @Schema(description = "비용유형")
    private String expType;

    @Schema(description = "품목별칭 ID")
    private String tAliasId;

    @Schema(description = "품목별칭명")
    private String aliasName;

    @Schema(description = "입고담당자 ID")
    private String inChrgId;

    @Schema(description = "입고담당자명")
    private String inChrgName;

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

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "단말기 ID")
    private String terminalId;

    @Schema(description = "행 상태 (C=생성, U=수정, D=삭제)")
    private String rowStatus;
}

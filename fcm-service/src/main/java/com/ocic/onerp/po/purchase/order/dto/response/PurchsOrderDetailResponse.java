/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderDetailResponse.java
 * 설명        : 구매결의등록 상세 응답 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매결의등록 상세 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매결의등록 상세 응답 DTO")
public class PurchsOrderDetailResponse {
    @Schema(description = "구매결의 상세ID (PK)")
    private String purkpoDId;

    @Schema(description = "구매결의 헤더ID (FK)")
    private String purkpoHId;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "순번")
    private Integer kpoSeq;

    @Schema(description = "품목코드")
    private String matcode;

    @Schema(description = "품목명 (조회용)")
    private String matname;

    @Schema(description = "수량")
    private BigDecimal qty;

    @Schema(description = "단가")
    private BigDecimal price;

    @Schema(description = "공급가액")
    private BigDecimal amount;

    @Schema(description = "부가세액")
    private BigDecimal taxAmt;

    @Schema(description = "부가세율")
    private BigDecimal taxRate;

    @Schema(description = "환산금액")
    private BigDecimal exchgAmt;

    @Schema(description = "재고구분 (INV/EXP)")
    private String matGb;

    @Schema(description = "재고구분 임시")
    private String matGbTemp;

    @Schema(description = "단위")
    private String matunit;

    @Schema(description = "품목분류 (조회용)")
    private String matclass;

    @Schema(description = "비용품목명")
    private String expMatname;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "계정명 (조회용)")
    private String accName;

    @Schema(description = "공정코드")
    private String costCode;

    @Schema(description = "공정명 (조회용)")
    private String costCodeName;

    @Schema(description = "예산코드")
    private String projectCode;

    @Schema(description = "예산명 (조회용)")
    private String projectName;

    @Schema(description = "규격")
    private String spec;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "취소여부")
    private String cancelYn;

    @Schema(description = "입고상세ID")
    private String inputSheetDId;

    @Schema(description = "선적상세ID")
    private String loadShipDId;

    @Schema(description = "매치수량")
    private BigDecimal matchQty;

    @Schema(description = "지급증빙 부서")
    private String mkDeptPayCertf;

    @Schema(description = "지급증빙 일자")
    private String mkDatePayCertf;

    @Schema(description = "지급증빙 시리즈")
    private String serPayCertf;

    @Schema(description = "지급증빙 순번")
    private String seqPayCertf;

    @Schema(description = "입고 허용오차")
    private BigDecimal rcvTolerance;

    @Schema(description = "발주순번ID")
    private String ordSeqId;

    @Schema(description = "구매요청 상세ID (FK)")
    private String purreqDId;

    @Schema(description = "요청수량 (조회용)")
    private BigDecimal reqQty;

    @Schema(description = "작업지시ID")
    private String woId;

    @Schema(description = "정비유형1")
    private String repairingType1;

    @Schema(description = "정비유형2")
    private String repairingType2;

    @Schema(description = "원단가")
    private BigDecimal orgPrice;

    @Schema(description = "구매계약 상세ID")
    private String purAgrDId;

    @Schema(description = "납기일자")
    private String inDate;

    @Schema(description = "지출증빙")
    private String expEvidence;

    @Schema(description = "지출구분")
    private String expType;

    @Schema(description = "품목그룹")
    private String itemGroup;

    @Schema(description = "품목그룹명 (조회용)")
    private String itemGroupName;

    @Schema(description = "예산부서코드")
    private String deptCode;

    @Schema(description = "예산부서명 (조회용)")
    private String deptName;

    @Schema(description = "전자결재상태 (조회용)")
    private String edim200tStatus;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "선적여부 (조회용)")
    private String loadYn;

    @Schema(description = "입고여부 (조회용)")
    private String inputYn;

    @Schema(description = "지급여부 (조회용)")
    private String payYn;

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

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "단말기ID")
    private String terminalId;

    @Schema(description = "행상태 (C=생성, U=수정, D=삭제)")
    private String rowStatus;
}

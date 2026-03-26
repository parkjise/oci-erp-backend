/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanDetailResponse.java
 * 설명        : 투자계획수립 상세 응답 DTO
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0 (d_tr_ba201e0_2.srd)
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 투자계획수립 상세 응답 DTO
 */
@Getter
@Setter
@Schema(description = "투자계획수립 상세 응답 DTO")
public class InvestPlanDetailResponse {

    @Schema(description = "투자계획 헤더 FK")
    private Long investId;

    @Schema(description = "작성일")
    private String dateH;

    @Schema(description = "작성번호")
    private String dateNum;

    @Schema(description = "상세순번")
    private String detailNum;

    @Schema(description = "은행코드")
    private String bankCode;

    @Schema(description = "은행명")
    private String bankName;

    @Schema(description = "위험등급")
    private String riskLevel;

    @Schema(description = "상품")
    private String product;

    @Schema(description = "제안금리")
    private BigDecimal proposeInterest;

    @Schema(description = "운용잔액")
    private BigDecimal operationAmt;

    @Schema(description = "운용비율")
    private BigDecimal operationRate;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "선택여부 (Y/N)")
    private String selected;

    @Schema(description = "결재확정여부")
    private String attribute10;

    @Schema(description = "만기일 (헤더 조인)")
    private String maturedDate;

    @Schema(description = "투자금액 (헤더 조인)")
    private BigDecimal amount;

    @Schema(description = "통화 (헤더 조인)")
    private String curr;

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

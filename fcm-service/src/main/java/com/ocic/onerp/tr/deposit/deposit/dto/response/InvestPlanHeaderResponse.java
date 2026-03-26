/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanHeaderResponse.java
 * 설명        : 투자계획수립 헤더 응답 DTO
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0 (d_tr_ba201e0_1.srd, d_tr_ba201e0_3.srd)
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 투자계획수립 헤더 응답 DTO
 */
@Getter
@Setter
@Schema(description = "투자계획수립 헤더 응답 DTO")
public class InvestPlanHeaderResponse {

    @Schema(description = "회사ID")
    private String officeId;

    @Schema(description = "투자계획 ID (PK)")
    private Long investId;

    @Schema(description = "작성일 (YYYYMMDD)")
    private String dateH;

    @Schema(description = "작성번호")
    private String dateNum;

    @Schema(description = "만기일 (YYYYMMDD)")
    private String maturedDate;

    @Schema(description = "투자금액")
    private BigDecimal amount;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "결재확정여부 (Y/N)")
    private String attribute10;

    @Schema(description = "전자결재문서ID")
    private Long docId;

    @Schema(description = "첨부파일키")
    private Long eatKey;

    @Schema(description = "결재상태코드")
    private String edimStatus;

    @Schema(description = "결재상태명")
    private String edimStatusName;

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

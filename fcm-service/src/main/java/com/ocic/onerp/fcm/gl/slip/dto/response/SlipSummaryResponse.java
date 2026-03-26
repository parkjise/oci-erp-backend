package com.ocic.onerp.fcm.gl.slip.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표 요약 조회 응답 DTO")
public class SlipSummaryResponse {

    /** 전기 */
    @Schema(description = "전기")
    private String exptnTgt;

    /** 전자결재 */
    @Schema(description = "전자결재")
    private String edimStatusName;

    /** 전표번호 */
    @Schema(description = "전표번호")
    private String glNumber;

    /** 적요 */
    @Schema(description = "적요")
    private String description;

    /** 대표거래처 */
    @Schema(description = "대표거래처")
    private String custName;

    /** 이체모듈 */
    @Schema(description = "이체모듈")
    private String slipTypeName;

    /** 이체원천 */
    @Schema(description = "이체원천")
    private String slipExptnSrcName;

    /** 금액 */
    @Schema(description = "금액")
    private BigDecimal sumTotAmt;

    /** 승인자 */
    @Schema(description = "승인자")
    private String ackPerName;

    /** 승인일 */
    @Schema(description = "승인일")
    private String ackDate;

    /** 라인수 */
    @Schema(description = "라인수")
    private String crDbCnt;

    /** 작성부서 */
    @Schema(description = "작성부서")
    private String makeDept;

    /** 작성부서명 */
    @Schema(description = "작성부서명")
    private String makeDeptName;

    /** 이체원천키명 */
    @Schema(description = "이체원천키명")
    private String sourceKeyName;

    /** 이체원천키 */
    @Schema(description = "이체원천키")
    private String sourceKey;

    /** 생성자 */
    @Schema(description = "생성자")
    private String createdByName;

    /** 생성일 */
    @Schema(description = "생성일")
    private String creationDate;

    /** 최종수정자 */
    @Schema(description = "최종수정자")
    private String lastUpdatedByName;

    /** 최종수정일 */
    @Schema(description = "최종수정일")
    private String lastUpdateDate;

    /** DATA 경로 */
    @Schema(description = "DATA 경로")
    private String programId;

    /** 전표ID */
    @Schema(description = "전표ID")
    private String slpHeaderId;

    /** 전기일자 */
    @Schema(description = "전기일자")
    private String reference2;

    /** Closed */
    @Schema(description = "Closed")
    private String attribute8;

    /** Reserve */
    @Schema(description = "Reserve")
    private String attribute10;


    /** 회계일자 */
    @Schema(description = "회계일자")
    private String bltDateAckSlp;
}

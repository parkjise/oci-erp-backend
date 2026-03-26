/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DepositSlipResponse.java
 * 설명        : 입금전표 입력 응답 DTO (CTR_DEPOSIT 기반)
 * AS-IS Ref   : PowerBuilder W_TR_BA203E0 (d_tr_ba203e0_1.srd, d_tr_ba203e0_2.srd)
 * 변경이력    :
 * - 2026.03.09 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.response;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 입금전표 입력 응답 DTO
 */
@Getter
@Setter
@Schema(description = "입금전표 입력 응답 DTO")
public class DepositSlipResponse {

    // === PK ===
    @Schema(description = "예금 ID (PK)")
    private Long depositId;

    @Schema(description = "회사ID")
    private String officeId;

    // === 출금 은행 정보 (readOnly) ===
    @Schema(description = "은행코드")
    private String bankCode;

    @Schema(description = "은행명")
    private String bankName;

    @Schema(description = "지점명")
    private String bankRgnName;

    @Schema(description = "계좌번호")
    private String accNbrCode;

    @Schema(description = "계좌명")
    private String accNbrName;

    @Schema(description = "상품구분")
    private String bkGubun;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "계정명 (computed)")
    private String accCodeName;

    @Schema(description = "입출구분")
    private String terms;

    // === 금액 (readOnly) ===
    @Schema(description = "원금")
    private BigDecimal originAmt;

    @Schema(description = "원금환산")
    private BigDecimal acctedOriginAmt;

    @Schema(description = "통화")
    private String currUnit;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    @Schema(description = "환율일")
    private String exchgDate;

    // === 일자 (readOnly) ===
    @Schema(description = "가입일")
    private String depositDate;

    @Schema(description = "인출일")
    private String withdrawalDate;

    @Schema(description = "일수")
    private Long days;

    @Schema(description = "적수")
    private BigDecimal mnumber;

    // === 수익 (readOnly) ===
    @Schema(description = "실현이자")
    private BigDecimal profitAmt;

    @Schema(description = "실현수익률")
    private BigDecimal calProfitRate;

    @Schema(description = "제시수익률(%)")
    private BigDecimal standardProfitRate;

    @Schema(description = "제시이자")
    private BigDecimal standardProfitAmt;

    @Schema(description = "완료여부")
    private String completeYn;

    // === 세금 (readOnly) ===
    @Schema(description = "법인세")
    private BigDecimal taxAmt;

    @Schema(description = "지방세")
    private BigDecimal localTaxAmt;

    // === 입금 은행 정보 (편집 가능) ===
    @Schema(description = "입금은행코드")
    private String bankCodeD;

    @Schema(description = "입금은행명")
    private String bankNameD;

    @Schema(description = "입금계좌번호")
    private String accNbrCodeD;

    @Schema(description = "입금계좌명")
    private String accNbrNameD;

    @Schema(description = "입금계정")
    private String accCodeD;

    @Schema(description = "입금계정명 (computed)")
    private String accCodeNameD;

    // === 전표 ===
    @Schema(description = "입금전표ID")
    @JsonProperty("dSlipId")
    private Long dSlipId;

    @Schema(description = "출금전표ID")
    @JsonProperty("wSlipId")
    private Long wSlipId;

    @Schema(description = "입금전표번호")
    private String attribute1;

    @Schema(description = "출금전표번호")
    private String attribute2;

    // === 첨부파일 ===
    @Schema(description = "첨부파일키")
    private Long eatKey;

    @Schema(description = "첨부파일 개수")
    private Integer fileCount;

    // === 감사 필드 ===
    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    // === 기타 속성 (숨김) ===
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

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "단말기ID")
    private String terminalId;
}

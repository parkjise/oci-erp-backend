/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidSettlementPopupResponse.java (fcm-service)
 * 설명        : 선급금정산 팝업 응답 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "선급금정산 팝업 응답/목록")
public class PrepaidSettlementPopupResponse {

    @Schema(description = "송장 번호")
    private String invoiceNo;

    @Schema(description = "정산 총 금액")
    private BigDecimal paidAmount;

    @Schema(description = "순번")
    private String seq;

    @Schema(description = "정산 총 금액 (환산)")
    private BigDecimal paidFrgnAmount;

    @Schema(description = "라인 미정산 잔액")
    private BigDecimal unappliedBaseAmt;

    @Schema(description = "라인 미정산 잔액 (외화)")
    private BigDecimal unappliedFrgnAmt;

    @Schema(description = "정산 가능액")
    private BigDecimal unappliedBaseAmtOrig;

    @Schema(description = "정산 가능액 (외화)")
    private BigDecimal unappliedFrgnAmtOrig;

    @Schema(description = "정산 후 잔액")
    private BigDecimal unappliedBaseAmtRem;

    @Schema(description = "정산 후 잔액 (외화)")
    private BigDecimal unappliedFrgnAmtRem;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "귀속 부서")
    private String mkDept;

    @Schema(description = "기 정산 금액")
    private BigDecimal appliedBaseAmt;

    @Schema(description = "부서 명")
    private String deptName;

    @Schema(description = "계정 코드")
    private String accCode;

    @Schema(description = "상위 계정 코드")
    private String accCodeH;

    @Schema(description = "기 정산 금액 (외화)")
    private BigDecimal appliedFrgnAmt;

    @Schema(description = "기본 금액")
    private BigDecimal baseAmt;

    @Schema(description = "환율 타입")
    private String exchangeRateType;

    @Schema(description = "환율")
    private BigDecimal exchangeRate;

    @Schema(description = "작성 일자")
    private String mkDate;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "사업장 ID")
    private String officeId;

    @Schema(description = "일련번호")
    private String ser;

    @Schema(description = "관리 항목 1 타입")
    private String accMgmtNbr1Type;

    @Schema(description = "관리 항목 1")
    private String accMgmtNbr1;

    @Schema(description = "관리 항목 2 타입")
    private String accMgmtNbr2Type;

    @Schema(description = "관리 항목 2")
    private String accMgmtNbr2;

    @Schema(description = "관리 항목 3 타입")
    private String accMgmtNbr3Type;

    @Schema(description = "관리 항목 3")
    private String accMgmtNbr3;

    @Schema(description = "지출 증빙")
    private String expEvd;

    @Schema(description = "송장 라인 ID")
    private String invoiceLineId;

    @Schema(description = "송장 ID")
    private String invoiceId;

    @Schema(description = "귀속 부서 (PSSN)")
    private String pssnDept;

    @Schema(description = "비고 (REM)")
    private String rem;

    @Schema(description = "구분 (DVS)")
    private String dvs;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "외화 금액")
    private BigDecimal frgnAmt;

    @Schema(description = "계정 명")
    private String accName;
}

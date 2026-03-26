/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseCanclPopupSearchRequest.java (fcm-service)
 * 설명        : 지출결의 취소 요청 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "지출결의 취소 요청 DTO")
public class ExpenseCanclPopupSearchRequest {

    @Schema(description = "원본 인보이스 ID")
    private String invoiceId;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "환율일자")
    private String exDate;

    @Schema(description = "환율유형")
    private String exType;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "부서코드")
    private String dept;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "언어")
    private String lang;
}

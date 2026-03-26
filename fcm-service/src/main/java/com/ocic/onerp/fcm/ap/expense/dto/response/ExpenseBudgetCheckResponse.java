/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetCheckResponse.java (fcm-service)
 * 설명        : 예산 가용 확인 응답 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@Builder
@ToString
@Schema(description = "예산 가용 확인 응답")
public class ExpenseBudgetCheckResponse {
    @Schema(description = "예산 통제 유형 (1: Warn, 2: Error)")
    private String bgCtrlType;

    @Schema(description = "예산 잔액")
    private BigDecimal rmAmt;

    @Schema(description = "예산 금액")
    private BigDecimal bgAmt;
}

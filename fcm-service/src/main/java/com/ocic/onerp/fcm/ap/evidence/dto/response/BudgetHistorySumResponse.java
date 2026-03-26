/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetHistorySumResponse.java (fcm-service)
 * 설명        : 예산 집행 실적 합계 응답 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BudgetHistorySumResponse {
  private BigDecimal budgetAmt;
  private BigDecimal encumAmt;
  private BigDecimal actualAmt;
}

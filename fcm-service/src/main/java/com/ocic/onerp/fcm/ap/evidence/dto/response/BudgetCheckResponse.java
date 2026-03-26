/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCheckResponse.java (fcm-service)
 * 설명        : 예산 체크 응답 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 예산 체크 응답 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BudgetCheckResponse {

  /** 결과 ('OK!', 'NOT OK!') */
  private String result;

  /** 에러 메시지 */
  private String errBuff;

  /** 통과 여부 ('Y', 'N') */
  private String pass;

  /** 예산 금액 */
  private BigDecimal budgetAmt;

  /** 실적 금액 */
  private BigDecimal actualAmt;

  /** 잔액 */
  private BigDecimal remainAmt;

}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRequest.java (fcm-service)
 * 설명        : 예산 통제 코드 조회 요청 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BudgetCodeRequest {
  private String officeId;
  private BigDecimal bgCodeId;
  private String bgYear;
  private String expenseYn;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetSummaryResponse.java (fcm-service)
 * 설명        : 예산 요약 정보 응답 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import java.math.BigDecimal;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BudgetSummaryResponse {
  private String officeId;
  private String bgCode;
  private String bgYear;
  private String bgDeptP;
  private String bgDeptC;
  private String bgAcctP;
  private String bgAcctC;
  private String bgProjP;
  private String bgProjC;
  private String expenseYn;
  private String investYn;
  private BigDecimal bgCodeId;
}

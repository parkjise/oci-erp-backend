/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetPeriodHierRequest.java (fcm-service)
 * 설명        : 예산 기간 계층 조회 요청 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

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
public class BudgetPeriodHierRequest {
  private String officeId;
  private String bgCtlName;
  private String bgYear;
  private String glDateMonth;
  private String expenseYn;
  private String investYn;
  private String bgPeriod;
}

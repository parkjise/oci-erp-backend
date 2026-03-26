/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetHistorySumRequest.java (fcm-service)
 * 설명        : 예산 집행 실적 합계 조회 요청 DTO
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
public class BudgetHistorySumRequest {
  private String officeId;
  private String bgCode;
  private String bgDept;
  private String bgAcct;
  private String bgProject;
  private String bgYear;
  private String bgPeriod;
  private String parentPeriodCode;
  private String forwardYn;
  private String dept;
  private String accCode;
  private String projCde;
  private String bgDeptP;
  private String bgAcctP;
  private String bgProjP;
}

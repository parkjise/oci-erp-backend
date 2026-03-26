/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeResponse.java (fcm-service)
 * 설명        : 예산 통제 코드 정보 응답 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BudgetCodeResponse {
  private BigDecimal bgCodeId;
  private String officeId;
  private String bgCode;
  private String bgDept;
  private String bgAcct;
  private String bgProject;
  private String bgYear;
  private String bgPeriod;
  private String bgControl;
  private String forwardYn;
  private String expenseYn;
  private String investYn;
  private String status;
}

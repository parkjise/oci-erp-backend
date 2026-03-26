/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetPeriodHierResponse.java (fcm-service)
 * 설명        : 예산 기간 계층 정보 응답 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BudgetPeriodHierResponse {
  private String officeId;
  private String bgCtlName;
  private String parentCode;
  private String parentName;
  private String childCode;
  private String childName;
}

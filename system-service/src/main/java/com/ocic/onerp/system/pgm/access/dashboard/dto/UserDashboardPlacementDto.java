/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserDashboardPlacementDto.java (system-service)
 * 설명        : USER_DASHBOARD_PLACEMENT 사용자 대시보드 배치 1건 DTO (영역별 위젯 1개)
 * 변경이력    :
 * - 2026.03.06 : 김민수 (최초작성)
 * - 2026.03.06 : 첨부 테이블 구조에 맞게 수정 (OFFICE_ID, EMP_CODE, REGION_ID, WIDGET_ID)
 */
package com.ocic.onerp.system.pgm.access.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDashboardPlacementDto {
  private String officeId;
  private String empCode;
  private String regionId;
  private String layoutId;
  private String widgetId;
  private String createdAt;
  private String updatedAt;
}

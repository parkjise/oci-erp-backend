/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserDashboardPlacementSaveRequest.java (system-service)
 * 설명        : 사용자 대시보드 배치 저장 요청 DTO (영역별 위젯 목록)
 * 변경이력    :
 * - 2026.03.06 : 김민수 (최초작성)
 * - 2026.03.06 : 첨부 테이블 구조에 맞게 수정 (REGION_ID, WIDGET_ID 목록)
 */
package com.ocic.onerp.system.pgm.access.dashboard.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDashboardPlacementSaveRequest {

  @Valid
  private String layoutId;
	
  @Valid
  private List<RegionWidgetItem> placements;

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  public static class RegionWidgetItem {
    @NotBlank
    private String regionId;
    @NotBlank
    private String layoutId;
    @NotBlank
    private String widgetId;
  }
}

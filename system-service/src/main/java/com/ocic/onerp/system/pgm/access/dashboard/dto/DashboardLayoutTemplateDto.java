/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DashboardLayoutTemplateDto.java (system-service)
 * 설명        : 대시보드 레이아웃 템플릿 DTO (영역 목록 + 영역별 허용 위젯)
 * 변경이력    :
 * - 2026.03.10 : 김민수 (최초작성)
 * - 2026.03.10 : pgm.dashboard → pgm.access.dashboard 통합
 */
package com.ocic.onerp.system.pgm.access.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardLayoutTemplateDto {
  private String layoutId;
  private String layoutName;
  private String description;
  private String useYn;
  private Integer sortOrder;
  private List<DashboardLayoutRegionDto> regions;
  /** 영역별 허용 위젯 (regionId -> widgetIds) */
  private Map<String, List<String>> regionAllowedWidgets;
}

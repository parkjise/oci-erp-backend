/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DashboardLayoutRegionDto.java (system-service)
 * 설명        : 대시보드 레이아웃 영역 1건 DTO
 * 변경이력    :
 * - 2026.03.10 : 김민수 (최초작성)
 * - 2026.03.10 : pgm.dashboard → pgm.access.dashboard 통합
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
public class DashboardLayoutRegionDto {
  private String regionId;
  private String layoutId;
  private String regionKey;
  private String regionName;
  private Integer gridColumn;
  private Integer gridRow;
  private Integer colSpan;
  private Integer rowSpan;
  private Integer sortOrder;
  /** 기본 위젯 ID (사용자 배치 없을 때 표시) */
  private String defaultWidgetId;
}

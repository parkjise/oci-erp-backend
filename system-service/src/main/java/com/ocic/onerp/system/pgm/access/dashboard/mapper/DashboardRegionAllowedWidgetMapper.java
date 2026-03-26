/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DashboardRegionAllowedWidgetMapper.java (system-service)
 * 설명        : DASHBOARD_REGION_ALLOWED_WIDGET MyBatis Mapper
 * 변경이력    :
 * - 2026.03.10 : 김민수 (최초작성)
 * - 2026.03.10 : pgm.dashboard → pgm.access.dashboard 통합
 */
package com.ocic.onerp.system.pgm.access.dashboard.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DashboardRegionAllowedWidgetMapper {

  /** regionId별 widgetId 목록 조회 (layoutId로 해당 레이아웃의 모든 region 조회 후 사용) */
  List<String> selectWidgetIdsByRegionId(@Param("regionId") String regionId);

  int deleteByLayoutId(@Param("layoutId") String layoutId);

  int insert(@Param("regionId") String regionId, @Param("widgetId") String widgetId);
}

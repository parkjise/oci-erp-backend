/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DashboardLayoutRegionMapper.java (system-service)
 * 설명        : DASHBOARD_LAYOUT_REGION MyBatis Mapper
 * 변경이력    :
 * - 2026.03.10 : 김민수 (최초작성)
 * - 2026.03.10 : pgm.dashboard → pgm.access.dashboard 통합
 */
package com.ocic.onerp.system.pgm.access.dashboard.mapper;

import com.ocic.onerp.system.pgm.access.dashboard.dto.DashboardLayoutRegionDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DashboardLayoutRegionMapper {

  List<DashboardLayoutRegionDto> selectByLayoutId(@Param("layoutId") String layoutId);

  int deleteByLayoutId(@Param("layoutId") String layoutId);

  int insert(DashboardLayoutRegionDto dto);
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DashboardLayoutService.java (system-service)
 * 설명        : 대시보드 레이아웃 템플릿 CRUD 서비스
 * 변경이력    :
 * - 2026.03.10 : 김민수 (최초작성)
 * - 2026.03.10 : pgm.dashboard → pgm.access.dashboard 통합
 */
package com.ocic.onerp.system.pgm.access.dashboard.service;

import com.ocic.onerp.system.pgm.access.dashboard.dto.DashboardLayoutRegionDto;
import com.ocic.onerp.system.pgm.access.dashboard.dto.DashboardLayoutTemplateDto;
import com.ocic.onerp.system.pgm.access.dashboard.mapper.DashboardLayoutMapper;
import com.ocic.onerp.system.pgm.access.dashboard.mapper.DashboardLayoutRegionMapper;
import com.ocic.onerp.system.pgm.access.dashboard.mapper.DashboardRegionAllowedWidgetMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class DashboardLayoutService {

  private final DashboardLayoutMapper layoutMapper;
  private final DashboardLayoutRegionMapper regionMapper;
  private final DashboardRegionAllowedWidgetMapper regionAllowedWidgetMapper;

  @Transactional(readOnly = true)
  public List<DashboardLayoutTemplateDto> getList() {
    List<DashboardLayoutTemplateDto> list = layoutMapper.selectList();
    for (DashboardLayoutTemplateDto dto : list) {
      fillRegionsAndAllowedWidgets(dto);
    }
    return list;
  }

  @Transactional(readOnly = true)
  public DashboardLayoutTemplateDto getById(String layoutId) {
    DashboardLayoutTemplateDto dto = layoutMapper.selectById(layoutId);
    if (dto != null) {
      fillRegionsAndAllowedWidgets(dto);
    }
    return dto;
  }

  private void fillRegionsAndAllowedWidgets(DashboardLayoutTemplateDto dto) {
    if (dto.getLayoutId() == null) return;
    List<DashboardLayoutRegionDto> regions = regionMapper.selectByLayoutId(dto.getLayoutId());
    dto.setRegions(regions != null ? regions : new ArrayList<>());

    Map<String, List<String>> allowed = new HashMap<>();
    for (DashboardLayoutRegionDto r : dto.getRegions()) {
      if (r.getRegionId() != null) {
        List<String> widgetIds = regionAllowedWidgetMapper.selectWidgetIdsByRegionId(r.getRegionId());
        allowed.put(r.getRegionId(), widgetIds != null ? widgetIds : new ArrayList<>());
      }
    }
    dto.setRegionAllowedWidgets(allowed);
  }

  @Transactional
  public DashboardLayoutTemplateDto create(DashboardLayoutTemplateDto dto) {
    layoutMapper.insert(dto);
    insertRegionsAndAllowedWidgets(dto);
    return getById(dto.getLayoutId());
  }

  @Transactional
  public DashboardLayoutTemplateDto update(String layoutId, DashboardLayoutTemplateDto dto) {
    dto.setLayoutId(layoutId);
    layoutMapper.update(dto);

    regionMapper.deleteByLayoutId(layoutId);
    regionAllowedWidgetMapper.deleteByLayoutId(layoutId);
    insertRegionsAndAllowedWidgets(dto);

    return getById(layoutId);
  }

  @Transactional
  public void delete(String layoutId) {
    regionAllowedWidgetMapper.deleteByLayoutId(layoutId);
    regionMapper.deleteByLayoutId(layoutId);
    layoutMapper.deleteById(layoutId);
  }

  private void insertRegionsAndAllowedWidgets(DashboardLayoutTemplateDto dto) {
    if (dto.getRegions() != null) {
      for (DashboardLayoutRegionDto r : dto.getRegions()) {
        r.setLayoutId(dto.getLayoutId());
        regionMapper.insert(r);
      }
    }
    if (dto.getRegionAllowedWidgets() != null) {
      for (Map.Entry<String, List<String>> e : dto.getRegionAllowedWidgets().entrySet()) {
        String regionId = e.getKey();
        List<String> widgetIds = e.getValue();
        if (widgetIds != null) {
          for (String widgetId : widgetIds) {
            regionAllowedWidgetMapper.insert(regionId, widgetId);
          }
        }
      }
    }
  }
}

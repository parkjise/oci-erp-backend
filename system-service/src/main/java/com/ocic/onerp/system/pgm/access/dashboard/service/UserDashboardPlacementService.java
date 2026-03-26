/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserDashboardPlacementService.java (system-service)
 * 설명        : 사용자 대시보드 배치 조회/저장 서비스 (USER_DASHBOARD_PLACEMENT)
 * 변경이력    :
 * - 2026.03.06 : 김민수 (최초작성)
 * - 2026.03.06 : 첨부 테이블 구조에 맞게 수정 (영역별 위젯 목록)
 */
package com.ocic.onerp.system.pgm.access.dashboard.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.system.pgm.access.dashboard.dto.UserDashboardPlacementDto;
import com.ocic.onerp.system.pgm.access.dashboard.dto.UserDashboardPlacementSaveRequest;
import com.ocic.onerp.system.pgm.access.dashboard.mapper.UserDashboardPlacementMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDashboardPlacementService {

  private final UserDashboardPlacementMapper placementMapper;
  private final SecurityContextUtils securityContextUtils;

  @Transactional(readOnly = true)
  public List<UserDashboardPlacementDto> getMyPlacement(String mainType) {
    String officeId = OnerpConstants.DEFAULT_OFFICE_ID;
    String empCode = securityContextUtils.getCurrentUserIdOrSystem();
    return placementMapper.selectByUser(officeId, empCode, mainType != null ? mainType : "");
  }

  @Transactional
  public void saveMyPlacement(UserDashboardPlacementSaveRequest request) {
    String officeId = OnerpConstants.DEFAULT_OFFICE_ID;
    String empCode = securityContextUtils.getCurrentUserIdOrSystem();
    String layoutId = request.getLayoutId();
    
    placementMapper.deleteByUser(officeId, empCode, layoutId);

    if (request.getPlacements() != null && !request.getPlacements().isEmpty()) {
      List<UserDashboardPlacementDto> rows = request.getPlacements().stream()
          .map(p -> UserDashboardPlacementDto.builder()
              .officeId(officeId)
              .empCode(empCode)
              .regionId(p.getRegionId())
              .widgetId(p.getWidgetId())
              .layoutId(p.getLayoutId())
              .build())
          .collect(Collectors.toList());
      for (UserDashboardPlacementDto row : rows) {
        placementMapper.insert(row);
      }
    }
  }
}

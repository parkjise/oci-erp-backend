/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserDashboardPlacementMapper.java (system-service)
 * 설명        : USER_DASHBOARD_PLACEMENT(MyBatis) Mapper
 * 변경이력    :
 * - 2026.03.06 : 김민수 (최초작성)
 * - 2026.03.06 : 첨부 테이블 구조에 맞게 수정 (EMP_CODE, REGION_ID, WIDGET_ID)
 */
package com.ocic.onerp.system.pgm.access.dashboard.mapper;

import com.ocic.onerp.system.pgm.access.dashboard.dto.UserDashboardPlacementDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserDashboardPlacementMapper {

  List<UserDashboardPlacementDto> selectByUser(
      @Param("officeId") String officeId,
      @Param("empCode") String empCode,
      @Param("layoutId") String layoutId
  );

  int deleteByUser(
      @Param("officeId") String officeId,
      @Param("empCode") String empCode,
      @Param("layoutId") String layoutId
  );

  int insert(UserDashboardPlacementDto dto);
}

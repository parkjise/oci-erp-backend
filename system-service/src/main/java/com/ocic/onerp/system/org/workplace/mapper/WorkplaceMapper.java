/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceMapper.java (system-service)
 * 설명        : 사업장 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplace.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.system.org.workplace.dto.WorkplaceDto;
import com.ocic.onerp.system.org.workplace.dto.request.WorkplaceSearchRequest;

@Mapper
public interface WorkplaceMapper {
  
  /**
   * 사업장 목록 조회
   * @param request 검색 조건
   * @return 사업장 목록
   */
  List<WorkplaceDto> selectWorkplaceList(WorkplaceSearchRequest request);
  
  /**
   * 사업장 등록
   * @param workplace 사업장 정보
   * @return 등록된 행 수
   */
  int insertWorkplace(WorkplaceDto workplace);
  
  /**
   * 사업장 수정
   * @param workplace 사업장 정보
   * @return 수정된 행 수
   */
  int updateWorkplace(WorkplaceDto workplace);
  
  /**
   * 사업장 삭제
   * @param officeId 회사코드
   * @param orgId 사업장코드
   * @return 삭제된 행 수
   */
  int deleteWorkplace(@Param("officeId") String officeId, @Param("orgId") String orgId);
}


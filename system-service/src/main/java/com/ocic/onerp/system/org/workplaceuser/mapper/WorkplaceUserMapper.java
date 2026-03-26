/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceUserMapper.java (system-service)
 * 설명        : 사업장사용자 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplaceuser.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.system.org.workplaceuser.dto.WorkplaceUserHeaderDto;
import com.ocic.onerp.system.org.workplaceuser.dto.WorkplaceUserDetailDto;
import com.ocic.onerp.system.org.workplaceuser.dto.request.WorkplaceUserHeaderSearchRequest;
import com.ocic.onerp.system.org.workplaceuser.dto.request.WorkplaceUserDetailSearchRequest;

@Mapper
public interface WorkplaceUserMapper {
  
  /**
   * 사업장사용자 헤더 목록 조회 (사용자 목록)
   * @param request 검색 조건
   * @return 사용자 목록
   */
  List<WorkplaceUserHeaderDto> selectWorkplaceUserHeaderList(WorkplaceUserHeaderSearchRequest request);
  
  /**
   * 사업장사용자 상세 목록 조회 (사용자별 사업장 목록)
   * @param request 검색 조건
   * @return 사업장사용자 상세 목록
   */
  List<WorkplaceUserDetailDto> selectWorkplaceUserDetailList(WorkplaceUserDetailSearchRequest request);
  
  /**
   * 사업장사용자 상세 등록
   * @param detail 상세 정보
   * @return 등록된 행 수
   */
  int insertWorkplaceUserDetail(@Param("detail") WorkplaceUserDetailDto detail);
  
  /**
   * 사업장사용자 상세 수정
   * @param detail 상세 정보
   * @return 수정된 행 수
   */
  int updateWorkplaceUserDetail(@Param("detail") WorkplaceUserDetailDto detail);
  
  /**
   * 사업장사용자 상세 삭제
   * @param officeId 회사코드
   * @param empyId 사원코드
   * @param orgId 사업장코드
   * @return 삭제된 행 수
   */
  int deleteWorkplaceUserDetail(@Param("officeId") String officeId, 
                                @Param("empyId") String empyId,
                                @Param("orgId") String orgId);
}


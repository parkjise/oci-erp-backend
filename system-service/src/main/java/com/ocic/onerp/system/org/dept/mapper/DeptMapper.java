/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptMapper.java (system-service)
 * 설명        : 부서 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.04 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.dept.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.system.org.dept.dto.DeptDto;
import com.ocic.onerp.system.org.dept.dto.DeptSearchRequest;

@Mapper
public interface DeptMapper {

  /**
   * 부서 목록 조회 (검색)
   */
  List<DeptDto> searchDeptList(DeptSearchRequest request);

  /**
   * 부서 트리 목록 조회
   */
  List<com.ocic.onerp.system.org.dept.dto.DeptTreeDto> selectDeptTreeList(DeptSearchRequest request);
}

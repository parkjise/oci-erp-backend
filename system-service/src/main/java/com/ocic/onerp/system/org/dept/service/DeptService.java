/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptService.java (system-service)
 * 설명        : 부서 관리 서비스
 * 변경이력    :
 * - 2025.12.04 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.dept.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.system.org.dept.dto.DeptDto;
import com.ocic.onerp.system.org.dept.dto.DeptSearchRequest;
import com.ocic.onerp.system.org.dept.mapper.DeptMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeptService {

  private final DeptMapper deptMapper;

  /**
   * 부서 목록 조회 (검색)
   */
  @Transactional(readOnly = true)
  public List<DeptDto> searchDeptList(DeptSearchRequest request) {
    return deptMapper.searchDeptList(request);
  }

  /**
   * 부서 트리 목록 조회
   */
  @Transactional(readOnly = true)
  public List<com.ocic.onerp.system.org.dept.dto.DeptTreeDto> selectDeptTreeList(DeptSearchRequest request) {
    return deptMapper.selectDeptTreeList(request);
  }
}

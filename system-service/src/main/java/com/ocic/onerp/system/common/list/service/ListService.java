/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ListService.java (system-service)
 * 설명        : 공통 목록 조회 서비스
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.list.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.system.common.list.dto.AcctCmetcRequest;
import com.ocic.onerp.system.common.list.dto.AcctCmetcNmeRequest;
import com.ocic.onerp.system.common.list.dto.AcctCmetcNmeSubRequest;
import com.ocic.onerp.system.common.list.dto.CommonListRequest;
import com.ocic.onerp.system.common.list.dto.DeptRequest;
import com.ocic.onerp.system.common.list.dto.EmployeeRequest;
import com.ocic.onerp.system.common.list.dto.ListResponse;
import com.ocic.onerp.system.common.list.dto.OnerpCodesRequest;
import com.ocic.onerp.system.common.list.dto.OnerpCodesResponse;
import com.ocic.onerp.system.common.list.dto.OrgRequest;
import com.ocic.onerp.system.common.list.mapper.ListMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ListService {

  private final ListMapper listMapper;

  /**
   * ONERP 코드 조회 (범용)
   * 
   * @param request 조회 조건
   * @return ONERP 코드 목록
   */
  public List<OnerpCodesResponse> selectOnERPCodesData(OnerpCodesRequest request) {
    return listMapper.selectOnERPCodesData(request);
  }

  // ========== 회계 관련 ==========

  /**
   * 회계 기타코드 조회
   * 
   * @param request 조회 조건
   * @return 기타코드 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectAcctCmetcList(AcctCmetcRequest request) {
    return listMapper.selectAcctCmetcList(request);
  }

  /**
   * 회계 기타코드명 조회
   * 
   * @param request 조회 조건
   * @return 기타코드명 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectAcctCmetcNmeList(AcctCmetcNmeRequest request) {
    return listMapper.selectAcctCmetcNmeList(request);
  }

  /**
   * 회계 기타코드명 하위 조회
   * 
   * @param request 조회 조건
   * @return 기타코드명 하위 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectAcctCmetcNmeSubList(AcctCmetcNmeSubRequest request) {
    return listMapper.selectAcctCmetcNmeSubList(request);
  }

  // ========== 조직/부서 관련 ==========

  /**
   * 전체 조직 목록 조회
   * 
   * @param request 조회 조건
   * @return 조직 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectAllOrgIdList(OrgRequest request) {
    return listMapper.selectAllOrgIdList(request);
  }

  /**
   * 조직 ID 조회
   * 
   * @param request 조회 조건
   * @return 조직 ID 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectOrgIdList(OrgRequest request) {
    return listMapper.selectOrgIdList(request);
  }

  /**
   * 입고 사업장 조회
   * 
   * @param request 조회 조건
   * @return 입고 사업장 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectInOrgList(OrgRequest request) {
    return listMapper.selectInOrgList(request);
  }

  /**
   * 부서 코드 조회
   * 
   * @param request 조회 조건
   * @return 부서 코드 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectCmdeptcdList(DeptRequest request) {
    return listMapper.selectCmdeptcdList(request);
  }

  /**
   * 부서 코드(회계) 조회
   * 
   * @param request 조회 조건
   * @return 부서 코드 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectCmdeptcdAcctList(DeptRequest request) {
    return listMapper.selectCmdeptcdAcctList(request);
  }

  /**
   * 전체 부서 코드 조회
   * 
   * @param request 조회 조건
   * @return 부서 코드 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectCmdeptcdAllList(CommonListRequest request) {
    return listMapper.selectCmdeptcdAllList(request);
  }

  // ========== 영업 관련 ==========

  /**
   * 영업 부서 조회
   * 
   * @param request 조회 조건
   * @return 영업 부서 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectSalesDeptList(DeptRequest request) {
    return listMapper.selectSalesDeptList(request);
  }

  /**
   * 영업 부서2 조회
   * 
   * @param request 조회 조건
   * @return 영업 부서 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectSalesDept2List(DeptRequest request) {
    return listMapper.selectSalesDept2List(request);
  }

  /**
   * 영업 사원 조회
   * 
   * @param request 조회 조건
   * @return 영업 사원 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectSalesManList(DeptRequest request) {
    return listMapper.selectSalesManList(request);
  }

  /**
   * 영업 담당자 조회
   * 
   * @param request 조회 조건
   * @return 영업 담당자 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectSalesrepsList(DeptRequest request) {
    return listMapper.selectSalesrepsList(request);
  }

  /**
   * 영업 담당자(AR) 조회
   * 
   * @param request 조회 조건
   * @return 영업 담당자 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectSalesrepsArList(DeptRequest request) {
    return listMapper.selectSalesrepsArList(request);
  }

  /**
   * 영업 구분 조회
   * 
   * @param request 조회 조건
   * @return 영업 구분 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectSalesDivList(DeptRequest request) {
    return listMapper.selectSalesDivList(request);
  }

  // ========== 직원 관련 ==========

  /**
   * 직원 조회
   * 
   * @param request 조회 조건
   * @return 직원 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectEmpList(EmployeeRequest request) {
    return listMapper.selectEmpList(request);
  }

  /**
   * 부서 조직 직원 조회
   * 
   * @param request 조회 조건
   * @return 부서 조직 직원 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectDeptOrgEmployeeList(EmployeeRequest request) {
    return listMapper.selectDeptOrgEmployeeList(request);
  }

  // ========== 기타 ==========

  /**
   * 사무실 조회
   * 
   * @param request 조회 조건
   * @return 사무실 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectOfficeList(CommonListRequest request) {
    return listMapper.selectOfficeList(request);
  }

  /**
   * SCM 부서 조회
   * 
   * @param request 조회 조건
   * @return SCM 부서 목록
   */
  @Transactional(readOnly = true)
  public List<ListResponse> selectScmDeptList(OrgRequest request) {
    return listMapper.selectScmDeptList(request);
  }
}

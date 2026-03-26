/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ListMapper.java (system-service)
 * 설명        : 공통 목록 조회 Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.list.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.system.common.list.dto.AcctCmetcRequest;
import com.ocic.onerp.system.common.list.dto.AcctCmetcNmeRequest;
import com.ocic.onerp.system.common.list.dto.AcctCmetcNmeSubRequest;
import com.ocic.onerp.system.common.list.dto.CommonListRequest;
import com.ocic.onerp.system.common.list.dto.DeptRequest;
import com.ocic.onerp.system.common.list.dto.EmployeeRequest;
import com.ocic.onerp.system.common.list.dto.ListResponse;
import com.ocic.onerp.system.common.list.dto.OrgRequest;

import com.ocic.onerp.system.common.list.dto.OnerpCodesRequest;
import com.ocic.onerp.system.common.list.dto.OnerpCodesResponse;

@Mapper
public interface ListMapper {

  /**
   * ONERP 코드 조회 (범용)
   */
  List<OnerpCodesResponse> selectOnERPCodesData(OnerpCodesRequest request);

  // ========== 회계 관련 ==========

  /**
   * 회계 기타코드 조회
   * 
   * @param request 조회 조건
   * @return 기타코드 목록
   */
  List<ListResponse> selectAcctCmetcList(AcctCmetcRequest request);

  /**
   * 회계 기타코드명 조회
   * 
   * @param request 조회 조건
   * @return 기타코드명 목록
   */
  List<ListResponse> selectAcctCmetcNmeList(AcctCmetcNmeRequest request);

  /**
   * 회계 기타코드명 하위 조회
   * 
   * @param request 조회 조건
   * @return 기타코드명 하위 목록
   */
  List<ListResponse> selectAcctCmetcNmeSubList(AcctCmetcNmeSubRequest request);

  // ========== 조직/부서 관련 ==========

  /**
   * 전체 조직 목록 조회
   * 
   * @param request 조회 조건
   * @return 조직 목록
   */
  List<ListResponse> selectAllOrgIdList(OrgRequest request);

  /**
   * 조직 ID 조회
   * 
   * @param request 조회 조건
   * @return 조직 ID 목록
   */
  List<ListResponse> selectOrgIdList(OrgRequest request);

  /**
   * 입고 사업장 조회
   * 
   * @param request 조회 조건
   * @return 입고 사업장 목록
   */
  List<ListResponse> selectInOrgList(OrgRequest request);

  /**
   * 부서 코드 조회
   * 
   * @param request 조회 조건
   * @return 부서 코드 목록
   */
  List<ListResponse> selectCmdeptcdList(DeptRequest request);

  /**
   * 부서 코드(회계) 조회
   * 
   * @param request 조회 조건
   * @return 부서 코드 목록
   */
  List<ListResponse> selectCmdeptcdAcctList(DeptRequest request);

  /**
   * 전체 부서 코드 조회
   * 
   * @param request 조회 조건
   * @return 부서 코드 목록
   */
  List<ListResponse> selectCmdeptcdAllList(CommonListRequest request);

  // ========== 영업 관련 ==========

  /**
   * 영업 부서 조회
   * 
   * @param request 조회 조건
   * @return 영업 부서 목록
   */
  List<ListResponse> selectSalesDeptList(DeptRequest request);

  /**
   * 영업 부서2 조회
   * 
   * @param request 조회 조건
   * @return 영업 부서 목록
   */
  List<ListResponse> selectSalesDept2List(DeptRequest request);

  /**
   * 영업 사원 조회
   * 
   * @param request 조회 조건
   * @return 영업 사원 목록
   */
  List<ListResponse> selectSalesManList(DeptRequest request);

  /**
   * 영업 담당자 조회
   * 
   * @param request 조회 조건
   * @return 영업 담당자 목록
   */
  List<ListResponse> selectSalesrepsList(DeptRequest request);

  /**
   * 영업 담당자(AR) 조회
   * 
   * @param request 조회 조건
   * @return 영업 담당자 목록
   */
  List<ListResponse> selectSalesrepsArList(DeptRequest request);

  /**
   * 영업 구분 조회
   * 
   * @param request 조회 조건
   * @return 영업 구분 목록
   */
  List<ListResponse> selectSalesDivList(DeptRequest request);

  // ========== 직원 관련 ==========

  /**
   * 직원 조회
   * 
   * @param request 조회 조건
   * @return 직원 목록
   */
  List<ListResponse> selectEmpList(EmployeeRequest request);

  /**
   * 부서 조직 직원 조회
   * 
   * @param request 조회 조건
   * @return 부서 조직 직원 목록
   */
  List<ListResponse> selectDeptOrgEmployeeList(EmployeeRequest request);

  // ========== 기타 ==========

  /**
   * 사무실 조회
   * 
   * @param request 조회 조건
   * @return 사무실 목록
   */
  List<ListResponse> selectOfficeList(CommonListRequest request);

  /**
   * SCM 부서 조회
   * 
   * @param request 조회 조건
   * @return SCM 부서 목록
   */
  List<ListResponse> selectScmDeptList(OrgRequest request);
}

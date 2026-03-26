/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ListController.java (system-service)
 * 설명        : 공통 목록 조회 API 컨트롤러
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.list.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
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
import com.ocic.onerp.system.common.list.service.ListService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "공통 목록 조회 API", description = "공통 목록 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/common/list")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ListController {

  private final ListService listService;

  /**
   * ONERP 코드 조회 (범용)
   */
  @Operation(summary = "ONERP 코드 조회 (범용)", description = "ONERP 코드 목록을 범용적으로 조회합니다.")
  @PostMapping("/onerp-codes")
  public ResponseEntity<ApiResponse<List<OnerpCodesResponse>>> selectOnERPCodesData(
      @Valid @RequestBody OnerpCodesRequest request) {
    List<OnerpCodesResponse> result = listService.selectOnERPCodesData(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  // ========== 회계 관련 ==========

  /**
   * 회계 기타코드 조회
   */
  @Operation(summary = "회계 기타코드 조회", description = "회계 기타코드 목록을 조회합니다.")
  @GetMapping("/account/etc-code")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectAcctCmetcList(
      @Valid @ModelAttribute AcctCmetcRequest request) {
    List<ListResponse> result = listService.selectAcctCmetcList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계 기타코드명 조회
   */
  @Operation(summary = "회계 기타코드명 조회", description = "회계 기타코드명 목록을 조회합니다.")
  @GetMapping("/account/etc-code-name")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectAcctCmetcNmeList(
      @Valid @ModelAttribute AcctCmetcNmeRequest request) {
    List<ListResponse> result = listService.selectAcctCmetcNmeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계 기타코드명 하위 조회
   */
  @Operation(summary = "회계 기타코드명 하위 조회", description = "회계 기타코드명 하위 목록을 조회합니다.")
  @GetMapping("/account/etc-code-name-sub")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectAcctCmetcNmeSubList(
      @Valid @ModelAttribute AcctCmetcNmeSubRequest request) {
    List<ListResponse> result = listService.selectAcctCmetcNmeSubList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  // ========== 조직/부서 관련 ==========

  /**
   * 전체 조직 목록 조회
   */
  @Operation(summary = "전체 조직 목록 조회", description = "전체 조직 목록을 조회합니다.")
  @GetMapping("/org/all")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectAllOrgIdList(
      @Valid @ModelAttribute OrgRequest request) {
    List<ListResponse> result = listService.selectAllOrgIdList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 조직 ID 조회
   */
  @Operation(summary = "조직 ID 조회", description = "조직 ID 목록을 조회합니다.")
  @GetMapping("/org")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectOrgIdList(
      @Valid @ModelAttribute OrgRequest request) {
    List<ListResponse> result = listService.selectOrgIdList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 입고 사업장 조회
   */
  @Operation(summary = "입고 사업장 조회", description = "입고 사업장 목록을 조회합니다.")
  @GetMapping("/org/inbound")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectInOrgList(
      @Valid @ModelAttribute OrgRequest request) {
    List<ListResponse> result = listService.selectInOrgList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 부서 코드 조회
   */
  @Operation(summary = "부서 코드 조회", description = "부서 코드 목록을 조회합니다.")
  @GetMapping("/dept")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmdeptcdList(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectCmdeptcdList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 부서 코드(회계) 조회
   */
  @Operation(summary = "부서 코드(회계) 조회", description = "부서 코드(회계) 목록을 조회합니다.")
  @GetMapping("/dept/account")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmdeptcdAcctList(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectCmdeptcdAcctList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전체 부서 코드 조회
   */
  @Operation(summary = "전체 부서 코드 조회", description = "전체 부서 코드 목록을 조회합니다.")
  @GetMapping("/dept/all")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectCmdeptcdAllList(
      @Valid @ModelAttribute CommonListRequest request) {
    List<ListResponse> result = listService.selectCmdeptcdAllList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  // ========== 영업 관련 ==========

  /**
   * 영업 부서 조회
   */
  @Operation(summary = "영업 부서 조회", description = "영업 부서 목록을 조회합니다.")
  @GetMapping("/sales/dept")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectSalesDeptList(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectSalesDeptList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 영업 부서2 조회
   */
  @Operation(summary = "영업 부서2 조회", description = "영업 부서2 목록을 조회합니다.")
  @GetMapping("/sales/dept2")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectSalesDept2List(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectSalesDept2List(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 영업 사원 조회
   */
  @Operation(summary = "영업 사원 조회", description = "영업 사원 목록을 조회합니다.")
  @GetMapping("/sales/man")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectSalesManList(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectSalesManList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 영업 담당자 조회
   */
  @Operation(summary = "영업 담당자 조회", description = "영업 담당자 목록을 조회합니다.")
  @GetMapping("/sales/reps")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectSalesrepsList(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectSalesrepsList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 영업 담당자(AR) 조회
   */
  @Operation(summary = "영업 담당자(AR) 조회", description = "영업 담당자(AR) 목록을 조회합니다.")
  @GetMapping("/sales/reps-ar")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectSalesrepsArList(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectSalesrepsArList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 영업 구분 조회
   */
  @Operation(summary = "영업 구분 조회", description = "영업 구분 목록을 조회합니다.")
  @GetMapping("/sales/division")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectSalesDivList(
      @Valid @ModelAttribute DeptRequest request) {
    List<ListResponse> result = listService.selectSalesDivList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  // ========== 직원 관련 ==========

  /**
   * 직원 조회
   */
  @Operation(summary = "직원 조회", description = "직원 목록을 조회합니다.")
  @GetMapping("/employee")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectEmpList(
      @Valid @ModelAttribute EmployeeRequest request) {
    List<ListResponse> result = listService.selectEmpList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 부서 조직 직원 조회
   */
  @Operation(summary = "부서 조직 직원 조회", description = "부서 조직 직원 목록을 조회합니다.")
  @GetMapping("/employee/dept-org")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectDeptOrgEmployeeList(
      @Valid @ModelAttribute EmployeeRequest request) {
    List<ListResponse> result = listService.selectDeptOrgEmployeeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  // ========== 기타 ==========

  /**
   * 사무실 조회
   */
  @Operation(summary = "사무실 조회", description = "사무실 목록을 조회합니다.")
  @GetMapping("/office")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectOfficeList(
      @Valid @ModelAttribute CommonListRequest request) {
    List<ListResponse> result = listService.selectOfficeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * SCM 부서 조회
   */
  @Operation(summary = "SCM 부서 조회", description = "SCM 부서 목록을 조회합니다.")
  @GetMapping("/scm/dept")
  public ResponseEntity<ApiResponse<List<ListResponse>>> selectScmDeptList(
      @Valid @ModelAttribute OrgRequest request) {
    List<ListResponse> result = listService.selectScmDeptList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptController.java (system-service)
 * 설명        : 부서 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.12.04 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.dept.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.org.dept.dto.DeptDto;
import com.ocic.onerp.system.org.dept.dto.DeptSearchRequest;
import com.ocic.onerp.system.org.dept.service.DeptService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "부서 관리 API", description = "부서 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/org/dept")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class DeptController {

  private final DeptService deptService;

  /**
   * 부서 목록 조회 (검색)
   */
  @Operation(summary = "부서 목록 조회", description = "부서 목록을 검색합니다.")
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<List<DeptDto>>> searchDeptList(
      @Valid @RequestBody DeptSearchRequest request) {
    // officeId가 없으면 기본값 사용
    if (request.getOfficeId() == null || request.getOfficeId().isEmpty()) {
      request.setOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    List<DeptDto> deptList = deptService.searchDeptList(request);
    return ResponseEntity.ok(ApiResponse.success(deptList));
  }

  /**
   * 부서 트리 목록 조회
   */

  @Operation(summary = "부서 트리 목록 조회", description = "부서 트리 목록을 조회합니다.")
  @PostMapping("/tree")
  public ResponseEntity<ApiResponse<List<com.ocic.onerp.system.org.dept.dto.DeptTreeDto>>> selectDeptTreeList(
      @Valid @RequestBody DeptSearchRequest request) {
    if (request.getOfficeId() == null || request.getOfficeId().isEmpty()) {
      request.setOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    List<com.ocic.onerp.system.org.dept.dto.DeptTreeDto> treeList = deptService.selectDeptTreeList(request);
    return ResponseEntity.ok(ApiResponse.success(treeList));
  }
}

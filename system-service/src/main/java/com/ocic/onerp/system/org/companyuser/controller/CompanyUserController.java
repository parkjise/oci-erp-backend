/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyUserController.java (system-service)
 * 설명        : 회사사용자 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.companyuser.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.org.companyuser.dto.CompanyUserHeaderDto;
import com.ocic.onerp.system.org.companyuser.dto.CompanyUserDetailDto;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserHeaderSearchRequest;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserDetailSearchRequest;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserDetailSaveRequest;
import com.ocic.onerp.system.org.companyuser.service.CompanyUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "회사사용자 관리 API", description = "회사사용자 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/org/companyuser")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class CompanyUserController {

  private final CompanyUserService companyUserService;

  /**
   * 회사사용자 헤더 목록 조회 (사용자 목록)
   */
  @Operation(summary = "회사사용자 헤더 목록 조회", description = "회사에 속한 사용자 목록을 조회합니다.")
  @GetMapping("/headers")
  public ResponseEntity<ApiResponse<List<CompanyUserHeaderDto>>> getCompanyUserHeaderList(
      @Parameter(description = "회사코드", required = true) 
      @RequestParam(value = "officeId", required = true) String officeId,
      @Parameter(description = "타입 (1: 부서, 2: 성명, 3: 사번)", required = false) 
      @RequestParam(value = "type", required = false) String type,
      @Parameter(description = "검색어 (타입에 따라 부서명/성명/사번)", required = false) 
      @RequestParam(value = "name", required = false) String name,
      @Parameter(description = "사용여부 (Y: 사용, N: 미사용, %: 전체)", required = false) 
      @RequestParam(value = "useYn", required = false) String useYn) {
    CompanyUserHeaderSearchRequest request = CompanyUserHeaderSearchRequest.builder()
        .officeId(officeId)
        .type(type)
        .name(name)
        .useYn(useYn)
        .build();
    List<CompanyUserHeaderDto> headerList = companyUserService.selectCompanyUserHeaderList(request);
    return ResponseEntity.ok(ApiResponse.success(headerList));
  }

  /**
   * 회사사용자 상세 목록 조회 (사용자별 회사 목록)
   */
  @Operation(summary = "회사사용자 상세 목록 조회", description = "특정 사용자가 접근 가능한 회사 목록을 조회합니다.")
  @GetMapping("/details")
  public ResponseEntity<ApiResponse<List<CompanyUserDetailDto>>> getCompanyUserDetailList(
      @Parameter(description = "회사코드", required = true) 
      @RequestParam(value = "officeId", required = true) String officeId,
      @Parameter(description = "사용자코드", required = true) 
      @RequestParam(value = "empCode", required = true) String empCode) {
    CompanyUserDetailSearchRequest request = CompanyUserDetailSearchRequest.builder()
        .officeId(officeId)
        .empCode(empCode)
        .build();
    List<CompanyUserDetailDto> detailList = companyUserService.selectCompanyUserDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(detailList));
  }

  /**
   * 회사사용자 상세 저장 (등록/수정/삭제 배치 처리)
   */
  @Operation(summary = "회사사용자 상세 저장", description = "사용자별 회사 접근 권한을 등록, 수정, 삭제합니다. (배치 처리)")
  @PostMapping("/details")
  public ResponseEntity<ApiResponse<SaveResponse>> saveCompanyUserDetailList(
      @Valid @RequestBody CompanyUserDetailSaveRequest request) {
    SaveResponse response = companyUserService.saveCompanyUserDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }
}


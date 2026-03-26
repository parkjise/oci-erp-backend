/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyController.java (system-service)
 * 설명        : 법인(회사) 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.company.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.org.company.dto.CompanyDto;
import com.ocic.onerp.system.org.company.dto.request.CompanySearchRequest;
import com.ocic.onerp.system.org.company.dto.request.CompanySaveRequest;
import com.ocic.onerp.system.org.company.service.CompanyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "법인 관리 API", description = "법인(회사) 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/org/company")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class CompanyController {

  private final CompanyService companyService;

  /**
   * 법인 목록 조회
   */
  @Operation(summary = "법인 목록 조회", description = "법인 목록을 조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<CompanyDto>>> getCompanyList(
      @Parameter(description = "회사코드 (검색 조건)", required = false) 
      @RequestParam(value = "officeId", required = false) String officeId) {
    CompanySearchRequest request = CompanySearchRequest.builder()
        .officeId(officeId)
        .build();
    List<CompanyDto> companyList = companyService.selectCompanyList(request);
    return ResponseEntity.ok(ApiResponse.success(companyList));
  }

  /**
   * 법인 상세 조회
   */
  @Operation(summary = "법인 상세 조회", description = "특정 법인의 상세 정보를 조회합니다.")
  @GetMapping("/{officeId}")
  public ResponseEntity<ApiResponse<CompanyDto>> getCompanyById(
      @Parameter(in = ParameterIn.PATH, description = "회사코드", example = "OSE", required = true)
      @PathVariable("officeId") String officeId) {
    CompanyDto company = companyService.selectCompanyById(officeId);
    return ResponseEntity.ok(ApiResponse.success(company));
  }

  /**
   * 법인 저장 (등록/수정/삭제 배치 처리)
   */
  @Operation(summary = "법인 저장", description = "법인을 등록, 수정, 삭제합니다. (배치 처리)")
  @PostMapping
  public ResponseEntity<ApiResponse<SaveResponse>> saveCompanyList(
      @Valid @RequestBody CompanySaveRequest request) {
    SaveResponse response = companyService.saveCompanyList(request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }
}


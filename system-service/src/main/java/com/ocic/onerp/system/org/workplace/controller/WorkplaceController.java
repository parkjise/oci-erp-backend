/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceController.java (system-service)
 * 설명        : 사업장 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplace.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.org.workplace.dto.WorkplaceDto;
import com.ocic.onerp.system.org.workplace.dto.request.WorkplaceSearchRequest;
import com.ocic.onerp.system.org.workplace.dto.request.WorkplaceSaveRequest;
import com.ocic.onerp.system.org.workplace.service.WorkplaceService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "사업장 관리 API", description = "사업장 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/org/workplace")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class WorkplaceController {

  private final WorkplaceService workplaceService;

  /**
   * 사업장 목록 조회
   */
  @Operation(summary = "사업장 목록 조회", description = "사업장 목록을 조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<WorkplaceDto>>> getWorkplaceList(
      @Parameter(description = "회사코드 (검색 조건)", required = false) 
      @RequestParam(value = "officeId", required = false) String officeId) {
    WorkplaceSearchRequest request = WorkplaceSearchRequest.builder()
        .officeId(officeId)
        .build();
    List<WorkplaceDto> workplaceList = workplaceService.selectWorkplaceList(request);
    return ResponseEntity.ok(ApiResponse.success(workplaceList));
  }

  /**
   * 사업장 저장 (등록/수정/삭제 배치 처리)
   */
  @Operation(summary = "사업장 저장", description = "사업장을 등록, 수정, 삭제합니다. (배치 처리)")
  @PostMapping
  public ResponseEntity<ApiResponse<SaveResponse>> saveWorkplaceList(
      @Valid @RequestBody WorkplaceSaveRequest request) {
    SaveResponse response = workplaceService.saveWorkplaceList(request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }
}


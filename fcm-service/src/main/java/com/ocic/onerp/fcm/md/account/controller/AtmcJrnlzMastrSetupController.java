/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupController.java (fcm-service)
 * 설명        : 자동분개마스터셋업 API 컨트롤러
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AtmcJrnlzMastrSetupDetailListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AtmcJrnlzMastrSetupHderListResponse;
import com.ocic.onerp.fcm.md.account.service.AtmcJrnlzMastrSetupService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "자동분개마스터셋업 API", description = "자동분개마스터셋업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/account")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AtmcJrnlzMastrSetupController {

  private final AtmcJrnlzMastrSetupService atmcJrnlzMastrSetupService;

  /**
   * 자동분개마스터셋업 헤더 목록 조회
   */
  @Operation(summary = "자동분개마스터셋업 - 헤더 목록 조회", description = "자동분개마스터셋업 헤더 목록을 조회합니다.")
  @GetMapping("/auto-journalization/header/list")
  public ResponseEntity<ApiResponse<List<AtmcJrnlzMastrSetupHderListResponse>>> selectAtmcJrnlzMastrSetupHderList() {
    List<AtmcJrnlzMastrSetupHderListResponse> result = atmcJrnlzMastrSetupService.selectAtmcJrnlzMastrSetupHderList();
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 자동분개마스터셋업 상세 목록 조회
   */
  @Operation(summary = "자동분개마스터셋업 - 상세 목록 조회", description = "자동분개마스터셋업 상세 목록을 조회합니다.")
  @GetMapping("/auto-journalization/detail/list")
  public ResponseEntity<ApiResponse<List<AtmcJrnlzMastrSetupDetailListResponse>>> selectAtmcJrnlzMastrSetupDetailList(
      @Valid @ModelAttribute AtmcJrnlzMastrSetupSrchRequest request) {
    List<AtmcJrnlzMastrSetupDetailListResponse> result = atmcJrnlzMastrSetupService
        .selectAtmcJrnlzMastrSetupDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 자동분개마스터셋업 저장
   */
  @Operation(summary = "자동분개마스터셋업 - 저장", description = "자동분개마스터셋업 헤더와 상세를 저장합니다. (헤더와 상세를 일관성있게 호출해야합니다.)")
  @PostMapping("/auto-journalization/save")
  public ResponseEntity<ApiResponse<Void>> saveAtmcJrnlzMastrSetup(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AtmcJrnlzMastrSetupSaveRequest request) {
    atmcJrnlzMastrSetupService.saveAtmcJrnlzMastrSetup(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCodeRegistController.java (fcm-service)
 * 설명        : 계정코드 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
 * - 2026.01.21 : Refactoring (AcntCode -> AcctCodeRegist)
 */
package com.ocic.onerp.fcm.md.account.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AcctCodeRegistHighResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctCodeRegistListResponse;
import com.ocic.onerp.fcm.md.account.service.AcctCodeRegistService;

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

@Tag(name = "계정코드 등록 API", description = "계정코드 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/account")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AcctCodeRegistController {
  private final AcctCodeRegistService acctCodeRegistService;

  @Operation(summary = "계정코드 목록 조회", description = "검색 조건에 맞는 계정코드 목록을 조회합니다.")
  @GetMapping("/codes/list")
  public ResponseEntity<ApiResponse<List<AcctCodeRegistListResponse>>> selectAcctCodeRegistList(
      @Valid @ModelAttribute AcctCodeRegistSrchRequest request) {
    List<AcctCodeRegistListResponse> result = acctCodeRegistService.selectAcctCodeRegistList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  @Operation(summary = "상위 계정 정보 조회", description = "특정 계정의 속성 중 상위 계정 정보만을 조회합니다.")
  @GetMapping("/codes/high")
  public ResponseEntity<ApiResponse<AcctCodeRegistHighResponse>> selectAcctCodeRegistHigh(
      @Valid @ModelAttribute AcctCodeRegistSrchRequest request) {
    AcctCodeRegistHighResponse result = acctCodeRegistService.selectAcctCodeRegistHigh(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  @Operation(summary = "계정코드 저장", description = "계정코드를 저장(생성/수정/삭제)합니다.")
  @PostMapping("/codes/save")
  public ResponseEntity<ApiResponse<Void>> saveAcctCodeRegist(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctCodeRegistSaveRequest request) {
    acctCodeRegistService.saveAcctCodeRegist(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

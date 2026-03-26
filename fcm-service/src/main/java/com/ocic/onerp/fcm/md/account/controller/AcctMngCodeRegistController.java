/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeRegistController.java (fcm-service)
 * 설명        : 회계관리코드 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.account.dto.request.AcctMngCodeSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.AcctMngCodeSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeMgmtDivCodeListResponse;
import com.ocic.onerp.fcm.md.account.service.AcctMngCodeRegistService;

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

@Tag(name = "회계관리코드 등록 API", description = "회계관리코드 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/account")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AcctMngCodeRegistController {

  private final AcctMngCodeRegistService acctMngCodeRegistService;

  /**
   * 회계관리코드 등록 관리구분 목록 조회
   */
  @Operation(summary = "회계관리코드 등록 - 관리구분코드 목록 조회", description = "관리구분코드 목록을 조회합니다.")
  @GetMapping("/management-codes/divisions")
  public ResponseEntity<ApiResponse<List<AcctMngCodeMgmtDivCodeListResponse>>> selectMgmtDivCodeList(
      @Valid @ModelAttribute AcctMngCodeSrchRequest request) {
    List<AcctMngCodeMgmtDivCodeListResponse> result = acctMngCodeRegistService.selectMgmtDivCodeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계관리코드 등록 목록 조회
   */
  @Operation(summary = "회계관리코드 등록 - 목록 조회", description = "검색조건에 맞는 회계관리코드 목록을 조회합니다.")
  @GetMapping("/management-codes/list")
  public ResponseEntity<ApiResponse<List<AcctMngCodeListResponse>>> selectAcctMngCodeList(
      @Valid @ModelAttribute AcctMngCodeSrchRequest request) {
    List<AcctMngCodeListResponse> result = acctMngCodeRegistService.selectAcctMngCodeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계관리코드 등록 저장
   */
  @Operation(summary = "회계관리코드 등록 - 저장", description = "회계관리코드를 저장합니다.")
  @PostMapping("/management-codes/save")
  public ResponseEntity<ApiResponse<Void>> saveAcctMngCode(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctMngCodeSaveRequest request) {
    acctMngCodeRegistService.saveAcctMngCode(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

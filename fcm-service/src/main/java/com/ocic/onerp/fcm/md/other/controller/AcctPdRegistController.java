/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistController.java (fcm-service)
 * 설명        : 회계기간 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.AcctPdRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctPdRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistCopyNextYearResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistInitResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistListResponse;
import com.ocic.onerp.fcm.md.other.service.AcctPdRegistService;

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

@Tag(name = "회계기간 등록 API", description = "회계기간 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/other/accounting-periods")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AcctPdRegistController {

  private final AcctPdRegistService acctPdRegistService;

  /**
   * 회계기간 등록 초기화 정보 조회
   */
  @Operation(summary = "회계기간 등록 - 초기화 정보 조회", description = "회계기간 등록 초기화 정보를 조회합니다.")
  @GetMapping("/init")
  public ResponseEntity<ApiResponse<AcctPdRegistInitResponse>> selectAcctPdRegistInit(
      @Valid @ModelAttribute AcctPdRegistSrchRequest request) {
    AcctPdRegistInitResponse result = acctPdRegistService.selectAcctPdRegistInit(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계기간 등록 메인 목록 조회
   */
  @Operation(summary = "회계기간 등록 - 목록 조회", description = "검색조건에 맞는 회계기간 목록을 조회합니다.")
  @GetMapping("/list")
  public ResponseEntity<ApiResponse<List<AcctPdRegistListResponse>>> selectAcctPdRegistList(
      @Valid @ModelAttribute AcctPdRegistSrchRequest request) {
    List<AcctPdRegistListResponse> result = acctPdRegistService.selectAcctPdRegistList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계기간 등록 메인 저장
   */
  @Operation(summary = "회계기간 등록 - 저장", description = "회계기간을 저장합니다.")
  @PostMapping("/save")
  public ResponseEntity<ApiResponse<Void>> saveAcctPdRegist(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctPdRegistSaveRequest request) {
    acctPdRegistService.saveAcctPdRegist(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 회계기간 등록 다음연도로 복사
   */
  @Operation(summary = "회계기간 등록 - 다음연도로 복사", description = "회계기간을 다음연도로 복사합니다.")
  @PostMapping("/copy-next-year")
  public ResponseEntity<ApiResponse<AcctPdRegistCopyNextYearResponse>> cloneAcctPdRegistNextYear(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctPdRegistSrchRequest request) {
    AcctPdRegistCopyNextYearResponse result = acctPdRegistService.cloneAcctPdRegistNextYear(httpServletRequest,
        request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

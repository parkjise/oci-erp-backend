/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageController.java (fcm-service)
 * 설명        : 회계달력 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageCaldrSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageRestdeSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageCaldrIdResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageCaldrListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageRestdeListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageSolcDateResponse;
import com.ocic.onerp.fcm.md.other.service.AcctCaldrManageService;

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

@Tag(name = "회계달력 관리 API", description = "회계달력 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/other/acct-caldr-manage")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AcctCaldrManageController {

  private final AcctCaldrManageService acctCaldrManageService;

  /**
   * 회계달력 관리 달력 목록 조회
   */
  @Operation(summary = "회계달력 관리 달력 목록 조회", description = "검색조건에 맞는 회계달력 관리 달력 목록을 조회합니다.")
  @GetMapping("/select-acct-caldr-manage-caldr-list")
  public ResponseEntity<ApiResponse<List<AcctCaldrManageCaldrListResponse>>> selectAcctCaldrManageCaldrList(
      @Valid @ModelAttribute AcctCaldrManageSrchRequest request) {
    List<AcctCaldrManageCaldrListResponse> result = acctCaldrManageService.selectAcctCaldrManageCaldrList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계달력 관리 휴일 목록 조회
   */
  @Operation(summary = "회계달력 관리 휴일 목록 조회", description = "검색조건에 맞는 회계달력 관리 휴일 목록을 조회합니다.")
  @GetMapping("/select-acct-caldr-manage-restde-list")
  public ResponseEntity<ApiResponse<List<AcctCaldrManageRestdeListResponse>>> selectAcctCaldrManageRestdeList(
      @Valid @ModelAttribute AcctCaldrManageSrchRequest request) {
    List<AcctCaldrManageRestdeListResponse> result = acctCaldrManageService.selectAcctCaldrManageRestdeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계달력 관리 달력ID 조회
   */
  @Operation(summary = "회계달력 관리 달력ID 조회", description = "회계달력 관리 달력ID를 조회합니다.")
  @GetMapping("/select-acct-caldr-manage-caldr-id")
  public ResponseEntity<ApiResponse<AcctCaldrManageCaldrIdResponse>> selectAcctCaldrManageCaldrId(
      @Valid @ModelAttribute AcctCaldrManageSrchRequest request) {
    AcctCaldrManageCaldrIdResponse result = acctCaldrManageService.selectAcctCaldrManageCaldrId(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계달력 관리 음력일자 조회
   */
  @Operation(summary = "회계달력 관리 음력일자 조회", description = "회계달력 관리 음력일자를 조회합니다.")
  @GetMapping("/select-acct-caldr-manage-solc-date")
  public ResponseEntity<ApiResponse<AcctCaldrManageSolcDateResponse>> selectAcctCaldrManageSolcDate(
      @Valid @ModelAttribute AcctCaldrManageSrchRequest request) {
    AcctCaldrManageSolcDateResponse result = acctCaldrManageService.selectAcctCaldrManageSolcDate(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 회계달력 관리 달력 생성
   */
  @Operation(summary = "회계달력 관리 달력 생성", description = "회계달력 관리 달력을 생성합니다.")
  @PostMapping("/create-acct-caldr-manage-caldr")
  public ResponseEntity<ApiResponse<Void>> createAcctCaldrManageCaldr(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctCaldrManageSrchRequest request) {
    acctCaldrManageService.createAcctCaldrManageCaldr(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 회계달력 관리 전년도 휴일 복사
   */
  @Operation(summary = "회계달력 관리 전년도 휴일 복사", description = "회계달력 관리 전년도 휴일을 복사합니다.")
  @PostMapping("/copy-acct-caldr-manage-restde")
  public ResponseEntity<ApiResponse<Void>> copyAcctCaldrManageRestde(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctCaldrManageSrchRequest request) {
    acctCaldrManageService.copyAcctCaldrManageRestde(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 회계달력 관리 달력 저장
   */
  @Operation(summary = "회계달력 관리 달력 저장", description = "회계달력 관리 달력을 저장합니다.")
  @PostMapping("/save-acct-caldr-manage-caldr")
  public ResponseEntity<ApiResponse<Void>> saveAcctCaldrManageCaldr(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctCaldrManageCaldrSaveRequest request) {
    acctCaldrManageService.saveAcctCaldrManageCaldr(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 회계달력 관리 휴일 저장
   */
  @Operation(summary = "회계달력 관리 휴일 저장", description = "회계달력 관리 휴일을 저장합니다.")
  @PostMapping("/save-acct-caldr-manage-restde")
  public ResponseEntity<ApiResponse<Void>> saveAcctCaldrManageRestde(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody AcctCaldrManageRestdeSaveRequest request) {
    acctCaldrManageService.saveAcctCaldrManageRestde(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}


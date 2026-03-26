/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankAcctRegistController.java (fcm-service)
 * 설명        : 은행계좌 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 * - 2026.02.02 : BankAcnutRegist → BankAcctRegist 명칭 변경
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.BankAcctRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.BankAcctRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.BankAcctRegistListResponse;
import com.ocic.onerp.fcm.md.other.service.BankAcctRegistService;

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

@Tag(name = "은행계좌 등록 API", description = "은행계좌 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/other/bank-accounts")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class BankAcctRegistController {

  private final BankAcctRegistService bankAcctRegistService;

  /**
   * 은행계좌 등록 메인 목록 조회
   */
  @Operation(summary = "은행계좌 등록 - 목록 조회", description = "검색조건에 맞는 은행계좌 목록을 조회합니다.")
  @GetMapping("/list")
  public ResponseEntity<ApiResponse<List<BankAcctRegistListResponse>>> selectBankAcctRegistList(
      @Valid @ModelAttribute BankAcctRegistSrchRequest request) {
    List<BankAcctRegistListResponse> result = bankAcctRegistService.selectBankAcctRegistList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 은행계좌 등록 메인 저장
   */
  @Operation(summary = "은행계좌 등록 - 저장", description = "은행계좌를 저장합니다.")
  @PostMapping("/save")
  public ResponseEntity<ApiResponse<Void>> saveBankAcctRegist(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody BankAcctRegistSaveRequest request) {
    bankAcctRegistService.saveBankAcctRegist(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

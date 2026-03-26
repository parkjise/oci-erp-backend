/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanRegistController.java (fcm-service)
 * 설명        : 차입금 입력 API 컨트롤러
 * 변경이력    :
 * - 2026.03.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.contoller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanMasterResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSaveRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.service.LoanRegistService;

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

@Tag(name = "차입금 입력 API", description = "차입금 입력에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/borrowing/borrowing")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class LoanRegistController {

  private final LoanRegistService loanRegistService;

  /**
   * 차입금 입력 - 목록 조회
   */
  @Operation(summary = "차입금 입력 - 목록 조회", description = "차입금 입력 목록을 조회합니다.")
  @GetMapping("/loan-regist-header-list")
  public ResponseEntity<ApiResponse<List<CtrLoanMasterResponse>>> selectHeaderList(
      @Valid @ModelAttribute LoanRegistSearchRequest request) {
    List<CtrLoanMasterResponse> result =
        loanRegistService.selectHeaderList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 차입금 입력 - 헤더 저장
   */
  @Operation(summary = "차입금 입력 - 헤더 저장", description = "차입금 입력 헤더를 저장합니다.")
  @PostMapping("/save-loan-regist-header-list")
  public ResponseEntity<ApiResponse<Void>> saveHeaderList(
      @Valid @RequestBody LoanRegistSaveRequest request,
      HttpServletRequest httpServletRequest) {
    loanRegistService.saveHeaderList(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

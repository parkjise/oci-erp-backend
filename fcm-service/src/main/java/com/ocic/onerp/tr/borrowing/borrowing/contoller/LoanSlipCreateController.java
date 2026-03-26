/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanSlipCreateController.java (fcm-service)
 * 설명        : 차입금 전표 입력 API 컨트롤러
 * 변경이력    :
 * - 2026.03.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.contoller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanSlipCreateSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanSlipCreateSlipRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanSlipResponse;
import com.ocic.onerp.tr.borrowing.borrowing.service.LoanSlipCreateService;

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

@Tag(name = "차입금 전표 입력 API", description = "차입금 전표 입력에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/borrowing/borrowing")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class LoanSlipCreateController {

  private final LoanSlipCreateService loanSlipCreateService;

  /**
   * 차입금 전표 입력 - 목록 조회
   */
  @Operation(summary = "차입금 전표 입력 - 목록 조회", description = "차입금 전표 입력 목록을 조회합니다.")
  @GetMapping("/loan-slip-list")
  public ResponseEntity<ApiResponse<List<CtrLoanSlipResponse>>> selectSlipList(
      @Valid @ModelAttribute LoanSlipCreateSearchRequest request) {
    List<CtrLoanSlipResponse> result =
        loanSlipCreateService.selectSlipList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 차입금 전표 입력 - 전표생성/취소
   */
  @Operation(summary = "차입금 전표 입력 - 전표생성/취소", description = "차입금 전표 생성/취소합니다.")
  @PostMapping("/proceed-loan-slip-list")
  public ResponseEntity<ApiResponse<Void>> proceedSlip(
      @Valid @RequestBody LoanSlipCreateSlipRequest request,
      HttpServletRequest httpServletRequest) {
    loanSlipCreateService.proceedSlip(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

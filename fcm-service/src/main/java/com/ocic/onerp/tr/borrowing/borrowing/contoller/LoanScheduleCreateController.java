/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanScheduleCreateController.java (fcm-service)
 * 설명        : 차입금 상세일정 입력 API 컨트롤러
 * 변경이력    :
 * - 2026.03.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.contoller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateGenerateRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateSaveRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanScheduleResponse;
import com.ocic.onerp.tr.borrowing.borrowing.service.LoanScheduleCreateService;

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

@Tag(name = "차입금 상세일정 입력 API", description = "차입금 상세일정 입력에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/borrowing/borrowing")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class LoanScheduleCreateController {

  private final LoanScheduleCreateService loanScheduleCreateService;

  /**
   * 차입금 상세일정 입력 - 목록 조회
   */
  @Operation(summary = "차입금 상세일정 입력 - 목록 조회", description = "차입금 상세일정 입력 목록을 조회합니다.")
  @GetMapping("/loan-schedule-detail-list")
  public ResponseEntity<ApiResponse<List<CtrLoanScheduleResponse>>> selectDetailList(
      @Valid @ModelAttribute LoanScheduleCreateSearchRequest request) {
    List<CtrLoanScheduleResponse> result =
        loanScheduleCreateService.selectDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 차입금 상세일정 입력 - 저장
   */
  @Operation(summary = "차입금 상세일정 입력 - 저장", description = "차입금 상세일정을 저장합니다.")
  @PostMapping("/save-loan-schedule-detail-list")
  public ResponseEntity<ApiResponse<Void>> saveDetailList(
      @Valid @RequestBody LoanScheduleCreateSaveRequest request,
      HttpServletRequest httpServletRequest) {
    loanScheduleCreateService.saveDetailList(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 차입금 상세일정 입력 - 자동생성
   */
  @Operation(summary = "차입금 상세일정 입력 - 자동생성", description = "차입금 상세일정을 자동 생성합니다.")
  @PostMapping("/generate-loan-schedule-detail-list")
  public ResponseEntity<ApiResponse<Void>> generateDetailList(
      @Valid @RequestBody LoanScheduleCreateGenerateRequest request,
      HttpServletRequest httpServletRequest) {
    loanScheduleCreateService.generateSchedules(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceController.java (fcm-service)
 * 설명        : 법인카드 연동 API 컨트롤러
 * 변경이력    :
 * - 2026.02.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AccrdApproveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetCheckRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardHistorySaveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardHistorySrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardInterfaceSaveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardInterfaceSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetCheckResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.CorpCardInterfaceListResponse;
import com.ocic.onerp.fcm.ap.evidence.service.BudgetCheckService;
import com.ocic.onerp.fcm.ap.evidence.service.CorpCardInterfaceService;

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

@Tag(name = "법인카드 연동 API", description = "법인카드 연동에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/evidence")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class CorpCardInterfaceController {

  private final CorpCardInterfaceService corpCardInterfaceService;
  private final BudgetCheckService budgetCheckService;

  /**
   * 법인카드 연동 - 목록 조회
   */
  @Operation(summary = "법인카드 연동 - 목록 조회", description = "법인카드 연동 목록을 조회합니다.")
  @GetMapping("/corp-card-interface-list")
  public ResponseEntity<ApiResponse<List<CorpCardInterfaceListResponse>>> selectCorpCardInterfaceList(
      @Valid @ModelAttribute CorpCardInterfaceSrchRequest request) {
    List<CorpCardInterfaceListResponse> result =
        corpCardInterfaceService.selectCorpCardInterfaceList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 법인카드 연동 - 보관함 이동
   */
  @Operation(summary = "법인카드 연동 - 보관함 이동", description = "법인카드 연동 보관함을 이동시킵니다.")
  @PostMapping("/update-move-gu-corp-card-interface-list")
  public ResponseEntity<ApiResponse<Void>> updateMoveGu(
      @Valid @RequestBody CorpCardInterfaceSaveRequest request,
      HttpServletRequest httpServletRequest) {
    corpCardInterfaceService.updateMoveGu(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 법인카드 연동 - 헤더 저장
   */
  @Operation(summary = "법인카드 연동 - 헤더 저장", description = "법인카드 연동 헤더를 저장합니다.")
  @PostMapping("/save-header-corp-card-interface-list")
  public ResponseEntity<ApiResponse<Void>> saveHeader(
      @Valid @RequestBody CorpCardInterfaceSaveRequest request,
      HttpServletRequest httpServletRequest) {
    corpCardInterfaceService.saveHeader(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 법인카드 연동 - 영수증 사용 내역 목록 조회
   */
  @Operation(summary = "법인카드 연동 - 영수증 사용 내역 목록 조회", description = "법인카드 영수증 사용 내역 목록을 조회합니다.")
  @GetMapping("/corp-card-history-list")
  public ResponseEntity<ApiResponse<List<CorpCardInterfaceListResponse>>> selectCorpCardHistoryList(
      @Valid @ModelAttribute CorpCardHistorySrchRequest request) {
    List<CorpCardInterfaceListResponse> result =
        corpCardInterfaceService.selectCorpCardHistoryList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 법인카드 연동 - 영수증 사용 내역 저장
   */
  @Operation(summary = "법인카드 연동 - 내역 저장", description = "법인카드 연동 사용 내역을 저장합니다.")
  @PostMapping("/save-history-corp-card-interface-list")
  public ResponseEntity<ApiResponse<Void>> saveHistory(
      @Valid @RequestBody CorpCardHistorySaveRequest request,
      HttpServletRequest httpServletRequest) {
    corpCardInterfaceService.saveHistory(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 법인카드 연동 - 예산 체크
   */
  @Operation(summary = "법인카드 연동 - 예산 체크", description = "예산 체크합니다.")
  @GetMapping("/check-budget-amount")
  public ResponseEntity<ApiResponse<BudgetCheckResponse>> checkBudgetAmount(
      @Valid @ModelAttribute BudgetCheckRequest request) {
    BudgetCheckResponse result = budgetCheckService.checkBudgetAmount(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 법인카드 연동 - 결재상신 헤더 저장
   */
  @Operation(summary = "법인카드 연동 - 결재상신 헤더 저장", description = "법인카드 연동 결재상신 후 헤더를 저장합니다.")
  @PostMapping("/update-header-on-approve-corp-card-interface-list")
  public ResponseEntity<ApiResponse<Void>> updateHeaderOnApprove(
      @Valid @RequestBody CorpCardInterfaceSaveRequest request,
      HttpServletRequest httpServletRequest) {
    corpCardInterfaceService.updateHeaderOnApprove(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 법인카드 연동 - 지결생성
   */
  @Operation(summary = "법인카드 연동 - 지결생성", description = "법인카드 연동 지결생성합니다.")
  @PostMapping("/ap-inv-approve-corp-card-interface")
  public ResponseEntity<ApiResponse<Void>> apInvApprove(
      @Valid @RequestBody AccrdApproveRequest request,
      HttpServletRequest httpServletRequest) {
    corpCardInterfaceService.approve(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 법인카드 연동 - 지결취소
   */
  @Operation(summary = "법인카드 연동 - 지결취소", description = "법인카드 연동 지결취소합니다.")
  @PostMapping("/ap-inv-del-approve-corp-card-interface")
  public ResponseEntity<ApiResponse<Void>> apInvDelApprove(
      @Valid @RequestBody AccrdApproveRequest request) {
    corpCardInterfaceService.approveDel(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

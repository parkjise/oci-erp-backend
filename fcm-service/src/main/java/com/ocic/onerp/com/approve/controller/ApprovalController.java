/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalController.java (fcm-service)
 * 설명        : 결재 연동 공통 API (DOC_ID 반영, 승인 취소, 결재 완료 콜백)
 * 변경이력    :
 * - 2025.02.05 : 동적 쿼리 공통 처리용 추가
 * - 2026.02.24 : 결재 완료 후처리 콜백 API 추가 (/callback)
 */
package com.ocic.onerp.com.approve.controller;

import com.ocic.onerp.common.dto.integration.ApprovalCallbackRequest;
import com.ocic.onerp.common.dto.integration.ApprovalCancelRequest;
import com.ocic.onerp.common.dto.integration.ApprovalUpdateRequest;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.approve.service.ApprovalCallbackService;
import com.ocic.onerp.com.approve.service.ApprovalCancelService;
import com.ocic.onerp.com.approve.service.ApprovalUpdateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 결재 연동 공통 API.
 * <ul>
 *   <li>{@code /link-doc} : saveEdim 완료 후 업무 테이블에 DOC_ID/EAT_KEY 반영 (동적 쿼리)</li>
 *   <li>{@code /cancel}   : 승인 취소 (전표 GL 등 도메인별 위임)</li>
 *   <li>{@code /callback} : appr-service 의 결재 완료 후처리 콜백 수신</li>
 * </ul>
 */
@Tag(name = "결재 연동(공통)", description = "DOC_ID 반영, 승인 취소, 결재 완료 후처리 콜백 API")
@RestController
@RequestMapping("/com/approval")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ApprovalController {

  private final ApprovalUpdateService approvalUpdateService;
  private final ApprovalCancelService approvalCancelService;
  private final ApprovalCallbackService approvalCallbackService;

  @Operation(summary = "결재 문서 번호 반영", description = "AS_TABLE/AS_SET에 따라 업무 테이블에 DOC_ID, EAT_KEY를 동적 쿼리로 반영합니다.")
  @PostMapping("/link-doc")
  public ResponseEntity<ApiResponse<Void>> linkDocId(
      @Valid @RequestBody ApprovalUpdateRequest request) {
    approvalUpdateService.linkDocId(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @Operation(summary = "승인 취소", description = "전표(GL), 지출결의 등 도메인 공통 승인 취소 API")
  @PostMapping("/cancel")
  public ResponseEntity<ApiResponse<Void>> cancelApproval(
      @Valid @RequestBody ApprovalCancelRequest request) {
    approvalCancelService.cancelApproval(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 전자결재 완료 후처리 콜백.
   *
   * <p>appr-service 의 {@code RemoteApprovalPostProcessor} 가 결재 최종 완료(statusCode: "3" 또는 "7") 시
   * 이 엔드포인트를 호출합니다. formId 기반으로 도메인별 후처리 로직을 실행합니다.
   *
   * @param request 결재 완료 콜백 요청 (docId, formId, statusCode 포함)
   */
  @Operation(
      summary = "결재 완료 후처리 콜백",
      description = "appr-service가 결재 완료(COMPLETED=3, RECEIVER_COMPLETED=7) 시 호출하는 후처리 콜백 API. "
                  + "formId 기반으로 각 업무(HR, 회계, TR 등)의 후처리 로직을 실행합니다.")
  @PostMapping("/callback")
  public ResponseEntity<ApiResponse<Void>> handleApprovalCallback(
      @Valid @RequestBody ApprovalCallbackRequest request) {
    approvalCallbackService.handleCallback(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

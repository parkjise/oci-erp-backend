/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EvidenceAccountsPopupController.java (fcm-service)
 * 설명        : 증빙 계정 조회 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.02.20 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.popup.controller;

import com.ocic.onerp.com.popup.dto.request.EvidenceAccountsPopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.EvidenceAccountsPopupListResponse;
import com.ocic.onerp.com.popup.service.EvidenceAccountsPopupService;
import com.ocic.onerp.common.response.ApiResponse;

import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "증빙 계정 조회 팝업 API", description = "증빙 계정 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class EvidenceAccountsPopupController {

  private final EvidenceAccountsPopupService evidenceAccountsPopupService;

  /**
   * 증빙 계정 조회 팝업 목록 조회
   */
  @Operation(summary = "증빙 계정 조회 팝업 목록 조회", description = "검색조건에 맞는 증빙 계정 조회 팝업 목록을 조회합니다.")
  @GetMapping("/evidence-accounts")
  public ResponseEntity<ApiResponse<List<EvidenceAccountsPopupListResponse>>> selectEvidenceAccountsList(
      @Valid @ModelAttribute EvidenceAccountsPopupSrchRequest request) {
    List<EvidenceAccountsPopupListResponse> result = evidenceAccountsPopupService.selectEvidenceAccountsList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

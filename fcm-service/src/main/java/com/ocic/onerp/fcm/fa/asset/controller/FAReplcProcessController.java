/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessController.java (fcm-service)
 * 설명        : 고정자산 대체처리 API 컨트롤러
 * 변경이력    :
 * - 2026.01.14 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAssetsRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessMergeRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessListResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessRowResponse;
import com.ocic.onerp.fcm.fa.asset.service.FAReplcProcessService;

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

@Tag(name = "고정자산 대체처리 API", description = "고정자산 대체처리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/fa/asset")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class FAReplcProcessController {

  private final FAReplcProcessService fAReplcProcessService;

  /**
   * 고정자산 대체처리 - 목록 조회
   */
  @Operation(summary = "고정자산 대체처리 - 목록 조회", description = "고정자산 대체처리 목록을 조회합니다.")
  @GetMapping("/select-fa-replc-process-list")
  public ResponseEntity<ApiResponse<FAReplcProcessListResponse>> selectFAReplcProcessList(
      @Valid @ModelAttribute FAReplcProcessSrchRequest request) {
    FAReplcProcessListResponse result =
        fAReplcProcessService.selectFAReplcProcessList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 고정자산 대체처리 - 저장
   */
  @Operation(summary = "고정자산 대체처리 - 저장", description = "고정자산 대체처리 항목들을 저장합니다.")
  @PostMapping("/save-fa-replc-process-list")
  public ResponseEntity<ApiResponse<Void>> saveFAReplcProcessList(
      @Valid @RequestBody FAReplcProcessSaveRequest request,
      HttpServletRequest httpServletRequest) {
    fAReplcProcessService.saveFAReplcProcessList(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 고정자산 대체처리 - 자산 등재/취소
   */
  @Operation(summary = "고정자산 대체처리 - 자산 등재/취소", description = "고정자산 대체처리에서 자산 등재/취소를 진행합니다.")
  @PostMapping("/proceed-assets-fa-replc-process")
  public ResponseEntity<ApiResponse<Void>> proceedAssetsFAReplcProcess(
      @Valid @RequestBody FAReplcProcessAssetsRequest request,
      HttpServletRequest httpServletRequest) {
    fAReplcProcessService.proceedAssetsFAReplcProcess(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 고정자산 대체처리 - 전표 생성/삭제
   */
  @Operation(summary = "고정자산 대체처리 - 전표 생성/삭제", description = "고정자산 대체처리에서 전표 생성/삭제를 진행합니다.")
  @PostMapping("/proceed-slip-fa-replc-process")
  public ResponseEntity<ApiResponse<Void>> proceedSlipFAReplcProcess(
      @Valid @RequestBody FAReplcProcessSlipRequest request,
      HttpServletRequest httpServletRequest) {
    fAReplcProcessService.proceedSlipFAReplcProcess(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 고정자산 대체처리 - 병합 생성/취소
   */
  @Operation(summary = "고정자산 대체처리 - 병합 생성/취소", description = "고정자산 대체처리에서 병합 생성/취소를 진행합니다.")
  @PostMapping("/proceed-merge-fa-replc-process")
  public ResponseEntity<ApiResponse<Void>> proceedMergeFAReplcProcess(
      @Valid @RequestBody FAReplcProcessMergeRequest request,
      HttpServletRequest httpServletRequest) {
    fAReplcProcessService.proceedMergeFAReplcProcess(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

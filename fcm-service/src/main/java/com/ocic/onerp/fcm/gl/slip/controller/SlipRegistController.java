/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistController.java (fcm-service)
 * 설명        : 전표 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistConfmRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistSrchRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistSaveRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistConfmResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistDetailResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistHderResponse;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistListResponse;
import com.ocic.onerp.fcm.gl.slip.service.SlipRegistService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipRegistManageItemNmRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipRegistManageItemNmResponse;

@Tag(name = "전표 등록 API", description = "전표 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/slip")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SlipRegistController {

  private final SlipRegistService slipRegistService;

  /**
   * 전표 등록 목록 조회
   */
  @Operation(summary = "전표 등록 목록 조회", description = "검색조건에 맞는 전표 등록 목록을 조회합니다.")
  @PostMapping("/list")
  public ResponseEntity<ApiResponse<List<SlipRegistListResponse>>> selectSlipRegistList(
      @Valid @RequestBody SlipRegistSrchRequest request) {
    List<SlipRegistListResponse> result = slipRegistService.selectSlipRegistList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 일련번호 조회
   */
  @Operation(summary = "전표 일련번호 조회", description = "전표 일련번호를 조회합니다.")
  @GetMapping("/serial-number")
  public ResponseEntity<ApiResponse<SlipRegistHderResponse>> selectSlipSerialNumber(
      @Valid @ModelAttribute SlipRegistSrchRequest request) {
    SlipRegistHderResponse result = slipRegistService.selectSlipSerialNumber(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 헤더 ID 생성
   */
  @Operation(summary = "전표 헤더 ID 생성", description = "전표 헤더 ID를 생성합니다.")
  @GetMapping("/header-id/new")
  public ResponseEntity<ApiResponse<SlipRegistHderResponse>> createSlipHderId(
      @Valid @ModelAttribute SlipRegistSrchRequest request) {
    SlipRegistHderResponse result = slipRegistService.createSlipHderId(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 헤더 ID 조회
   */
  @Operation(summary = "전표 헤더 ID 조회", description = "전표 헤더 ID를 조회합니다.")
  @GetMapping("/header-id")
  public ResponseEntity<ApiResponse<SlipRegistHderResponse>> selectSlipHderId(
      @Valid @ModelAttribute SlipRegistSrchRequest request) {
    SlipRegistHderResponse result = slipRegistService.selectSlipHderId(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 헤더 목록 조회
   */
  @Operation(summary = "전표 헤더 목록 조회", description = "전표 헤더 목록을 조회합니다.")
  @GetMapping("/header")
  public ResponseEntity<ApiResponse<SlipRegistHderResponse>> selectSlipHderList(
      @Valid @ModelAttribute SlipRegistSrchRequest request) {
    SlipRegistHderResponse result = slipRegistService.selectSlipHderList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 상세 목록 조회
   */
  @Operation(summary = "전표 상세 목록 조회", description = "전표 상세 목록을 조회합니다.")
  @GetMapping("/details")
  public ResponseEntity<ApiResponse<List<SlipRegistDetailResponse>>> selectSlipDetailList(
      @Valid @ModelAttribute SlipRegistSrchRequest request) {
    List<SlipRegistDetailResponse> result = slipRegistService.selectSlipDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 헤더/상세 저장
   */
  @Operation(summary = "전표 헤더/상세 저장", description = "전표 헤더와 상세를 저장합니다.")
  @PostMapping("/save")
  public ResponseEntity<ApiResponse<Void>> saveSlipHderDetail(
      @Valid @RequestBody SlipRegistSaveRequest request) {
    slipRegistService.saveSlipHderDetail(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 전표 복사 저장
   */
  @Operation(summary = "전표 복사 저장", description = "전표를 복사하여 저장합니다.")
  @PostMapping("/copy")
  public ResponseEntity<ApiResponse<Void>> saveSlipCopyHderDetail(
      @Valid @RequestBody SlipRegistSaveRequest request) {
    slipRegistService.saveSlipCopyHderDetail(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 전표 헤더/상세 삭제
   */
  @Operation(summary = "전표 헤더/상세 삭제", description = "전표 헤더와 상세를 삭제합니다.")
  @PostMapping("/delete")
  public ResponseEntity<ApiResponse<Void>> deleteSlipHderDetail(
      @Valid @RequestBody SlipRegistSaveRequest request) {
    slipRegistService.deleteSlipHderDetail(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 승인 목록 조회
   */
  @Operation(summary = "승인 목록 조회", description = "승인 목록을 조회합니다.")
  @GetMapping("/approvals")
  public ResponseEntity<ApiResponse<List<SlipRegistConfmResponse>>> selectConfmList(
      @Valid @ModelAttribute SlipRegistConfmRequest request) {
    List<SlipRegistConfmResponse> result = slipRegistService.selectConfmList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 결재 상신
   */
  @Operation(summary = "결재 상신", description = "결재를 상신합니다.")
  @PostMapping("/approval")
  public ResponseEntity<ApiResponse<String>> approveConfm(
      @Valid @RequestBody SlipRegistConfmRequest request) {
    String docId = slipRegistService.approveConfm(request);
    return ResponseEntity.ok(ApiResponse.success(docId, "결재 문서가 생성되었습니다."));
  }

  /**
   * 승인 취소
   */
  @Operation(summary = "승인 취소", description = "승인을 취소합니다.")
  @PostMapping("/approval/cancel")
  public ResponseEntity<ApiResponse<Void>> cancelConfm(
      @Valid @RequestBody SlipRegistConfmRequest request) {
    slipRegistService.cancelConfm(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 결재 상태 업데이트 (Callback from Appr Service)
   */
  @Operation(summary = "결재 상태 업데이트 (Callback)", description = "결재 상태를 업데이트합니다. (System Internal Use)")
  @PostMapping("/callback/approval-status")
  public ResponseEntity<ApiResponse<Void>> updateApprovalStatus(
      @RequestBody com.ocic.onerp.fcm.gl.slip.dto.integration.ApprStatusUpdateDto request) {

    slipRegistService.updateApprovalStatus(request.getSlpHeaderId(), request.getStatus());
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 관리항목명 조회
   */
  @Operation(summary = "관리항목명 조회", description = "관리항목명을 조회합니다.")
  @GetMapping("/manage-item-names")
  public ResponseEntity<ApiResponse<SlipRegistManageItemNmResponse>> selectManageItemNm(
      @Valid @ModelAttribute SlipRegistManageItemNmRequest request) {
    SlipRegistManageItemNmResponse result = slipRegistService.selectManageItemNm(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

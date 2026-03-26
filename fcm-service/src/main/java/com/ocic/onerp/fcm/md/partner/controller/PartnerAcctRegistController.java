/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctRegistController.java (fcm-service)
 * 설명        : 거래처 계좌 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerAcctSaveRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerAcctSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerAcctListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerAcctMaxSeqResponse;
import com.ocic.onerp.fcm.md.partner.service.PartnerAcctRegistService;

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

@Tag(name = "거래처 계좌 등록 API", description = "거래처 계좌 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/partner")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PartnerAcctRegistController {

  private final PartnerAcctRegistService partnerAcctRegistService;

  /**
   * 거래처 계좌 등록 - 목록 조회
   */
  @Operation(summary = "거래처 계좌 등록 - 목록 조회", description = "검색 조건에 맞는 거래처 계좌 목록을 조회합니다.")
  @GetMapping("/accounts/list")
  public ResponseEntity<ApiResponse<List<PartnerAcctListResponse>>> selectBcncAcnutList(
      @Valid @ModelAttribute PartnerAcctSrchRequest request) {
    List<PartnerAcctListResponse> result = partnerAcctRegistService.selectBcncAcnutList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 거래처 계좌 등록 최대 순번 조회
   */
  @Operation(summary = "거래처 계좌 등록 - 최대 순번 조회", description = "거래처의 계좌들 중 최대 순번을 조회합니다.")
  @GetMapping("/accounts/max-seq")
  public ResponseEntity<ApiResponse<PartnerAcctMaxSeqResponse>> selectBcncAcnutRegistMaxSeq(
      @Valid @ModelAttribute PartnerAcctSrchRequest request) {
    PartnerAcctMaxSeqResponse result = partnerAcctRegistService.selectBcncAcnutMaxSeq(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 거래처 계좌 등록 - 저장
   */
  @Operation(summary = "거래처 계좌 등록 - 저장", description = "거래처 계좌를 저장(생성/수정/삭제)합니다.")
  @PostMapping("/accounts/save")
  public ResponseEntity<ApiResponse<Void>> saveBcncAcnut(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody PartnerAcctSaveRequest request) {
    partnerAcctRegistService.saveBcncAcnut(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

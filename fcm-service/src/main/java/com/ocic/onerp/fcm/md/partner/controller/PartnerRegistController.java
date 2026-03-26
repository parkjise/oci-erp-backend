/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerRegistController.java (fcm-service)
 * 설명        : 거래처 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerSaveRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerDetailResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerInsertInfoResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipResponse;
import com.ocic.onerp.fcm.md.partner.service.PartnerRegistService;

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

@Tag(name = "거래처 등록 API", description = "거래처 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/partner")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PartnerRegistController {

  private final PartnerRegistService partnerRegistService;

  /**
   * 거래처 등록 - 목록 조회
   */
  @Operation(summary = "거래처 등록 - 목록 조회", description = "검색 조건에 맞는 거래처 목록을 조회합니다.")
  @GetMapping("/list")
  public ResponseEntity<ApiResponse<List<PartnerListResponse>>> selectBcncList(
      @Valid @ModelAttribute PartnerSrchRequest request) {
    List<PartnerListResponse> result = partnerRegistService.selectPartnerList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 거래처 등록 - 상세 조회
   */
  @Operation(summary = "거래처 등록 - 상세 조회", description = "거래처 상세 정보를 목록 조회합니다.")
  @GetMapping("/detail")
  public ResponseEntity<ApiResponse<List<PartnerDetailResponse>>> selectBcncDetailList(
      @Valid @ModelAttribute PartnerSrchRequest request) {
    List<PartnerDetailResponse> result = partnerRegistService.selectPartnerDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 거래처 등록 - 하단(배송지) 조회
   */
  @Operation(summary = "거래처 등록 - 하단(배송지) 조회", description = "거래처 배송지 목록을 조회합니다.")
  @GetMapping("/ships/list")
  public ResponseEntity<ApiResponse<List<PartnerShipResponse>>> selectBcncShipList(
      @Valid @ModelAttribute PartnerSrchRequest request) {
    List<PartnerShipResponse> result = partnerRegistService.selectPartnerShipList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 거래처 등록 메인상세 저장
   */
  @Operation(summary = "거래처 등록 - 거래처, 배송지 저장", description = "거래처, 배송지를 저장(생성/수정)합니다.")
  @PostMapping("/save")
  public ResponseEntity<ApiResponse<Void>> saveBcnc(
      HttpServletRequest httpServletRequest,
      @Valid @RequestBody PartnerSaveRequest request) {
    partnerRegistService.savePartner(httpServletRequest, request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 거래처 등록 - 입력 관련 정보 조회
   */
  @Operation(summary = "거래처 등록 - 입력 관련 정보 조회", description = "거래처 등록 입력 시 필요한 관련 정보를 조회합니다.")
  @GetMapping("/insert-info")
  public ResponseEntity<ApiResponse<PartnerInsertInfoResponse>> selectBcncInsertInfo(
      @Valid @ModelAttribute PartnerSrchRequest request) {
    PartnerInsertInfoResponse result = partnerRegistService.selectPartnerInsertInfo(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 팝업 검색 - 거래처 검색
   */
  @Operation(summary = "팝업 검색 - 거래처 검색", description = "거래처 팝업 검색에 사용되는 목록 조회입니다.")
  @GetMapping("/search")
  public ResponseEntity<ApiResponse<List<PartnerDetailResponse>>> searchBcncList(
      @Valid @ModelAttribute PartnerSrchRequest request) {
    List<PartnerDetailResponse> result = partnerRegistService.searchPartnerList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

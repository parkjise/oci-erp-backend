/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToRegistController.java (fcm-service)
 * 설명        : 거래처 SHIP TO 등록 API 컨트롤러
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToPopSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToCustResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToPopSrchResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToShipResponse;
import com.ocic.onerp.fcm.md.partner.service.PartnerShipToRegistService;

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

@Tag(name = "거래처 SHIP TO 등록 API", description = "거래처 SHIP TO 등록에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/partner/shiptos")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PartnerShipToRegistController {

  private final PartnerShipToRegistService partnerShipToRegistService;

  /**
   * 거래처 SHIP TO 등록 - 목록 조회
   */
  @Operation(summary = "거래처 SHIP TO 등록 - 목록 조회", description = "검색 조건에 맞는 거래처 SHIP TO 목록을 조회합니다.")
  @GetMapping("/list")
  public ResponseEntity<ApiResponse<List<PartnerShipToListResponse>>> selectBcncShipToList(
      @Valid @ModelAttribute PartnerShipToSrchRequest request) {
    List<PartnerShipToListResponse> result = partnerShipToRegistService.selectBcncShipToList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 거래처 SHIP TO 등록 거래처 정보 조회
   */
  @Operation(summary = "거래처 SHIP TO 등록 - CUST 조회", description = "배송지(거래처 SHIP TO)의 거래처 정보를 조회합니다.")
  @GetMapping("/cust")
  public ResponseEntity<ApiResponse<PartnerShipToCustResponse>> selectBcncShipToCust(
      @Valid @ModelAttribute PartnerShipToSrchRequest request) {
    PartnerShipToCustResponse result = partnerShipToRegistService.selectBcncShipToCust(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 거래처 SHIP TO 등록 - 단일 조회
   */
  @Operation(summary = "거래처 SHIP TO 등록 - 단일 조회", description = "거래처 SHIP TO 단일 조회합니다.")
  @GetMapping("/detail")
  public ResponseEntity<ApiResponse<PartnerShipToShipResponse>> selectBcncShipToShip(
      @Valid @ModelAttribute PartnerShipToSrchRequest request) {
    PartnerShipToShipResponse result = partnerShipToRegistService.selectBcncShipToShip(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  // 거래처 SHIP TO 저장은 거래처 등록에서 함께 수행함.
  // /**
  // * 거래처 SHIP TO 등록 - 저장
  // */
  // @Operation(summary = "거래처 SHIP TO 등록 - 저장", description = "거래처 SHIP TO를
  // 저장(생성/수정)합니다.")
  // @PostMapping("/saveBcncShipTo")
  // public ResponseEntity<ApiResponse<Void>> saveBcncShipTo(
  // HttpServletRequest httpServletRequest,
  // @Valid @RequestBody BcncShipToSaveRequest request) {
  // bcncShipToRegistService.saveBcncShipTo(httpServletRequest, request);
  // return ResponseEntity.ok(ApiResponse.success(null));
  // }

  /**
   * 팝업 검색 - 거래처 SHIP TO 검색
   */
  @Operation(summary = "팝업 검색 - 거래처 SHIP TO 검색", description = "거래처 SHIP TO 팝업 검색에 사용되는 목록 조회입니다.")
  @GetMapping("/search")
  public ResponseEntity<ApiResponse<List<PartnerShipToPopSrchResponse>>> searchBcncShopToList(
      @Valid @ModelAttribute PartnerShipToPopSrchRequest request) {
    List<PartnerShipToPopSrchResponse> result = partnerShipToRegistService.searchBcncShopToList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerInqireController.java (fcm-service)
 * 설명        : 거래처 조회 API 컨트롤러
 * 변경이력    :
 * - 2026.01.28 : 최초 작성 (거래처 조회 전용, 기존 PartnerRegistService 재사용)
 */
package com.ocic.onerp.fcm.md.partner.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerInqireSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerInqireListResponse;
import com.ocic.onerp.fcm.md.partner.service.PartnerInqireService;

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

@Tag(name = "거래처 조회 API", description = "거래처 조회 화면에서 목록을 조회합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/md/partner/inquire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PartnerInqireController {

  private final PartnerInqireService partnerInqireService;

  /**
   * 거래처 조회 - 목록 조회
   * (검색 조건은 거래처등록과 동일, 기존 Service 재사용)
   */
  @Operation(summary = "거래처 조회 - 목록 조회", description = "검색 조건에 맞는 거래처 목록을 조회합니다.")
  @GetMapping("/list")
  public ResponseEntity<ApiResponse<List<PartnerInqireListResponse>>> selectPartnerInqireList(
      @Valid @ModelAttribute PartnerInqireSrchRequest request) {
    List<PartnerInqireListResponse> result = partnerInqireService.selectPartnerInqireList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}

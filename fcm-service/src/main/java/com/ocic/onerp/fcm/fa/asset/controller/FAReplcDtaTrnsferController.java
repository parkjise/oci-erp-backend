/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferController.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관 API 컨트롤러
 * 변경이력    :
 * - 2026.01.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcDtaTrnsferListResponse;
import com.ocic.onerp.fcm.fa.asset.service.FAReplcDtaTrnsferService;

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

@Tag(name = "고정자산 대체자료 이관 API", description = "고정자산 대체자료 이관에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/fa/asset")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class FAReplcDtaTrnsferController {

  private final FAReplcDtaTrnsferService fAReplcDtaTrnsferService;

  /**
   * 고정자산 대체자료 이관 - 목록 조회
   */
  @Operation(summary = "고정자산 대체자료 이관 - 목록 조회", description = "고정자산 대체자료 이관 목록을 조회합니다.")
  @GetMapping("/select-fa-replc-dta-trnsfer-list")
  public ResponseEntity<ApiResponse<List<FAReplcDtaTrnsferListResponse>>> selectFAReplcDtaTrnsferList(
      @Valid @ModelAttribute FAReplcDtaTrnsferSrchRequest request) {
    List<FAReplcDtaTrnsferListResponse> result =
        fAReplcDtaTrnsferService.selectFAReplcDtaTrnsferList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 고정자산 대체자료 이관 - 이관/취소 진행
   */
  @Operation(summary = "고정자산 대체자료 이관 - 이관/취소 진행", description = "고정자산 대체자료 이관/취소를 진행합니다.")
  @PostMapping("/save-fa-replc-dta-trnsfer-list")
  public ResponseEntity<ApiResponse<Void>> saveFAReplcDtaTrnsferList(
      @Valid @RequestBody FAReplcDtaTrnsferRequest request,
      HttpServletRequest httpServletRequest) {
    fAReplcDtaTrnsferService.saveFAReplcDtaTrnsferList(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

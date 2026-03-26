/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtClosPopupController.java (fcm-service)
 * 설명        : 월마감 팝업 API 컨트롤러
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.closing.popup.dto.request.MtClosPopupCreatRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.request.MtClosPopupSrchRequest;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.MtClosPopupMTListResponse;
import com.ocic.onerp.fcm.gl.closing.popup.dto.response.MtClosPopupProcResponse;
import com.ocic.onerp.fcm.gl.closing.popup.service.MtClosPopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "월마감 팝업 API", description = "월마감 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/closing/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class MtClosPopupController {

  private final MtClosPopupService mtClosPopupService;

  /**
   * 월마감 팝업 목록 조회
   */
  @Operation(summary = "월마감 팝업 목록 조회", description = "검색조건에 맞는 월마감 팝업 목록을 조회합니다.")
  @PostMapping("/selectMtClosPopupMT")
  public ResponseEntity<ApiResponse<List<MtClosPopupMTListResponse>>> selectMtClosPopupMT(
      @Valid @RequestBody MtClosPopupSrchRequest request) {
    List<MtClosPopupMTListResponse> result = mtClosPopupService.selectMtClosPopupMTList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 월마감 처리
   */
  @Operation(summary = "월마감 처리", description = "월마감 처리합니다.")
  @PostMapping("/createMtClosPopupTagCreat")
  public ResponseEntity<ApiResponse<MtClosPopupProcResponse>> createMtClosPopupTagCreat(
      @Valid @RequestBody MtClosPopupCreatRequest request) {
    MtClosPopupProcResponse result = mtClosPopupService.createMtClosPopupTagCreat(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}



/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ModifyPaymentScheduleController.java (fcm-service)
 * 설명        : 지급예정자료수정 API 컨트롤러
 * 변경이력    :
 * - 2026.02.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.ModifyPaymentScheduleSaveRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.ModifyPaymentScheduleSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.ModifyPaymentScheduleListResponse;
import com.ocic.onerp.fcm.ap.payment.service.ModifyPaymentScheduleService;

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

@Tag(name = "지급예정자료수정 API", description = "지급예정자료수정에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ModifyPaymentScheduleController {

  private final ModifyPaymentScheduleService modifyPaymentScheduleService;

  /**
   * 지급예정자료수정 - 목록 조회
   */
  @Operation(summary = "지급예정자료수정 - 목록 조회", description = "지급예정자료수정 목록을 조회합니다.")
  @GetMapping("/modify-payment-schedule-list")
  public ResponseEntity<ApiResponse<List<ModifyPaymentScheduleListResponse>>> selectModifyPaymentScheduleList(
      @Valid @ModelAttribute ModifyPaymentScheduleSrchRequest request) {
    List<ModifyPaymentScheduleListResponse> result =
        modifyPaymentScheduleService.selectModifyPaymentScheduleList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 지급예정자료수정 - 저장
   */
  @Operation(summary = "지급예정자료수정 - 저장", description = "지급예정자료수정 데이터들을 저장합니다.")
  @PostMapping("/modify-payment-schedule-list")
  public ResponseEntity<ApiResponse<Void>> saveModifyPaymentScheduleList(
      @Valid @RequestBody ModifyPaymentScheduleSaveRequest request,
      HttpServletRequest httpServletRequest) {
    modifyPaymentScheduleService.saveModifyPaymentScheduleList(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

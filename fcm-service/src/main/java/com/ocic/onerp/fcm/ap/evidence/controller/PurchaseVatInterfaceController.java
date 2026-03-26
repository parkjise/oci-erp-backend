/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceController.java (fcm-service)
 * 설명        : 매입부가세 연동 API 컨트롤러
 * 변경이력    :
 * - 2026.02.24 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceInvCrtRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceInvDelRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceMoveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.PurchaseVatInterfaceListResponse;
import com.ocic.onerp.fcm.ap.evidence.service.PurchaseVatInterfaceService;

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

@Tag(name = "매입부가세 연동 API", description = "매입부가세 연동에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/evidence")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PurchaseVatInterfaceController {

  private final PurchaseVatInterfaceService purchaseVatInterfaceService;

  /**
   * 매입부가세 연동 - 목록 조회
   */
  @Operation(summary = "매입부가세 연동 - 목록 조회", description = "매입부가세 연동 목록을 조회합니다.")
  @GetMapping("/purchase-vat-interface-list")
  public ResponseEntity<ApiResponse<List<PurchaseVatInterfaceListResponse>>> selectList(
      @Valid @ModelAttribute PurchaseVatInterfaceSrchRequest request) {
    List<PurchaseVatInterfaceListResponse> result =
        purchaseVatInterfaceService.selectList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 매입부가세 연동 - 보관함 이동
   */
  @Operation(summary = "매입부가세 연동 - 보관함 이동", description = "매입부가세 연동 보관함을 이동시킵니다.")
  @PostMapping("/move-purchase-vat-interface-list")
  public ResponseEntity<ApiResponse<Void>> moveList(
      @Valid @RequestBody PurchaseVatInterfaceMoveRequest request,
      HttpServletRequest httpServletRequest) {
    purchaseVatInterfaceService.moveList(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

//  /**
//   * 매입부가세 연동 - 저장
//   */
//  @Operation(summary = "매입부가세 연동 - 저장", description = "매입부가세 연동 데이터를 저장합니다.")
//  @PostMapping("/save-purchase-vat-interface-list")
//  public ResponseEntity<ApiResponse<Void>> save(
//      @Valid @RequestBody PurchaseVatInterfaceSaveRequest request,
//      HttpServletRequest httpServletRequest) {
//    purchaseVatInterfaceService.save(request, httpServletRequest);
//    return ResponseEntity.ok(ApiResponse.success(null));
//  }

  /**
   * 매입부가세 연동 - 지결생성
   */
  @Operation(summary = "매입부가세 연동 - 지결생성", description = "매입부가세 연동 지출결의 생성합니다.")
  @PostMapping("/create-inv-purchase-vat-interface-list")
  public ResponseEntity<ApiResponse<Void>> createInv(
      @Valid @RequestBody PurchaseVatInterfaceInvCrtRequest request,
      HttpServletRequest httpServletRequest) {
    purchaseVatInterfaceService.apInvCrt(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 매입부가세 연동 - 지결취소
   */
  @Operation(summary = "매입부가세 연동 - 지결취소", description = "매입부가세 연동 지출결의 삭제합니다.")
  @PostMapping("/delete-inv-purchase-vat-interface-list")
  public ResponseEntity<ApiResponse<Void>> deleteInv(
      @Valid @RequestBody PurchaseVatInterfaceInvDelRequest request) {
    purchaseVatInterfaceService.apInvDel(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcnutNoInqirePopupController.java (fcm-service)
 * 설명        : 계좌번호 조회 팝업 API 컨트롤러
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.popup.dto.request.AcnutNoInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AcnutNoInqirePopupListResponse;
import com.ocic.onerp.com.popup.service.AcnutNoInqirePopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "계좌번호 조회 팝업 API", description = "계좌번호 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AcnutNoInqirePopupController {

    private final AcnutNoInqirePopupService acnutNoInqirePopupService;

    @Operation(summary = "계좌번호 조회 팝업 목록 조회", description = "검색조건에 맞는 계좌번호 조회 팝업 목록을 조회합니다.")
    @GetMapping("/account-numbers")
    public ResponseEntity<ApiResponse<List<AcnutNoInqirePopupListResponse>>> selectAcnutNoInqirePopupList(
            @Valid @ModelAttribute AcnutNoInqirePopupSrchRequest request) {
        List<AcnutNoInqirePopupListResponse> result = acnutNoInqirePopupService.selectAcnutNoInqirePopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 지급 계좌번호 조회 팝업 목록 조회
     */
    @Operation(summary = "지급 계좌번호 조회 팝업 목록 조회", description = "지급수단에 따른 계좌번호 조회 팝업 목록을 조회합니다.")
    @GetMapping("/payment-account-numbers")
    public ResponseEntity<ApiResponse<List<AcnutNoInqirePopupListResponse>>> selectPaymentBankAcctList(
            @Valid @ModelAttribute AcnutNoInqirePopupSrchRequest request) {
        List<AcnutNoInqirePopupListResponse> result = acnutNoInqirePopupService.selectPaymentBankAcctList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

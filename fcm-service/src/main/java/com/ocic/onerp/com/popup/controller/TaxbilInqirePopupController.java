/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TaxbilInqirePopupController.java (com-service)
 * 설명        : 세금계산서 조회 팝업 컨트롤러
 * 변경이력    :
 * - 2026.01.29 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.popup.dto.request.TaxbilInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.TaxbilInqirePopupItemResponse;
import com.ocic.onerp.com.popup.dto.response.TaxbilInqirePopupResponse;
import com.ocic.onerp.com.popup.service.TaxbilInqirePopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "세금계산서 조회 팝업 API", description = "세금계산서 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup/taxbil-inqire")
@RequiredArgsConstructor
public class TaxbilInqirePopupController {

    private final TaxbilInqirePopupService taxbilInqirePopupService;

    /**
     * 세금계산서 헤더 조회
     */
    @Operation(summary = "세금계산서 헤더 조회", description = "세금계산서 헤더 정보를 조회합니다.")
    @GetMapping("/header")
    public ResponseEntity<ApiResponse<TaxbilInqirePopupResponse>> selectTaxbilInqire(
            @Valid @ModelAttribute TaxbilInqirePopupSrchRequest request) {
        TaxbilInqirePopupResponse result = taxbilInqirePopupService.selectTaxbilInqire(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 세금계산서 품목 상세 조회
     */
    @Operation(summary = "세금계산서 품목 상세 조회", description = "세금계산서 품목 상세 정보를 조회합니다.")
    @GetMapping("/items")
    public ResponseEntity<ApiResponse<List<TaxbilInqirePopupItemResponse>>> selectTaxbilItemInqire(
            @Valid @ModelAttribute TaxbilInqirePopupSrchRequest request) {
        List<TaxbilInqirePopupItemResponse> result = taxbilInqirePopupService.selectTaxbilItemInqire(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

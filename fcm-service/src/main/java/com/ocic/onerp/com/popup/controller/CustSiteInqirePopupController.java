/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustSiteInqirePopupController.java (fcm-service)
 * 설명        : 거래처 SITE 조회 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.01.21 : HwangJunsang (최초 작성)
 */
package com.ocic.onerp.com.popup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.popup.dto.request.CustSiteInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.CustSiteInqirePopupListResponse;
import com.ocic.onerp.com.popup.service.CustSiteInqirePopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "거래처 SITE 조회 팝업 API", description = "거래처 SITE 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class CustSiteInqirePopupController {

    private final CustSiteInqirePopupService custSiteInqirePopupService;

    /**
     * 거래처 SITE 조회 팝업 목록 조회
     */
    @Operation(summary = "거래처 SITE 조회 팝업 목록 조회", description = "검색조건에 맞는 거래처 SITE 조회 팝업 목록을 조회합니다.")
    @GetMapping("/customer-sites")
    public ResponseEntity<ApiResponse<List<CustSiteInqirePopupListResponse>>> selectCustSiteInqirePopupList(
            @Valid @ModelAttribute CustSiteInqirePopupSrchRequest request) {
        List<CustSiteInqirePopupListResponse> result = custSiteInqirePopupService
                .selectCustSiteInqirePopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

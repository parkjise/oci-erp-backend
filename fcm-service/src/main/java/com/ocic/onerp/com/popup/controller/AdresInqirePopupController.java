
package com.ocic.onerp.com.popup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.popup.dto.request.AdresInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AdresInqirePopupListResponse;
import com.ocic.onerp.com.popup.service.AdresInqirePopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : AdresInqirePopupController.java (fcm-service)
 * 설명 : 주소 조회 팝업 API 컨트롤러
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Tag(name = "주소 조회 팝업 API", description = "주소 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup")
@RequiredArgsConstructor
public class AdresInqirePopupController {

    private final AdresInqirePopupService adresInqirePopupService;

    /**
     * 주소 조회 팝업 목록 조회
     */
    @Operation(summary = "주소 조회 팝업 목록 조회", description = "도로명 주소 API를 호출하여 주소 목록을 조회합니다.")
    @GetMapping("/addresses")
    public ResponseEntity<ApiResponse<List<AdresInqirePopupListResponse>>> selectAdresInqirePopupList(
            @Valid @ModelAttribute AdresInqirePopupSrchRequest request) {
        List<AdresInqirePopupListResponse> result = adresInqirePopupService.selectAdresInqirePopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}


package com.ocic.onerp.com.popup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.popup.dto.request.AccnutComCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AccnutComCodeInqirePopupListResponse;
import com.ocic.onerp.com.popup.service.AccnutComCodeInqirePopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : AccnutComCodeInqirePopupController.java (fcm-service)
 * 설명 : 회계공통코드 조회 팝업 API 컨트롤러
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Tag(name = "회계공통코드 조회 팝업", description = "회계공통코드 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup")
@RequiredArgsConstructor
public class AccnutComCodeInqirePopupController {

    private final AccnutComCodeInqirePopupService accnutComCodeInqirePopupService;

    /**
     * 회계공통코드 조회 팝업 목록 조회
     */
    @Operation(summary = "회계공통코드 조회 팝업 목록 조회", description = "검색조건에 맞는 회계공통코드 조회 팝업 목록을 조회합니다.")
    @GetMapping("/accnut-com-codes")
    public ResponseEntity<ApiResponse<List<AccnutComCodeInqirePopupListResponse>>> selectAccnutComCodeInqirePopupList(
            @Valid @ModelAttribute AccnutComCodeInqirePopupSrchRequest request) {
        List<AccnutComCodeInqirePopupListResponse> result = accnutComCodeInqirePopupService
                .selectAccnutComCodeInqirePopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

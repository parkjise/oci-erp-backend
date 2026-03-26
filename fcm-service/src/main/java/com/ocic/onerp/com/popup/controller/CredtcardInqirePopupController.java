/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CredtcardInqirePopupController.java (fcm-service)
 * 설명        : 신용카드 조회 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.02.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.com.popup.dto.request.CredtcardInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.CredtcardInqirePopupListResponse;
import com.ocic.onerp.com.popup.service.CredtcardInqirePopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "신용카드 조회 팝업 API", description = "신용카드 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class CredtcardInqirePopupController {

    private final CredtcardInqirePopupService credtcardInqirePopupService;

    /**
     * 신용카드 조회 팝업 목록 조회
     */
    @Operation(summary = "신용카드 조회 팝업 목록 조회", description = "검색조건에 맞는 신용카드 조회 팝업 목록을 조회합니다.")
    @GetMapping("/credit-cards")
    public ResponseEntity<ApiResponse<List<CredtcardInqirePopupListResponse>>> selectCredtcardInqirePopupList(
            @Valid @ModelAttribute CredtcardInqirePopupSrchRequest request) {
        List<CredtcardInqirePopupListResponse> result = credtcardInqirePopupService
                .selectCredtcardInqirePopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

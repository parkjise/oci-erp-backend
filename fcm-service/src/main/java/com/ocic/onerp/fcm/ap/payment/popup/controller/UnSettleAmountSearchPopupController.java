/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnSettleAmountSearchPopupController.java (fcm-service)
 * 설명        : 미정산금액찾기 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.popup.dto.request.UnSettleAmountSearchPopupSrchRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.UnSettleAmountSearchPopupListResponse;
import com.ocic.onerp.fcm.ap.payment.popup.service.UnSettleAmountSearchPopupService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "미정산금액찾기 팝업 API", description = "미정산금액찾기 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/payment/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class UnSettleAmountSearchPopupController {

    private final UnSettleAmountSearchPopupService unsettleAmountSearchPopupService;

    /**
     * 미정산금액찾기 팝업 목록 조회
     */
    @Operation(summary = "미정산금액찾기 팝업 목록 조회", description = "검색조건에 맞는 미정산금액찾기 팝업 목록을 조회합니다.")
    @GetMapping("/unsettle-amounts")
    public ResponseEntity<ApiResponse<List<UnSettleAmountSearchPopupListResponse>>> selectUnSettleAmountSearchPopupList(
            @Valid @ModelAttribute UnSettleAmountSearchPopupSrchRequest request) {
        List<UnSettleAmountSearchPopupListResponse> result = unsettleAmountSearchPopupService
                .selectUnSettleAmountSearchPopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExcclcCanclPopupController.java (fcm-service)
 * 설명        : 정산취소 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.request.UnapplyRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.PossibleGlDateRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.PossibleGlDateResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.service.ExcclcCanclPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "정산취소 팝업 API", description = "정산취소(ExcclcCanclPopup)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/popup/excclc-cancl")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class ExcclcCanclPopupController {

    private final ExcclcCanclPopupService excclcCanclPopupService;

    /**
     * 가능한 회계일자 조회
     */
    @Operation(summary = "가능한 회계일자 조회", description = "입력한 회계일자가 유효한지 확인하고 가능한 일자를 반환합니다.")
    @PostMapping("/possible-gl-date")
    public ResponseEntity<ApiResponse<PossibleGlDateResponse>> getPossibleGlDate(
            @Valid @RequestBody PossibleGlDateRequest request) {
        PossibleGlDateResponse result = excclcCanclPopupService.getPossibleGlDate(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 정산취소
     */
    @Operation(summary = "정산취소", description = "수금 정산 내역을 취소하고 원상복구합니다.")
    @PostMapping("/cancel")
    public ResponseEntity<ApiResponse<Void>> cancelExcclc(@RequestBody @Valid UnapplyRequest request) {
        excclcCanclPopupService.cancelExcclc(request);
        return ResponseEntity.ok(ApiResponse.success(null, "정산이 취소되었습니다."));
    }
}

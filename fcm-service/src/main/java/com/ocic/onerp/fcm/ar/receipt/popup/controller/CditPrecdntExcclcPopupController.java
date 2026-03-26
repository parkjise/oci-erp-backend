/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CditPrecdntExcclcPopupController.java (fcm-service)
 * 설명        : 채권선수금정산 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.01.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.CditPrecdntExcclcPopupSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.CditPrecdntExcclcPopupResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.service.CditPrecdntExcclcPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "채권선수금정산 팝업", description = "채권선수금정산 팝업 API")
@RestController
@RequestMapping("/fcm/ar/receipt/popup/cdit-precdnt-excclc")
@RequiredArgsConstructor
public class CditPrecdntExcclcPopupController {

    private final CditPrecdntExcclcPopupService service;

    /**
     * 채권선수금정산 목록 조회
     */
    @Operation(summary = "채권선수금정산 목록 조회", description = "채권선수금정산 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<CditPrecdntExcclcPopupResponse>>> selectCditPrecdntExcclcList(
            @RequestBody CditPrecdntExcclcPopupSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectCditPrecdntExcclcList(request)));
    }
}

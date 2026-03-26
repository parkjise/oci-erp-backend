/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidSettlementPopupController.java (fcm-service)
 * 설명        : 선급금정산 팝업 Controller
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.PrepaidSettlementPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.PrepaidSettlementPopupResponse;
import com.ocic.onerp.fcm.ap.expense.popup.service.PrepaidSettlementPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "선급금정산 팝업", description = "Prepaid Settlement Popup API")
@RestController
@RequestMapping("/fcm/ap/expense/popup")
@RequiredArgsConstructor
public class PrepaidSettlementPopupController {

    private final PrepaidSettlementPopupService prepaidSettlementPopupService;

    @Operation(summary = "선급금정산 목록 조회", description = "검색 조건에 따른 선급금정산 대상 목록을 조회합니다.")
    @GetMapping("/prepaid-settlement")
    public ResponseEntity<ApiResponse<List<PrepaidSettlementPopupResponse>>> getPrepaidSettlementPopupList(
            PrepaidSettlementPopupSearchRequest request) {
        List<PrepaidSettlementPopupResponse> result = prepaidSettlementPopupService
                .getPrepaidSettlementPopupList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseSlipController.java (fcm-service)
 * 설명        : 지출결의 전표생성 API 컨트롤러
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSlipRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSlipResponse;
import com.ocic.onerp.fcm.ap.expense.service.ApInvApprovePkgService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "지출결의 전표생성 API", description = "지출결의 확정 및 회계 전표 생성 관련 API")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/slip")
@RequiredArgsConstructor
public class ExpenseSlipController {

    private final ApInvApprovePkgService apInvApprovePkgService;

    @Operation(summary = "지출결의 전표생성", description = "지출결의 내역을 확정하고 회계 전표를 생성합니다.")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<ExpenseSlipResponse>> createSlip(@RequestBody ExpenseSlipRequest request) {
        log.info("지출결의 전표생성 요청: {}", request);
        ExpenseSlipResponse result = apInvApprovePkgService.createApInvSlip(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

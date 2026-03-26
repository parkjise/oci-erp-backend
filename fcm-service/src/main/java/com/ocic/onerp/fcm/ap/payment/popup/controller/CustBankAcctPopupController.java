/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustBankAcctPopupController.java (fcm-service)
 * 설명        : 거래처은행계좌 팝업 API 컨트롤러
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
import com.ocic.onerp.fcm.ap.payment.popup.dto.request.CustBankAcctPopupSrchRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.CustBankAcctPopupListResponse;
import com.ocic.onerp.fcm.ap.payment.popup.service.CustBankAcctPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(name = "거래처은행계좌 팝업 API", description = "거래처은행계좌 팝업에 대한 작업을 수행합니다.")
@RestController
@RequestMapping("/fcm/ap/payment/popup/cust-bank-acct")
@RequiredArgsConstructor
public class CustBankAcctPopupController {

    private final CustBankAcctPopupService service;

    /**
     * 거래처은행계좌 목록 조회
     */
    @Operation(summary = "거래처은행계좌 목록 조회", description = "거래처은행계좌 목록을 조회합니다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<CustBankAcctPopupListResponse>>> selectCustBankAcctList(
            @Valid @ModelAttribute CustBankAcctPopupSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectCustBankAcctList(request)));
    }
}

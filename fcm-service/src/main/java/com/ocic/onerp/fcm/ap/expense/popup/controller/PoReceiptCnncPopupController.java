/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PoReceiptCnncPopupController.java (fcm-service)
 * 설명        : PO/입고 연결 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.PoReceiptCnncPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.PoReceiptCnncPopupResponse;
import com.ocic.onerp.fcm.ap.expense.popup.service.PoReceiptCnncPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "PO/입고 연결 팝업", description = "PO/입고 연결 팝업 API")
@RestController
@RequestMapping("/fcm/ap/expense/popup/po-receipt-cnnc")
@RequiredArgsConstructor
public class PoReceiptCnncPopupController {

    private final PoReceiptCnncPopupService service;

    /**
     * 입고연결 목록 조회
     */
    @Operation(summary = "입고연결 목록 조회", description = "입고연결 할 대상 목록을 조회합니다.")
    @PostMapping("/receipt-list")
    public ResponseEntity<ApiResponse<List<PoReceiptCnncPopupResponse>>> selectRcptCnncList(
            @RequestBody PoReceiptCnncPopupSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectRcptCnncList(request)));
    }

    /**
     * PO연결 목록 조회
     */
    @Operation(summary = "PO연결 목록 조회", description = "PO연결 할 대상 목록을 조회합니다.")
    @PostMapping("/po-list")
    public ResponseEntity<ApiResponse<List<PoReceiptCnncPopupResponse>>> selectPoCnncList(
            @RequestBody PoReceiptCnncPopupSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectPoCnncList(request)));
    }

    /**
     * 공사연결 목록 조회
     */
    @Operation(summary = "공사연결 목록 조회", description = "공사연결 할 대상 목록을 조회합니다.")
    @PostMapping("/cnstrc-list")
    public ResponseEntity<ApiResponse<List<PoReceiptCnncPopupResponse>>> selectCnstrcCnncList(
            @RequestBody PoReceiptCnncPopupSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectCnstrcCnncList(request)));
    }

    /**
     * 외주 여부 조회
     */
    @Operation(summary = "외주 여부 조회", description = "거래처의 외주 여부를 조회합니다.")
    @PostMapping("/outsourcing-yn")
    public ResponseEntity<ApiResponse<String>> selectOutsourcingYn(
            @RequestBody PoReceiptCnncPopupSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectOutsourcingYn(request)));
    }

    /**
     * PO Match Type 조회
     */
    @Operation(summary = "PO Match Type 조회", description = "PO 번호를 통한 Match Type을 조회합니다.")
    @PostMapping("/po-type")
    public ResponseEntity<ApiResponse<String>> selectPoType(
            @RequestBody PoReceiptCnncPopupSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.selectPoType(request)));
    }
}

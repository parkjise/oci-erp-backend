/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessController.java
 * 설명        : 지급처리 관리 Controller
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentProcessSaveRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentProcessSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessDetailResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessHderResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessListResponse;
import com.ocic.onerp.fcm.ap.payment.service.PaymentProcessService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "지급처리 관리", description = "지급처리에 대한 작업을 수행합니다.")
@RestController
@RequestMapping("/fcm/ap/payment/process")
@RequiredArgsConstructor
public class PaymentProcessController {

    private final PaymentProcessService paymentProcessService;

    /**
     * 지급처리 목록 조회
     */
    @Operation(summary = "지급처리 목록 조회", description = "지급처리 목록을 조회합니다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<PaymentProcessListResponse>>> selectPaymentProcessList(
            @ModelAttribute PaymentProcessSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectPaymentProcessList(request)));
    }

    /**
     * 지급처리 헤더 조회
     */
    @Operation(summary = "지급처리 헤더 조회", description = "지급처리 헤더를 조회합니다.")
    @GetMapping("/header")
    public ResponseEntity<ApiResponse<PaymentProcessHderResponse>> selectPaymentProcessHder(
            @ModelAttribute PaymentProcessSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectPaymentProcessHder(request)));
    }

    /**
     * 지급처리 상세 목록 조회
     */
    @Operation(summary = "지급처리 상세 목록 조회", description = "지급처리 상세 목록을 조회합니다.")
    @GetMapping("/details")
    public ResponseEntity<ApiResponse<List<PaymentProcessDetailResponse>>> selectPaymentProcessDetailList(
            @ModelAttribute PaymentProcessSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectPaymentProcessDetailList(request)));
    }

    /**
     * 지급처리 헤더/상세 저장
     */
    @Operation(summary = "지급처리 헤더/상세 저장", description = "지급처리 헤더와 상세를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<String>> savePaymentProcessHderDetail(
            @RequestBody PaymentProcessSaveRequest request) {
        String paymentId = paymentProcessService.savePaymentProcessHderDetail(request);
        return ResponseEntity.ok(ApiResponse.success(paymentId));
    }

    /**
     * 지급처리 삭제
     */
    @Operation(summary = "지급처리 삭제", description = "지급처리 정보를 삭제합니다.")
    @PostMapping("/delete")
    public ResponseEntity<ApiResponse<Void>> deletePaymentProcessHderDetail(@RequestBody Map<String, Object> params) {
        paymentProcessService.deletePaymentProcessHderDetail(params);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 미지급 데이터 조회 (Unpaid Find)
     */
    @Operation(summary = "미지급 데이터 조회", description = "미지급 데이터를 조회합니다.")
    @GetMapping("/unpaid")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> selectUnpaidFind(
            @ModelAttribute PaymentProcessSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectUnpaidFind(request)));
    }

    @Operation(summary = "지급 그룹 계정 코드 조회", description = "지급 그룹 계정 코드를 조회합니다.")
    @GetMapping("/pay-group-acc-code")
    public ResponseEntity<ApiResponse<String>> selectGetPayGroupAccCde(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectGetPayGroupAccCde(params)));
    }

    @Operation(summary = "처리 부서 데이터 조회", description = "처리 부서 데이터를 조회합니다.")
    @GetMapping("/process-dept")
    public ResponseEntity<ApiResponse<Map<String, Object>>> selectPssnDeptData(
            @RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectPssnDeptData(params)));
    }

    @Operation(summary = "일련번호 카운트 조회", description = "일련번호 카운트를 조회합니다.")
    @GetMapping("/count-serial")
    public ResponseEntity<ApiResponse<Map<String, Object>>> selectCntSer(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectCntSer(params)));
    }

    @Operation(summary = "계정명 조회", description = "계정명을 조회합니다.")
    @GetMapping("/account-name")
    public ResponseEntity<ApiResponse<String>> selectAccName(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentProcessService.selectAccName(params)));
    }

    /**
     * 전표생성 (AP Payment Slip 생성)
     */
    @Operation(summary = "전표생성", description = "지급처리 전표를 생성합니다.")
    @PostMapping("/create-slip")
    public ResponseEntity<ApiResponse<Map<String, Object>>> createApPaySlip(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = paymentProcessService.createApPaySlip(params);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 전표삭제 (AP Payment Slip 삭제)
     */
    @Operation(summary = "전표삭제", description = "지급처리 전표를 삭제합니다.")
    @PostMapping("/delete-slip")
    public ResponseEntity<ApiResponse<Map<String, Object>>> deleteApPaySlip(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = paymentProcessService.deleteApPaySlip(params);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

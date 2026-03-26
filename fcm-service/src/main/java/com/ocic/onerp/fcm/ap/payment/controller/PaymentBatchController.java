/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchController.java
 * 설명        : 지급처리(일괄) 관리 Controller
 * 변경이력    :
 * - 2026.02.26 : LeeSangChan (최초 작성)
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
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchSaveRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchDetailResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchListResponse;
import com.ocic.onerp.fcm.ap.payment.service.PaymentBatchService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "지급처리(일괄) 관리", description = "지급처리(일괄)에 대한 작업을 수행합니다.")
@RestController
@RequestMapping("/fcm/ap/payment/batch")
@RequiredArgsConstructor
public class PaymentBatchController {

    private final PaymentBatchService paymentBatchService;

    /**
     * 지급처리(일괄) 목록 조회
     */
    @Operation(summary = "지급처리(일괄) 목록 조회", description = "지급처리(일괄) 목록을 조회합니다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<PaymentBatchListResponse>>> selectPaymentBatchInqireList(
            @ModelAttribute PaymentBatchSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.selectPaymentBatchInqireList(request)));
    }

    /**
     * 지급처리(일괄) 상세 목록 조회
     */
    @Operation(summary = "지급처리(일괄) 상세 목록 조회", description = "지급처리(일괄) 상세 목록을 조회합니다.")
    @GetMapping("/details")
    public ResponseEntity<ApiResponse<List<PaymentBatchDetailResponse>>> selectPaymentBatchDetailList(
            @ModelAttribute PaymentBatchSrchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.selectPaymentBatchDetailList(request)));
    }

    /**
     * 지급처리(일괄) 헤더 저장
     */
    @Operation(summary = "지급처리(일괄) 헤더 저장", description = "지급처리(일괄) 헤더를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> savePaymentBatchHder(
            @RequestBody PaymentBatchSaveRequest request) {
        paymentBatchService.savePaymentBatchHder(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 지급 배치 임시 데이터 생성
     */
    @Operation(summary = "지급 배치 임시 데이터 생성", description = "지급 배치 임시 데이터를 생성합니다.")
    @PostMapping("/temp")
    public ResponseEntity<ApiResponse<Map<String, Object>>> callCrtPaymentBatchT(
            @RequestBody Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.callCrtPaymentBatchT(params)));
    }

    /**
     * 지급 배치 임시 데이터 삭제
     */
    @Operation(summary = "지급 배치 임시 데이터 삭제", description = "지급 배치 임시 데이터를 삭제합니다.")
    @PostMapping("/temp/delete")
    public ResponseEntity<ApiResponse<Map<String, Object>>> callDelPaymentBatchT(
            @RequestBody Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.callDelPaymentBatchT(params)));
    }

    /**
     * 지급내역 삭제
     */
    @Operation(summary = "지급내역 삭제", description = "지급처리 내역을 삭제합니다.")
    @PostMapping("/delete-main")
    public ResponseEntity<ApiResponse<Void>> callDelApPayMain(
            @RequestBody Map<String, Object> params) {
        paymentBatchService.callDelApPayMain(params);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 지급 배치 확정 처리
     */
    @Operation(summary = "지급 배치 확정 처리", description = "지급 배치를 확정 처리합니다.")
    @PostMapping("/confirm")
    public ResponseEntity<ApiResponse<Map<String, Object>>> callCrtPaymentBatch(
            @RequestBody Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.callCrtPaymentBatch(params)));
    }

    /**
     * 사원 부서 코드 조회
     */
    @Operation(summary = "사원 부서 코드 조회", description = "사원의 부서 코드를 조회합니다.")
    @GetMapping("/dept-code")
    public ResponseEntity<ApiResponse<String>> getEmpDeptCode(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getEmpDeptCode(params)));
    }

    /**
     * 귀속 부서 조회
     */
    @Operation(summary = "귀속 부서 조회", description = "귀속 부서를 조회합니다.")
    @GetMapping("/pssn-dept")
    public ResponseEntity<ApiResponse<String>> getPssnDept(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getPssnDept(params)));
    }

    /**
     * DVS 코드 조회
     */
    @Operation(summary = "DVS 코드 조회", description = "DVS 코드를 조회합니다.")
    @GetMapping("/dvs-code")
    public ResponseEntity<ApiResponse<String>> getDvsCode(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getDvsCode(params)));
    }

    /**
     * 조직 코드 조회
     */
    @Operation(summary = "조직 코드 조회", description = "조직 코드를 조회합니다.")
    @GetMapping("/org-code")
    public ResponseEntity<ApiResponse<String>> getOrgCode(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getOrgCode(params)));
    }

    /**
     * 공통 코드 명 조회
     */
    @Operation(summary = "공통 코드 명 조회", description = "공통 코드 테이블에서 명칭을 조회합니다.")
    @GetMapping("/cmetc-name")
    public ResponseEntity<ApiResponse<String>> getCmetcName(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getCmetcName(params)));
    }

    /**
     * 계정 명 조회
     */
    @Operation(summary = "계정 명 조회", description = "계정 코드로 계정 명을 조회합니다.")
    @GetMapping("/acc-name")
    public ResponseEntity<ApiResponse<String>> getAccName(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getAccName(params)));
    }

    /**
     * 기본 은행 데이터 조회
     */
    @Operation(summary = "기본 은행 데이터 조회", description = "기본 설정된 은행 데이터를 조회합니다.")
    @GetMapping("/bank-default")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getCmbankData(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getCmbankData(params)));
    }

    /**
     * 지급 그룹 계정 코드 조회
     */
    @Operation(summary = "지급 그룹 계정 코드 조회", description = "지급 그룹에 해당하는 계정 코드를 조회합니다.")
    @GetMapping("/pay-group-acc")
    public ResponseEntity<ApiResponse<String>> getPayGroupAccCode(@RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getPayGroupAccCode(params)));
    }

    /**
     * 어음 번호 데이터 조회
     */
    @Operation(summary = "어음 번호 데이터 조회", description = "어음 번호 생성을 위한 카운트와 순번을 조회합니다.")
    @GetMapping("/note-num")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getCrtNoteNumData(
            @RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.getCrtNoteNumData(params)));
    }

    /**
     * 결재 승인 정보 조회
     */
    @Operation(summary = "결재 승인 정보 조회", description = "결재 승인을 위한 추가 정보를 조회합니다.")
    @GetMapping("/appr-info")
    public ResponseEntity<ApiResponse<Map<String, Object>>> selectApprConfmInfo(
            @RequestParam Map<String, Object> params) {
        return ResponseEntity.ok(ApiResponse.success(paymentBatchService.selectApprConfmInfo(params)));
    }
}

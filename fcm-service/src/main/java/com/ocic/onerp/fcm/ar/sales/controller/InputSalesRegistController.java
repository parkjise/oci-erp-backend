/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistController.java (fcm-service)
 * 설명        : 입력매출 등록 API 컨트롤러
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistCreditRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistCreditDeleteRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistSaveRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import com.ocic.onerp.fcm.ar.sales.service.InputSalesRegistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "입력매출 등록 API", description = "입력매출 등록(InputSalesRegist)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/sales")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class InputSalesRegistController {

    private final InputSalesRegistService inputSalesRegistService;

    /**
     * 매출 마스터 ID 시퀀스 조회 (신규 등록 시 사용)
     */
    @Operation(summary = "매출 마스터 ID 시퀀스 조회", description = "신규 매출 등록 시 사용할 매출 마스터 ID를 조회합니다.")
    @GetMapping("/selectInputSalesRegistSeq")
    public ResponseEntity<ApiResponse<Long>> selectSeq() {
        Long slsMstId = inputSalesRegistService.selectSlsMstId();
        return ResponseEntity.ok(ApiResponse.success(slsMstId));
    }

    /**
     * 매출 헤더+상세 통합 조회
     */
    @Operation(summary = "매출 헤더+상세 통합 조회", description = "매출 마스터 ID에 대한 헤더와 상세를 통합 조회합니다.")
    @GetMapping("/selectInputSalesRegistHeaderDetail")
    public ResponseEntity<ApiResponse<InputSalesRegistHeaderDetailResponse>> selectSalesHeaderDetail(
            @RequestParam("asSlsMstId") Long asSlsMstId,
            @RequestParam("asOfficeId") String asOfficeId,
            @RequestParam("asGCurr") String asGCurr,
            @RequestParam("asGCurrDeci") Integer asGCurrDeci,
            @RequestParam("asGCurrFormat") String asGCurrFormat) {
        InputSalesRegistHeaderDetailResponse result = inputSalesRegistService.selectSalesHeaderDetail(
                asSlsMstId, asOfficeId, asGCurr, asGCurrDeci, asGCurrFormat);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 매출 정보 저장 (헤더 + 상세)
     */
    @Operation(summary = "매출 정보 저장", description = "매출 헤더와 상세 정보를 저장(생성/수정/삭제)합니다.")
    @PostMapping("/saveInputSalesRegist")
    public ResponseEntity<ApiResponse<Long>> saveSales(
            @Valid @RequestBody InputSalesRegistSaveRequest request) {
        Long slsMstId = inputSalesRegistService.saveSales(request);
        return ResponseEntity.ok(ApiResponse.success(slsMstId, "매출 정보가 저장되었습니다."));
    }

    /**
     * 매출 확정
     */
    @Operation(summary = "매출 확정", description = "매출을 확정 처리합니다.")
    @PostMapping("/completeInputSalesRegist")
    public ResponseEntity<ApiResponse<Void>> completeSales(
            @RequestParam("slsMstId") Long slsMstId) {
        inputSalesRegistService.completeSales(slsMstId);
        return ResponseEntity.ok(ApiResponse.success(null, "매출이 확정되었습니다."));
    }

    /**
     * 매출 확정 취소
     */
    @Operation(summary = "매출 확정 취소", description = "매출 확정을 취소합니다.")
    @PostMapping("/uncompleteInputSalesRegist")
    public ResponseEntity<ApiResponse<Void>> unCompleteSales(
            @RequestParam("slsMstId") Long slsMstId) {
        inputSalesRegistService.unCompleteSales(slsMstId);
        return ResponseEntity.ok(ApiResponse.success(null, "매출 확정이 취소되었습니다."));
    }

    /**
     * 매출 복사
     */
    @Operation(summary = "매출 정보 복사", description = "기존 매출 정보를 바탕으로 새로운 매출을 생성합니다.")
    @PostMapping("/copyInputSalesRegist")
    public ResponseEntity<ApiResponse<InputSalesRegistCopyResponse>> copySales(
            @RequestParam("slsMstId") Long slsMstId,
            @RequestParam("glDate") String glDate) {
        InputSalesRegistCopyResponse result = inputSalesRegistService.copySales(slsMstId, glDate);
        return ResponseEntity.ok(ApiResponse.success(result, "매출이 복사되었습니다."));
    }

    /**
     * Credit (반품) 처리
     */
    @Operation(summary = "Credit 처리", description = "기존 매출을 Credit(반품) 처리합니다.")
    @PostMapping("/creditInputSalesRegist")
    public ResponseEntity<ApiResponse<InputSalesRegistCreditResponse>> processCreditSales(
            @Valid @RequestBody InputSalesRegistCreditRequest request) {
        InputSalesRegistCreditResponse result = inputSalesRegistService.processCreditSales(request);
        return ResponseEntity.ok(ApiResponse.success(result, "Credit 처리가 완료되었습니다."));
    }

    /**
     * Credit 삭제
     */
    @Operation(summary = "Credit 삭제", description = "Credit 처리된 매출을 삭제합니다.")
    @PostMapping("/deleteInputSalesRegistCredit")
    public ResponseEntity<ApiResponse<Void>> deleteCredit(
            @Valid @RequestBody InputSalesRegistCreditDeleteRequest request) {
        inputSalesRegistService.deleteCredit(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Credit 삭제가 완료되었습니다."));
    }

    /**
     * Credit 가능 금액 조회
     */
    @Operation(summary = "Credit 가능 금액 조회", description = "Credit 처리 가능한 금액을 조회합니다.")
    @GetMapping("/selectInputSalesRegistCreditAvailable")
    public ResponseEntity<ApiResponse<InputSalesRegistCreditAvailableResponse>> selectCreditAvailableAmount(
            @RequestParam("asOldSlsMstId") Long asOldSlsMstId) {
        InputSalesRegistCreditAvailableResponse result = inputSalesRegistService.selectCreditAvailableAmount(asOldSlsMstId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 전자결재 조회
     */
    @Operation(summary = "전자결재 조회", description = "매출 전자결재 정보를 조회합니다.")
    @GetMapping("/selectInputSalesRegistApprovalList")
    public ResponseEntity<ApiResponse<List<InputSalesRegistApprovalResponse>>> selectApprovalList(
            @RequestParam("asSlsMstId") Long asSlsMstId) {
        List<InputSalesRegistApprovalResponse> result = inputSalesRegistService.selectApprovalList(asSlsMstId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 매출처 관련 정보 조회 (AS-IS: selectCustnoEtc)
     */
    @Operation(summary = "매출처 관련 정보 조회", description = "매출처 선택 시 관련 정보를 조회합니다.")
    @GetMapping("/selectInputSalesRegistCustomerInfo")
    public ResponseEntity<ApiResponse<CustomerInfoResponse>> selectCustomerInfo(
            @RequestParam("asCustno") String asCustno,
            @RequestParam("asOfficeId") String asOfficeId,
            @RequestParam("asGldate") String asGldate) {
        CustomerInfoResponse result = inputSalesRegistService.selectCustomerInfo(asCustno, asOfficeId, asGldate);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수금예정일 조회
     */
    @Operation(summary = "수금예정일 조회", description = "결제조건에 따른 수금예정일을 조회합니다.")
    @GetMapping("/selectInputSalesRegistDueDate")
    public ResponseEntity<ApiResponse<String>> selectDueDate(
            @RequestParam("asPaymentTerms") String asPaymentTerms,
            @RequestParam("asGldate") String asGldate,
            @RequestParam("asOfficeId") String asOfficeId) {
        String dueDate = inputSalesRegistService.selectDueDate(asPaymentTerms, asGldate, asOfficeId);
        return ResponseEntity.ok(ApiResponse.success(dueDate));
    }

    /**
     * 영업부서 관련 정보 조회 (AS-IS: selectSalesDeptEtc)
     */
    @Operation(summary = "영업부서 관련 정보 조회", description = "영업부서 선택 시 관련 정보를 조회합니다.")
    @GetMapping("/selectInputSalesRegistSalesDeptInfo")
    public ResponseEntity<ApiResponse<SalesDeptInfoResponse>> selectSalesDeptInfo(
            @RequestParam("asUserDept") String asUserDept,
            @RequestParam("asOfficeId") String asOfficeId) {
        SalesDeptInfoResponse result = inputSalesRegistService.selectSalesDeptInfo(asUserDept, asOfficeId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 종사업장 정보 조회 (AS-IS: selectDisposalOrgId)
     */
    @Operation(summary = "종사업장 정보 조회", description = "종사업장 관련 정보를 조회합니다.")
    @GetMapping("/selectInputSalesRegistDisposalOrgInfo")
    public ResponseEntity<ApiResponse<DisposalOrgInfoResponse>> selectDisposalOrgInfo(
            @RequestParam("asDisposalOrgId") String asDisposalOrgId,
            @RequestParam("asOfficeId") String asOfficeId) {
        DisposalOrgInfoResponse result = inputSalesRegistService.selectDisposalOrgInfo(asDisposalOrgId, asOfficeId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 영업사원 조직 구분 조회
     */
    @Operation(summary = "영업사원 조직 구분 조회", description = "영업사원의 조직 구분 정보를 조회합니다.")
    @GetMapping("/selectInputSalesRegistSalesPersonOrgDvs")
    public ResponseEntity<ApiResponse<SalesPersonOrgDvsResponse>> selectSalesPersonOrgDvs(
            @RequestParam("asSalesDept") String asSalesDept,
            @RequestParam("asOfficeId") String asOfficeId) {
        SalesPersonOrgDvsResponse result = inputSalesRegistService.selectSalesPersonOrgDvs(asSalesDept, asOfficeId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 부가세 정보 조회 (AS-IS: selectVat)
     */
    @Operation(summary = "부가세 정보 조회", description = "부가세 코드에 대한 정보를 조회합니다.")
    @GetMapping("/selectInputSalesRegistVatInfo")
    public ResponseEntity<ApiResponse<VatInfoResponse>> selectVatInfo(
            @RequestParam("asVatCode") String asVatCode,
            @RequestParam("asOfficeId") String asOfficeId) {
        VatInfoResponse result = inputSalesRegistService.selectVatInfo(asVatCode, asOfficeId);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 회계전표 생성
     */
    @Operation(summary = "회계전표 생성", description = "매출 확정 시 회계전표를 생성합니다.")
    @PostMapping("/createInputSalesRegistAccountingSlip")
    public ResponseEntity<ApiResponse<InputSalesRegistAccountingSlipResponse>> createAccountingSlip(
            @RequestParam("slsMstId") Long slsMstId) {
        Long slpHeaderId = inputSalesRegistService.createAccountingSlip(slsMstId);

        InputSalesRegistAccountingSlipResponse result = new InputSalesRegistAccountingSlipResponse();
        result.setSlpHeaderId(slpHeaderId);
        result.setMessage("회계전표가 성공적으로 생성되었습니다.");

        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

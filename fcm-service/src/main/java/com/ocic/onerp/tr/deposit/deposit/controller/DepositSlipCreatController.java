/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DepositSlipCreatController.java
 * 설명        : 입금전표 입력 API 컨트롤러
 * AS-IS Ref   : PowerBuilder W_TR_BA203E0
 * 변경이력    :
 * - 2026.03.09 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.controller;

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
import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipCreateRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipDeleteRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.DepositSlipResponse;
import com.ocic.onerp.tr.deposit.deposit.service.DepositSlipCreatService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 입금전표 입력 API 컨트롤러
 */
@Tag(name = "입금전표 입력 API", description = "입금전표 생성/취소 및 관련 조회 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/deposit/deposit")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class DepositSlipCreatController {

    private final DepositSlipCreatService depositSlipCreatService;

    /**
     * 목록 조회 (전표생성/취소 모드별)
     */
    @Operation(summary = "목록 조회", description = "glgu 값에 따라 전표생성 대상(Y) 또는 전표취소 대상(N) 목록을 조회합니다.")
    @GetMapping("/selectDepositSlipCreatList")
    public ResponseEntity<ApiResponse<List<DepositSlipResponse>>> selectDepositSlipCreatList(
            @Valid @ModelAttribute DepositSlipSearchRequest request) {
        List<DepositSlipResponse> result = depositSlipCreatService.selectList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수정 저장 (입금은행 관련 필드)
     */
    @Operation(summary = "수정 저장", description = "입금은행 관련 필드(은행코드, 은행명, 계좌번호, 계좌명, 계정)를 수정 저장합니다.")
    @PostMapping("/saveDepositSlipCreat")
    public ResponseEntity<ApiResponse<Void>> saveDepositSlipCreat(
            @Valid @RequestBody DepositSlipSaveRequest request) {
        depositSlipCreatService.save(request);
        return ResponseEntity.ok(ApiResponse.success(null, "저장되었습니다."));
    }

    /**
     * 입금전표 생성
     */
    @Operation(summary = "입금전표 생성", description = "GL_INTERFACE를 통해 입금전표를 생성합니다.")
    @PostMapping("/createDepositSlipCreatSlip")
    public ResponseEntity<ApiResponse<Void>> createDepositSlipCreatSlip(
            @Valid @RequestBody DepositSlipCreateRequest request) {
        depositSlipCreatService.createSlip(request.getDepositId(), request.getOfficeId());
        return ResponseEntity.ok(ApiResponse.success(null, "전표가 생성되었습니다."));
    }

    /**
     * 입금전표 삭제
     */
    @Operation(summary = "입금전표 삭제", description = "생성된 입금전표를 삭제합니다. 전기된 전표는 삭제할 수 없습니다.")
    @PostMapping("/deleteDepositSlipCreatSlip")
    public ResponseEntity<ApiResponse<Void>> deleteDepositSlipCreatSlip(
            @Valid @RequestBody DepositSlipDeleteRequest request) {
        depositSlipCreatService.deleteSlip(request.getDepositId());
        return ResponseEntity.ok(ApiResponse.success(null, "전표가 삭제되었습니다."));
    }

    /**
     * CMBANK 계좌 정보 조회 (공통: 입금전표/출금전표/수익률재계산 공유)
     */
    @Operation(summary = "계좌 정보 조회", description = "계좌 선택 시 계좌번호, 통화, 계정코드를 조회합니다.")
    @GetMapping("/selectBankAccountInfo")
    public ResponseEntity<ApiResponse<Map<String, Object>>> selectBankAccountInfo(
            @Parameter(description = "회사 ID") @RequestParam String officeId,
            @Parameter(description = "계좌명") @RequestParam String accNbrName) {
        Map<String, Object> result = depositSlipCreatService.selectBankAccountInfo(officeId, accNbrName);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 상품구분 목록 조회 - 금융기관별 (공통: 입금전표/출금전표/수익률재계산 공유)
     */
    @Operation(summary = "상품구분 목록 조회", description = "금융기관별 CMBANK 상품구분(BK_GUBUN) 목록을 조회합니다.")
    @GetMapping("/selectBkGubunList")
    public ResponseEntity<ApiResponse<List<String>>> selectBkGubunList(
            @Parameter(description = "회사 ID") @RequestParam String officeId,
            @Parameter(description = "은행코드") @RequestParam String bankCode) {
        List<String> result = depositSlipCreatService.selectBkGubunList(officeId, bankCode);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

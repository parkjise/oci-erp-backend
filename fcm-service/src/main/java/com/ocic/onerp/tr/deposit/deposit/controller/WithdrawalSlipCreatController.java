/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WithdrawalSlipCreatController.java
 * 설명        : 출금전표 입력 API 컨트롤러
 * AS-IS Ref   : PowerBuilder W_TR_BA205E0
 * 변경이력    :
 * - 2026.03.13 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipCreateRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipDeleteRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.WithdrawalSlipResponse;
import com.ocic.onerp.tr.deposit.deposit.service.WithdrawalSlipCreatService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 출금전표 입력 API 컨트롤러
 */
@Tag(name = "출금전표 입력 API", description = "출금전표 생성/취소 및 관련 조회 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/deposit/deposit")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class WithdrawalSlipCreatController {

    private final WithdrawalSlipCreatService withdrawalSlipCreatService;

    /**
     * 목록 조회 (전표생성/취소 모드별)
     */
    @Operation(summary = "출금전표 목록 조회", description = "glgu 값에 따라 전표생성 대상(Y) 또는 전표취소 대상(N) 목록을 조회합니다.")
    @GetMapping("/selectWithdrawalSlipCreatList")
    public ResponseEntity<ApiResponse<List<WithdrawalSlipResponse>>> selectWithdrawalSlipCreatList(
            @Valid @ModelAttribute WithdrawalSlipSearchRequest request) {
        List<WithdrawalSlipResponse> result = withdrawalSlipCreatService.selectList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수정 저장 (출금은행 관련 필드)
     */
    @Operation(summary = "출금전표 수정 저장", description = "출금은행 관련 필드(은행코드, 은행명, 계좌번호, 계좌명, 계정)를 수정 저장합니다.")
    @PostMapping("/saveWithdrawalSlipCreat")
    public ResponseEntity<ApiResponse<Void>> saveWithdrawalSlipCreat(
            @Valid @RequestBody WithdrawalSlipSaveRequest request) {
        withdrawalSlipCreatService.save(request);
        return ResponseEntity.ok(ApiResponse.success(null, "저장되었습니다."));
    }

    /**
     * 출금전표 생성
     */
    @Operation(summary = "출금전표 생성", description = "GL_INTERFACE를 통해 출금전표를 생성합니다. 최대 6개 GL 라인(보통예금/정기예금/이자/법인세/지방세/환차손익)을 생성합니다.")
    @PostMapping("/createWithdrawalSlipCreatSlip")
    public ResponseEntity<ApiResponse<Void>> createWithdrawalSlipCreatSlip(
            @Valid @RequestBody WithdrawalSlipCreateRequest request) {
        withdrawalSlipCreatService.createSlip(request.getDepositId(), request.getOfficeId());
        return ResponseEntity.ok(ApiResponse.success(null, "전표가 생성되었습니다."));
    }

    /**
     * 출금전표 삭제
     */
    @Operation(summary = "출금전표 삭제", description = "생성된 출금전표를 삭제합니다. 전기된 전표는 삭제할 수 없습니다. 삭제 시 complete_yn이 'N'으로 리셋됩니다.")
    @PostMapping("/deleteWithdrawalSlipCreatSlip")
    public ResponseEntity<ApiResponse<Void>> deleteWithdrawalSlipCreatSlip(
            @Valid @RequestBody WithdrawalSlipDeleteRequest request) {
        withdrawalSlipCreatService.deleteSlip(request.getDepositId());
        return ResponseEntity.ok(ApiResponse.success(null, "전표가 삭제되었습니다."));
    }
}

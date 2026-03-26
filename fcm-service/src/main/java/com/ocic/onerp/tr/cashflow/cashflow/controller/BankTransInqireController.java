package com.ocic.onerp.tr.cashflow.cashflow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.cashflow.cashflow.dto.request.BankTransInqireSrchRequest;
import com.ocic.onerp.tr.cashflow.cashflow.dto.response.BankTransInqireListResponse;
import com.ocic.onerp.tr.cashflow.cashflow.service.BankTransInqireService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankTransInqireController.java (fcm-service)
 * 설명        : 은행거래내역 조회 API 컨트롤러
 * 변경이력    :
 * - 2026.03.11 : LeeSangChan (최초 작성)
 */
@Tag(name = "은행거래내역 조회 API", description = "은행거래내역 조회에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/cashflow/cashflow/bank-trans-inqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class BankTransInqireController {

    private final BankTransInqireService bankTransInqireService;

    /**
     * 은행거래내역 조회
     */
    @Operation(summary = "은행거래내역 조회", description = "검색조건에 맞는 은행거래내역 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<BankTransInqireListResponse>>> selectBankTransInqireList(
            @Valid @RequestBody BankTransInqireSrchRequest request) {
        
        List<BankTransInqireListResponse> result = bankTransInqireService.selectBankTransInqireList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

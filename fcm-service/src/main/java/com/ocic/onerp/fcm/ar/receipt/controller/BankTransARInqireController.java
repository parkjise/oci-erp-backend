package com.ocic.onerp.fcm.ar.receipt.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.response.BankTransARInqireResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.request.BankTransARInqireRequest;
import com.ocic.onerp.fcm.ar.receipt.service.BankTransARInqireService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "은행거래내역 조회", description = "은행거래내역 조회")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/BankTransARInqire")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class BankTransARInqireController {

    private final BankTransARInqireService bankTransARInqireService;

    /** 은행거래내역 리스트 조회 */
    @Operation(summary = "은행거래내역 리스트 조회", description = "은행거래 내역 목록을 조회함.")
    @GetMapping("/selectBankTransARInqire")
    public ResponseEntity<ApiResponse<List<BankTransARInqireResponse>>> selectBankTransARInqireList(
            @Valid @ModelAttribute BankTransARInqireRequest request){
        List<BankTransARInqireResponse> result = bankTransARInqireService.selectBankTransARInqireList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

}

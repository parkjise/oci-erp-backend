package com.ocic.onerp.tr.settlement.slip.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCancelRequest;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatSaveRequest;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatSrchRequest;
import com.ocic.onerp.tr.settlement.slip.service.LqdtyTrnsferSlipCreatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 프로젝트 명  : ONERP
 * 파일 명     : LqdtyTrnsferSlipCreatController.java (fcm-service)
 * 설명        : 유동성대체전표 입력 API 컨트롤러
 * 변경이력    :
 * - 2026.03.11 : LeeSangChan (최초 작성)
 */
@Tag(name = "유동성대체전표 입력 API", description = "유동성대체전표 입력(예적금 이자전표 입력)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/settlement/slip/lqdty-trnsfer-slip-creat")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class LqdtyTrnsferSlipCreatController {

    private final LqdtyTrnsferSlipCreatService lqdtyTrnsferSlipCreatService;

    /**
     * 유동성대체전표 생성 목록 조회 / 유동성대체전표 취소 목록 조회
     */
    @Operation(summary = "유동성대체전표 목록 조회", description = "검색조건에 맞는 유동성대체전표 목록을 조회합니다. (전표생성/전표취소 타겟에 따라 동적 반환)")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<Map<String, Object>>> selectLqdtyTrnsferSlipCreatList(
            @Valid @RequestBody LqdtyTrnsferSlipCreatSrchRequest request) {
        
        Map<String, Object> result = lqdtyTrnsferSlipCreatService.selectLqdtyTrnsferSlipCreatList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 유동성대체전표 생성 (Adj 일괄 등록 및 전표 생성)
     */
    @Operation(summary = "유동성대체전표 생성", description = "유동성대체전표 조정 내역을 등록하고 전표를 생성합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> createLqdtyTrnsferSlip(
            @Valid @RequestBody LqdtyTrnsferSlipCreatSaveRequest request) {
        
        lqdtyTrnsferSlipCreatService.createLqdtyTrnsferSlip(request);
        return ResponseEntity.ok(ApiResponse.success(null, "데이타생성이 완료되었습니다!"));
    }

    /**
     * 유동성대체전표 삭제 (전표 취소)
     */
    @Operation(summary = "유동성대체전표 삭제", description = "유동성대체전표 생성 내역을 취소(삭제)합니다.")
    @PostMapping("/cancel")
    public ResponseEntity<ApiResponse<Void>> cancelLqdtyTrnsferSlip(
            @Valid @RequestBody LqdtyTrnsferSlipCancelRequest request) {
        
        lqdtyTrnsferSlipCreatService.cancelLqdtyTrnsferSlip(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * Reverse 하지 않은 유동성대체 전표내역(Adj) 삭제
     */
    @Operation(summary = "유동성대체전표 Adj 내역 삭제", description = "Reverse 하지 않은 유동성대체 전표내역(Adj)을 삭제합니다.")
    @PostMapping("/delete-adj")
    public ResponseEntity<ApiResponse<Void>> deleteAdj(
            @Valid @RequestBody LqdtyTrnsferSlipCreatSrchRequest request) {
        
        lqdtyTrnsferSlipCreatService.deleteAdj(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

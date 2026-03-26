/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupController.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 API 컨트롤러
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.FeeMdatRegistPopupResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.service.FeeMdatRegistPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "수수료/조정 등록 팝업 API", description = "수수료/조정 등록(FeeMdatRegistPopup)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ar/receipt/popup/fee-mdat-regist")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class FeeMdatRegistPopupController {

    private final FeeMdatRegistPopupService feeMdatRegistPopupService;

    /**
     * 수수료/조정 목록 조회
     */
    @Operation(summary = "수수료/조정 목록 조회", description = "수금 ID에 해당하는 수수료/조정 목록을 조회합니다.")
    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<FeeMdatRegistPopupResponse>>> selectFeeMdatRegistList(
            @Valid @RequestBody FeeMdatRegistPopupSearchRequest request) {
        List<FeeMdatRegistPopupResponse> result = feeMdatRegistPopupService.selectFeeMdatRegistList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 수수료/조정 목록 저장
     */
    @Operation(summary = "수수료/조정 목록 저장", description = "수수료/조정 등록(FeeMdatRegistPopup)에 대한 저장(생성/수정/삭제) 작업을 수행합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> saveFeeMdatRegistList(
            @Valid @RequestBody com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupSaveRequest request) {
        feeMdatRegistPopupService.saveFeeMdatRegistList(request);
        return ResponseEntity.ok(ApiResponse.success(null, "저장되었습니다."));
    }

    /**
     * 수수료/조정 초기값 조회 (매출마스터 정보)
     */
    @Operation(summary = "수수료/조정 초기값 조회", description = "매출 마스터 ID를 기반으로 수수료/조정 등록 시 필요한 초기 데이터를 조회합니다.")
    @PostMapping("/default")
    public ResponseEntity<ApiResponse<com.ocic.onerp.fcm.ar.receipt.popup.dto.response.FeeMdatRegistPopupDefaultResponse>> selectFeeMdatRegistDefault(
            @Valid @RequestBody com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupDefaultRequest request) {
        com.ocic.onerp.fcm.ar.receipt.popup.dto.response.FeeMdatRegistPopupDefaultResponse result = feeMdatRegistPopupService
                .selectFeeMdatRegistDefault(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

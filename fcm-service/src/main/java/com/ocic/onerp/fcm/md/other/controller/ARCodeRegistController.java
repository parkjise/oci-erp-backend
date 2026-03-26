/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistController.java
 * 설명        : 코드등록 API 컨트롤러
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.md.other.dto.request.ARCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.ARCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.request.ArCodeInqirePopupSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.ARCodeRegistDetailResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ARCodeRegistHeaderResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ArCodeInqirePopupListResponse;
import com.ocic.onerp.fcm.md.other.service.ARCodeRegistService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "코드등록", description = "코드등록 API")
@RequestMapping("/fcm/md/other/ARCodeRegist")
public class ARCodeRegistController {

    private final ARCodeRegistService arCodeRegistService;

    /**
     * 코드등록 헤더 목록 조회
     * AS-IS: /ar/aa/ARAA114E0/selectListHeader
     */
    @Operation(summary = "코드등록 헤더 목록 조회", description = "코드등록 헤더 목록을 조회합니다.")
    @PostMapping("/selectListHeader")
    public ResponseEntity<ApiResponse<List<ARCodeRegistHeaderResponse>>> selectListHeader(
            @Valid @RequestBody ARCodeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(arCodeRegistService.selectListHeader(request))
        );
    }

    /**
     * 코드등록 상세 목록 조회
     * AS-IS: /ar/aa/ARAA114E0/selectListDetail
     */
    @Operation(summary = "코드등록 상세 목록 조회", description = "코드등록 상세 목록을 조회합니다.")
    @PostMapping("/selectListDetail")
    public ResponseEntity<ApiResponse<List<ARCodeRegistDetailResponse>>> selectListDetail(
            @Valid @RequestBody ARCodeRegistSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(arCodeRegistService.selectListDetail(request))
        );
    }

    /**
     * 코드등록 저장
     * AS-IS: /ar/aa/ARAA114E0/saveHeader
     */
    @Operation(summary = "코드등록 저장", description = "코드등록 정보를 저장합니다 (생성/수정/삭제).")
    @PostMapping("/saveHeader")
    public ResponseEntity<ApiResponse<Void>> saveHeader(
            HttpServletRequest req,
            @Valid @RequestBody ARCodeRegistSaveRequest request) {
        arCodeRegistService.saveHeader(req, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * AR 코드 조회 팝업 목록 조회
     * AS-IS: /pop/fcm/selectArEtcList
     */
    @Operation(summary = "AR 코드 조회 팝업 목록 조회", description = "AR 코드 조회 팝업 목록을 조회합니다.")
    @PostMapping("/selectArCodeInqirePopupList")
    public ResponseEntity<ApiResponse<List<ArCodeInqirePopupListResponse>>> selectArCodeInqirePopupList(
            @Valid @RequestBody ArCodeInqirePopupSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(arCodeRegistService.selectArCodeInqirePopupList(request))
        );
    }
}


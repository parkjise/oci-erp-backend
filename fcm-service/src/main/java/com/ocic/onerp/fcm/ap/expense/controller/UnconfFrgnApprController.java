/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnconfFrgnApprController.java (fcm-service)
 * 설명        : 미확정외화채무 승인 API 컨트롤러
 * 변경이력    :
 * - 2026.02.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.ap.expense.dto.request.UnconfFrgnApprSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.UnconfFrgnApprListResponse;
import com.ocic.onerp.fcm.ap.expense.service.UnconfFrgnApprService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "미확정외화채무 승인 API", description = "미확정외화채무 승인에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/ap/expense/unconf-frgn-appr")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class UnconfFrgnApprController {

    private final UnconfFrgnApprService unconfFrgnApprService;

    /**
     * 미확정외화채무 승인 목록 조회
     */
    @Operation(summary = "미확정외화채무 승인 목록 조회", description = "검색조건에 맞는 미확정외화채무 승인 목록을 조회합니다.")
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<UnconfFrgnApprListResponse>>> selectUnconfFrgnApprList(
            @Valid @ModelAttribute UnconfFrgnApprSrchRequest request) {
        List<UnconfFrgnApprListResponse> result = unconfFrgnApprService
                .selectUnconfFrgnApprList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    /**
     * 미확정외화채무 승인 처리
     */
    @Operation(summary = "미확정외화채무 승인 처리", description = "선택된 미확정외화채무 항목들을 승인 처리합니다.")
    @PostMapping("/approve")
    public ResponseEntity<ApiResponse<Void>> approveUnconfFrgnAppr(
            @Valid @RequestBody List<UnconfFrgnApprListResponse> requestList) {
        unconfFrgnApprService.approveUnconfFrgnAppr(requestList);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

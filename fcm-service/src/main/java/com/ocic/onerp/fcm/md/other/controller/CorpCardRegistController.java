/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardRegistController.java
 * 설명        : 법인카드등록 API 컨트롤러
 * 변경이력    :
 * - 2026-01-06 : 박지연 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;

import com.ocic.onerp.fcm.md.other.dto.request.CorpCardRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.CorpCardRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.CorpCardRegistListResponse;
import com.ocic.onerp.fcm.md.other.service.CorpCardRegistService;
import jakarta.validation.Valid;
import jakarta.servlet.http.HttpServletRequest;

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
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/fcm/md/other/CorpCardRegist")
@Tag(name = "법인카드등록 API", description = "법인카드등록에 대한 작업을 수행합니다.")
public class CorpCardRegistController {

    private final CorpCardRegistService corpCardRegistService;

    /**
     * 법인카드등록 목록 조회
     */
    @Operation(summary = "법인카드등록 목록 조회", description = "검색 조건에 맞는 법인카드등록 목록을 조회합니다.")
    @PostMapping("/selectCorpCardList")
    public ResponseEntity<ApiResponse<List<CorpCardRegistListResponse>>> selectCorpCardList(
            @Valid @RequestBody CorpCardRegistSrchRequest request) {
        List<CorpCardRegistListResponse> result = corpCardRegistService.selectCorpCardList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
    /**
     * 법인카드 중복 체크
     */
    @Operation(summary = "법인카드 중복 체크", description = "카드번호(등) 기준으로 중복 여부를 확인합니다.")
    @PostMapping("/checkDuplication")
    public ResponseEntity<ApiResponse<Integer>> checkDuplication(
            @Valid @RequestBody CorpCardRegistSrchRequest request) {

        int cnt = corpCardRegistService.checkDuplication(request);
        return ResponseEntity.ok(ApiResponse.success(cnt));
    }

    /**
     * 법인카드 저장 (생성 / 수정 / 삭제)
     */
    @Operation(summary = "법인카드등록 저장", description = "법인카드등록 데이터를 저장(생성/수정/삭제)합니다.")
    @PostMapping("/saveCorpCard")
    public ResponseEntity<ApiResponse<Void>> saveCorpCard(
            HttpServletRequest httpServletRequest,
            @Valid @RequestBody CorpCardRegistSaveRequest request) {

        corpCardRegistService.saveCorpCard(httpServletRequest, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

}

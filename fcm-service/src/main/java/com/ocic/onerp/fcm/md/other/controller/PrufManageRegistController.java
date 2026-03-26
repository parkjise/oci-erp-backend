/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrufManageRegistController.java
 * 설명        : 증빙관리등록 API 컨트롤러
 * 변경이력    :
 * - 2026-01-16 : 박지연 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.controller;

import com.ocic.onerp.common.response.ApiResponse;

import com.ocic.onerp.fcm.md.other.dto.request.DeleteMenuRequest;
import com.ocic.onerp.fcm.md.other.dto.request.GetRoleValidRequest;
import com.ocic.onerp.fcm.md.other.dto.request.InsertMenuRequest;
import com.ocic.onerp.fcm.md.other.dto.request.MoveTreeRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctListRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctMenuRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageTrvSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.WagOptionListSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.WagOptionListSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.DeleteMenuResponse;
import com.ocic.onerp.fcm.md.other.dto.response.GetRoleValidResponse;
import com.ocic.onerp.fcm.md.other.dto.response.InsertMenuResponse;
import com.ocic.onerp.fcm.md.other.dto.response.MoveTreeResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageAcctListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageAcctMenuResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageTrvListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.WagOptionListResponse;
import com.ocic.onerp.fcm.md.other.service.PrufManageRegistService;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageTrvSrchRequest;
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
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/fcm/md/other/PrufManageRegist")
@Tag(name = "증빙관리등록 API", description = "증빙관리등록에 대한 작업을 수행합니다.")
public class PrufManageRegistController {

    private final PrufManageRegistService prufManageRegistService;
    /**
     * 증빙계정 메인 조회
     */
    @Operation(summary = "증빙계정 상세 조회")
    @PostMapping("/selectListAcct")
    public ResponseEntity<ApiResponse<List<PrufManageAcctListResponse>>> selectListAcct(
            @RequestBody PrufManageAcctListRequest request
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(prufManageRegistService.selectListAcct(request))
        );
    }
    /**
     * 증빙계정 트리 조회
     */
    @Operation(summary = "증빙계정 메뉴트리 조회")
    @PostMapping("/selectListAcctMenu")
    public ResponseEntity<ApiResponse<List<PrufManageAcctMenuResponse>>> selectListAcctMenu(
            @RequestBody PrufManageAcctMenuRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.success( prufManageRegistService.selectListAcctMenu(request)));
    }
    /**
     * 출장비 목록 조회
     */
    @Operation(summary = "출장비 목록 조회", description = "출장비 목록을 조회합니다.")
    @PostMapping("/selectTrvList")
    public ResponseEntity<ApiResponse<List<PrufManageTrvListResponse>>> selectTrvList(
            @Valid @RequestBody PrufManageTrvSrchRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.success(prufManageRegistService.selectTrvList(request)));
    }

    /**
     * 출장비 메인 저장
     * (AS-IS: /ac/ac/ACAC112E0/saveWag, dlt_wag + auditInfo)
     */
    @Operation(summary = "출장비등록 저장", description = "출장비등록 메인 데이터를 저장합니다.")
    @PostMapping("/saveWag")
    public ResponseEntity<ApiResponse<Void>> saveWag(
            HttpServletRequest httpServletRequest,
            @Valid @RequestBody PrufManageTrvSaveRequest request) {

        prufManageRegistService.savePrufManageTrv(httpServletRequest, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 출장비 추가항목 목록 조회
     * AS-IS: /pop/fcm/selectWagOptionList
     */
    @Operation(summary = "출장비 추가항목 목록 조회", description = "출장비 추가항목 목록을 조회합니다.")
    @PostMapping("/selectWagOptionList")
    public ResponseEntity<ApiResponse<List<WagOptionListResponse>>> selectWagOptionList(
            @Valid @RequestBody WagOptionListSrchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(prufManageRegistService.selectWagOptionList(request))
        );
    }

    /**
     * 출장비 추가항목 저장 (생성/수정/삭제)
     * AS-IS: /pop/fcm/saveWagOptionList
     */
    @Operation(summary = "출장비 추가항목 저장", description = "출장비 추가항목 데이터를 저장합니다.")
    @PostMapping("/saveWagOptionList")
    public ResponseEntity<ApiResponse<Void>> saveWagOptionList(
            HttpServletRequest httpServletRequest,
            @Valid @RequestBody WagOptionListSaveRequest request) {

        prufManageRegistService.saveWagOptionList(httpServletRequest, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 운영담당자 권한 여부 조회
     * AS-IS: /ac/ac/ACAC112E0/getRoleValid
     */
    @Operation(summary = "운영담당자 권한 여부 조회", description = "운영담당자 권한 여부를 조회합니다.")
    @PostMapping("/getRoleValid")
    public ResponseEntity<ApiResponse<GetRoleValidResponse>> getRoleValid(
            @Valid @RequestBody GetRoleValidRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(prufManageRegistService.getRoleValid(request))
        );
    }

    /**
     * 증빙계정 트리 이동
     * AS-IS: /ac/ac/ACAC112E0/moveTree
     */
    @Operation(summary = "증빙계정 트리 이동", description = "증빙계정 트리 구조를 이동합니다.")
    @PostMapping("/moveTree")
    public ResponseEntity<ApiResponse<MoveTreeResponse>> moveTree(
            @Valid @RequestBody MoveTreeRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(prufManageRegistService.moveTree(request))
        );
    }

    /**
     * 증빙계정 저장 (생성/수정/삭제)
     * AS-IS: /ac/ac/ACAC112E0/saveAccount
     */
    @Operation(summary = "증빙계정 저장", description = "증빙계정 데이터를 저장합니다.")
    @PostMapping("/saveAccount")
    public ResponseEntity<ApiResponse<Void>> saveAccount(
            HttpServletRequest httpServletRequest,
            @Valid @RequestBody PrufManageAcctSaveRequest request) {

        prufManageRegistService.saveAccount(httpServletRequest, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    /**
     * 증빙계정 메뉴 추가
     * AS-IS: /ac/ac/ACAC112E0/insertMenu
     */
    @Operation(summary = "증빙계정 메뉴 추가", description = "증빙계정 메뉴를 추가합니다.")
    @PostMapping("/insertMenu")
    public ResponseEntity<ApiResponse<InsertMenuResponse>> insertMenu(
            @Valid @RequestBody InsertMenuRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(prufManageRegistService.insertMenu(request))
        );
    }

    /**
     * 증빙계정 메뉴 삭제
     * AS-IS: /ac/ac/ACAC112E0/deleteMenu
     */
    @Operation(summary = "증빙계정 메뉴 삭제", description = "증빙계정 메뉴를 삭제합니다.")
    @PostMapping("/deleteMenu")
    public ResponseEntity<ApiResponse<DeleteMenuResponse>> deleteMenu(
            @Valid @RequestBody DeleteMenuRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(prufManageRegistService.deleteMenu(request))
        );
    }
}

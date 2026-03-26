package com.ocic.onerp.tr.notes.notesreceivable.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistLeftResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistRightResponse;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistRightSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistSaveRequest;
import com.ocic.onerp.tr.notes.notesreceivable.dto.DshnrRepayRegistSearchRequest;
import com.ocic.onerp.tr.notes.notesreceivable.service.DshnrRepayRegistService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "받을어음 부도변제 입력 API", description = "받을어음 부도변제 입력 조회/저장 API")
@Slf4j
@RestController
@RequestMapping("/fcm/tr/notes/notesreceivable/dshnr-repay-regist")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class DshnrRepayRegistController {

    private final DshnrRepayRegistService dshnrRepayRegistService;

    @Operation(summary = "부도변제 좌측 목록 조회", description = "검색 조건에 맞는 부도어음 목록을 조회합니다.")
    @PostMapping("/left-list")
    public ResponseEntity<ApiResponse<List<DshnrRepayRegistLeftResponse>>> selectLeftList(
            @Valid @RequestBody DshnrRepayRegistSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(dshnrRepayRegistService.selectLeftList(request)));
    }

    @Operation(summary = "부도변제 우측 목록 조회", description = "선택된 받을어음의 변제내역을 조회합니다.")
    @PostMapping("/right-list")
    public ResponseEntity<ApiResponse<List<DshnrRepayRegistRightResponse>>> selectRightList(
            @Valid @RequestBody DshnrRepayRegistRightSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(dshnrRepayRegistService.selectRightList(request)));
    }

    @Operation(summary = "부도변제 저장", description = "변제내역의 추가/수정/삭제를 저장합니다.")
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Void>> save(@Valid @RequestBody DshnrRepayRegistSaveRequest request) {
        dshnrRepayRegistService.save(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

package com.ocic.onerp.tr.md.master.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.md.master.dto.request.DelngAntbkInputSaveDetail2Request;
import com.ocic.onerp.tr.md.master.dto.request.DelngAntbkInputSearchRequest;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputDetail1Response;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputDetail2Response;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputHeaderResponse;
import com.ocic.onerp.tr.md.master.service.DelngAntbkInputService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "거래처계좌신고서입력", description = "거래처계좌신고서입력 조회/저장 API")
@RestController
@RequestMapping("/tr/md/master/delng-antbk-input")
@RequiredArgsConstructor
public class DelngAntbkInputController {

    private final DelngAntbkInputService delngAntbkInputService;

    @Operation(summary = "헤더 목록 조회")
    @PostMapping("/header/list")
    public ResponseEntity<ApiResponse<List<DelngAntbkInputHeaderResponse>>> selectHeaderList(
            @RequestBody DelngAntbkInputSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(delngAntbkInputService.selectHeaderList(request)));
    }

    @Operation(summary = "상세1 목록 조회")
    @PostMapping("/detail1/list")
    public ResponseEntity<ApiResponse<List<DelngAntbkInputDetail1Response>>> selectDetail1List(
            @RequestBody DelngAntbkInputSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(delngAntbkInputService.selectDetail1List(request)));
    }

    @Operation(summary = "상세2 목록 조회")
    @PostMapping("/detail2/list")
    public ResponseEntity<ApiResponse<List<DelngAntbkInputDetail2Response>>> selectDetail2List(
            @RequestBody DelngAntbkInputSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(delngAntbkInputService.selectDetail2List(request)));
    }

    @Operation(summary = "상세2 저장")
    @PostMapping("/detail2/save")
    public ResponseEntity<ApiResponse<Void>> saveDetail2(
            @RequestBody DelngAntbkInputSaveDetail2Request request) {
        delngAntbkInputService.saveDetail2(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

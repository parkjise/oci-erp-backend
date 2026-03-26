package com.ocic.onerp.fcm.fa.asset.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcActionRequest;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcSearchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcGlData;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcStatusResponse;
import com.ocic.onerp.fcm.fa.asset.service.DeprCalcService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/fcm/fa/asset/depr-calc")
@RequiredArgsConstructor
public class DeprCalcController {

    private final DeprCalcService service;

    /**
     * 감가상각 계산 조회 (Header)
     */
    @GetMapping("/header")
    public ApiResponse<List<DeprCalcDto>> selectHeaderList(DeprCalcSearchRequest request) {
        return ApiResponse.success(service.selectHeaderList(request));
    }

    /**
     * 회계전표 데이터 조회
     */
    @GetMapping("/gl-data")
    public ApiResponse<List<DeprCalcGlData>> selectGlData(DeprCalcSearchRequest request) {
        return ApiResponse.success(service.selectGlData(request));
    }

    /**
     * 다음월 진행분 확인
     */
    @GetMapping("/check-next-month")
    public ApiResponse<DeprCalcStatusResponse> selectChkNextMth(DeprCalcSearchRequest request) {
        return ApiResponse.success(service.selectChkNextMth(request));
    }

    /**
     * 동일월 진행분 확인
     */
    @GetMapping("/check-this-month")
    public ApiResponse<DeprCalcStatusResponse> selectChkThisMth(DeprCalcSearchRequest request) {
        return ApiResponse.success(service.selectChkThisMth(request));
    }

    /**
     * 감가상각 처리 (계산)
     */
    @PostMapping("/calculate")
    public ApiResponse<Void> calDepreciation(@RequestBody DeprCalcActionRequest request) {
        service.calDepreciation(request);
        return ApiResponse.success(null);
    }

    /**
     * 감가상각 취소
     */
    @PostMapping("/calculate/cancel")
    public ApiResponse<Void> delDepreciation(@RequestBody DeprCalcActionRequest request) {
        service.delDepreciation(request);
        return ApiResponse.success(null);
    }

    /**
     * 전표 생성
     */
    @PostMapping("/slip/create")
    public ApiResponse<Void> crtDepreSlip(@RequestBody DeprCalcActionRequest request) {
        service.crtDepreSlip(request);
        return ApiResponse.success(null);
    }

    /**
     * 전표 삭제
     */
    @PostMapping("/slip/delete")
    public ApiResponse<Void> delDepreSlip(@RequestBody DeprCalcActionRequest request) {
        service.delDepreSlip(request);
        return ApiResponse.success(null);
    }
}

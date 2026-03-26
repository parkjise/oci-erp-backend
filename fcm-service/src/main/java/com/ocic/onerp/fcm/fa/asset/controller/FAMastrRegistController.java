
package com.ocic.onerp.fcm.fa.asset.controller;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistDetail;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistMaster;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistSrchRequest;
import com.ocic.onerp.fcm.fa.asset.service.FAMastrRegistService;
import com.ocic.onerp.fcm.fa.asset.service.FASlipService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/fcm/fa/asset/fa-mastr-regist")
@RequiredArgsConstructor
public class FAMastrRegistController {

    private final FAMastrRegistService service;
    private final FASlipService slipService;

    /**
     * 고정자산 마스터 조회 (Search Header)
     */
    @GetMapping("/master")
    public ApiResponse<List<FAMastrRegistMaster>> selectMasterList(FAMastrRegistSrchRequest request) {
        return ApiResponse.success(service.selectMasterList(request));
    }

    /**
     * 고정자산 상세 조회 (Search Detail)
     */
    @GetMapping("/detail")
    public ApiResponse<List<FAMastrRegistDetail>> selectDetailList(@RequestParam String officeId,
            @RequestParam String assetCode) {
        return ApiResponse.success(service.selectDetailList(officeId, assetCode));
    }

    /**
     * 사업장간이동 검색 조회 (Trans Asset Find)
     */
    @GetMapping("/trans-asset-find")
    public ApiResponse<List<FAMastrRegistMaster>> selectTransAssetFind(@RequestParam String officeId,
            @RequestParam(required = false) String orgId,
            @RequestParam(required = false) String dateFr,
            @RequestParam(required = false) String dateTo,
            @RequestParam(required = false) String find) {
        return ApiResponse.success(service.selectTransAssetFind(officeId, orgId, dateFr, dateTo, find));
    }

    /**
     * 비망가액 조회
     */
    @GetMapping("/salvage-value")
    public ApiResponse<java.math.BigDecimal> selectSalvageValue(@RequestParam String officeId) {
        return ApiResponse.success(service.selectSalvageValue(officeId));
    }

    /**
     * 고정자산 저장 (Save)
     */
    @PostMapping("/save")
    public ApiResponse<Void> save(@RequestBody FAMastrRegistSaveRequest request) {
        service.save(request);
        return ApiResponse.success(null);
    }

    /**
     * 자산코드 자동 생성
     */
    @GetMapping("/generate-asset-code")
    public ApiResponse<String> generateAssetCode(
            @RequestParam String officeId,
            @RequestParam String lcode,
            @RequestParam String scode) {
        return ApiResponse.success(service.generateAssetCode(officeId, lcode, scode));
    }

    // ====================================================
    // 전표 생성/삭제 관련 API (P_CRT_SLIP, P_DEL_SLIP)
    // ====================================================

    /**
     * 전표 생성 (Create GL Slip)
     */
    @PostMapping("/create-gl-slip")
    public ApiResponse<Map<String, Object>> createGlSlip(@RequestBody Map<String, Object> param) {
        String officeId = String.valueOf(param.get("officeId"));
        Long assetHistId = Long.valueOf(String.valueOf(param.get("assetHistId")));
        return ApiResponse.success(slipService.createGlSlip(officeId, assetHistId));
    }

    /**
     * 전표 삭제 (Delete GL Slip)
     */
    @PostMapping("/delete-gl-slip")
    public ApiResponse<Map<String, Object>> deleteGlSlip(@RequestBody Map<String, Object> param) {
        String officeId = String.valueOf(param.get("officeId"));
        Long assetHistId = Long.valueOf(String.valueOf(param.get("assetHistId")));
        Long accSlpId = Long.valueOf(String.valueOf(param.get("accSlpId")));
        return ApiResponse.success(slipService.deleteGlSlip(officeId, assetHistId, accSlpId));
    }

    /**
     * 이력 비고 업데이트 (Remark Update)
     */
    @PostMapping("/remark-update")
    public ApiResponse<Void> remarkUpdate(@RequestBody Map<String, Object> param) {
        Long assetHistId = Long.valueOf(String.valueOf(param.get("assetHistId")));
        String officeId = String.valueOf(param.get("officeId"));
        String remark = String.valueOf(param.get("remark"));
        slipService.updateHistoryRemark(assetHistId, officeId, remark);
        return ApiResponse.success(null);
    }

    /**
     * 마스터 상태 업데이트 (Update Master Status)
     */
    @PostMapping("/update-master-status")
    public ApiResponse<Void> updateMasterStatus(@RequestBody Map<String, Object> param) {
        String officeId = String.valueOf(param.get("officeId"));
        String assetCode = String.valueOf(param.get("assetCode"));
        slipService.updateMasterStatus(officeId, assetCode);
        return ApiResponse.success(null);
    }

    /**
     * 감가상각 마감 최종 년월 조회 (이력 저장 전 검증용)
     */
    @GetMapping("/max-trans-yyyymm")
    public ApiResponse<String> selectMaxTransYyyymm(@RequestParam String officeId,
            @RequestParam String assetCode) {
        return ApiResponse.success(service.selectMaxTransYyyymm(officeId, assetCode));
    }

    /**
     * 해당 자산의 해당 연도 이력 건수 조회 (년 이월 판단용)
     */
    @GetMapping("/asset-count-by-year")
    public ApiResponse<Integer> selectAssetCountByYear(@RequestParam String officeId,
            @RequestParam String assetCode,
            @RequestParam String transDate) {
        return ApiResponse.success(service.selectAssetCountByYear(officeId, assetCode, transDate));
    }
}

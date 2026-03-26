package com.ocic.onerp.fcm.gl.slip.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsDrCrRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsDrCrResponse;
import com.ocic.onerp.fcm.gl.slip.service.SlipDetailsDrCrService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "전표 상세 차대불일치 API", description = "전표 상세에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/slip")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SlipDetailsDrCrController {
    private final SlipDetailsDrCrService slipDetailsDrCrService;

    /**
     * 전표 상세 차대불일치 목록 조회
     */
    @Operation(summary = "전표 상세 조회", description = "검색조건에 맞는 전표 상세 차대불일치 목록을 조회합니다.")
    @PostMapping("/selectDRCRList")
    public ResponseEntity<ApiResponse<List<SlipDetailsDrCrResponse>>> selectDRCRList(
            @Valid @RequestBody SlipDetailsDrCrRequest request) {
        List<SlipDetailsDrCrResponse> result = slipDetailsDrCrService.selectDRCRList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

}

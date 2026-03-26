package com.ocic.onerp.fcm.gl.slip.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipSummaryRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipSummaryResponse;
import com.ocic.onerp.fcm.gl.slip.service.SlipSummaryService;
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

@Tag(name = "전표 요약 API", description = "전표 요약에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/slip")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SlipSummaryController {
    private final SlipSummaryService slipSummaryService;

    /**
     * 전표 요약 목록 조회
     */
    @Operation(summary = "전표 요약 조회", description = "검색조건에 맞는 전표 요약 목록을 조회합니다.")
    @PostMapping("/selectStatementInfo")
    public ResponseEntity<ApiResponse<List<SlipSummaryResponse>>> selectStatementInfo(
            @Valid @RequestBody SlipSummaryRequest request) {
        List<SlipSummaryResponse> result = slipSummaryService.selectStatementInfo(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

}

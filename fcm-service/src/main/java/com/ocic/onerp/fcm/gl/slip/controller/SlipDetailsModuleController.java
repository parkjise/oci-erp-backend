package com.ocic.onerp.fcm.gl.slip.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsModuleRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsModuleResponse;
import com.ocic.onerp.fcm.gl.slip.service.SlipDetailsModuleService;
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

@Tag(name = "전표 상세(모듈별) API", description = "전표 상세(모듈별)에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/slip")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SlipDetailsModuleController {
    private final SlipDetailsModuleService slipDetailsModuleService;

    /**
     * 전표 상세(모듈별) 목록 조회
     */
    @Operation(summary = "전표 상세(모듈별) 조회", description = "검색조건에 맞는 전표 상세(모듈별) 목록을 조회합니다.")
    @PostMapping("/selectModuleList")
    public ResponseEntity<ApiResponse<List<SlipDetailsModuleResponse>>> selectModuleList(
            @Valid @RequestBody SlipDetailsModuleRequest request) {
        List<SlipDetailsModuleResponse> result = slipDetailsModuleService.selectModuleList(request);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}


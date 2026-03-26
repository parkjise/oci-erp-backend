package com.ocic.onerp.fcm.gl.slip.popup.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipCopyPopupRequest;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipCopyPopupResponse;
import com.ocic.onerp.fcm.gl.slip.popup.service.SlipCopyPopupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fcm/gl/slip/popup")
@RequiredArgsConstructor
@Tag(name = "전표 복사 팝업 API", description = "전표 복사 기능을 제공합니다.")
public class SlipCopyPopupController {

    private final SlipCopyPopupService slipCopyPopupService;

    @Operation(summary = "전표 복사", description = "기존 전표를 복사하여 새로운 전표를 생성합니다.")
    @PostMapping("/copySlip")
    public ApiResponse<SlipCopyPopupResponse> copySlip(@RequestBody SlipCopyPopupRequest request) {
        return ApiResponse.success(slipCopyPopupService.copySlip(request));
    }
}

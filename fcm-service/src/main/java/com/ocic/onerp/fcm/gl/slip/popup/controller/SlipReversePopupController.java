package com.ocic.onerp.fcm.gl.slip.popup.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipReversePopupRequest;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipReversePopupResponse;
import com.ocic.onerp.fcm.gl.slip.popup.service.SlipReversePopupService;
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
@Tag(name = "전표 역분개 팝업 API", description = "전표 역분개 기능을 제공합니다.")
public class SlipReversePopupController {

    private final SlipReversePopupService slipReversePopupService;

    @Operation(summary = "전표 역분개", description = "기존 전표를 역분개하여 새로운 전표를 생성합니다.")
    @PostMapping("/reverseSlip")
    public ApiResponse<SlipReversePopupResponse> reverseSlip(@RequestBody SlipReversePopupRequest request) {
        return ApiResponse.success(slipReversePopupService.reverseSlip(request));
    }
}

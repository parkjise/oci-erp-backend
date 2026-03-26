package com.ocic.onerp.fcm.gl.slip.popup.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "전표 역분개 응답")
public class SlipReversePopupResponse {

    @Schema(description = "새 전표 헤더 ID")
    private String newSlpHeaderId;

    @Schema(description = "새 전표 번호")
    private String newSlpNumber;
}

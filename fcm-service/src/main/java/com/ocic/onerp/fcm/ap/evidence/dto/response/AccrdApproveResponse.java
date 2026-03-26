package com.ocic.onerp.fcm.ap.evidence.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 전결 승인 응답 DTO
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Schema(description = "전결 승인 응답")
public class AccrdApproveResponse {

    @Schema(description = "처리 결과 (S: 성공, E: 에러)")
    private String result;

    @Schema(description = "에러 메시지")
    private String errBuff;

    /**
     * 성공 응답 생성
     */
    public static AccrdApproveResponse success() {
        return AccrdApproveResponse.builder()
                .result("S")
                .errBuff("성공")
                .build();
    }

    /**
     * 에러 응답 생성
     */
    public static AccrdApproveResponse error(String message) {
        return AccrdApproveResponse.builder()
                .result("E")
                .errBuff(message)
                .build();
    }
}

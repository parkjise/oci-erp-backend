package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;

/**
 * 부가세 자동계산 응답 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VatProcedureResponse {
    private boolean success;
    private String message;
}

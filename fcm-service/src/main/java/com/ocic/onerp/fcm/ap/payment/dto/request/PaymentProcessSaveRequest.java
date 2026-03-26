/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessSaveRequest.java
 * 설명        : 지급처리 저장 요청 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import java.util.List;

import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessDetailResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessHderResponse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리 저장 요청")
public class PaymentProcessSaveRequest {

    @Schema(description = "지급처리 헤더")
    private PaymentProcessHderResponse header;

    @Schema(description = "지급처리 상세 목록")
    private List<PaymentProcessDetailResponse> details;
}

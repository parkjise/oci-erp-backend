/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchSaveRequest.java
 * 설명        : 지급처리(일괄) 저장 요청 DTO
 * 변경이력    :
 * - 2026.02.26 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import java.util.List;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchListResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리(일괄) 저장 요청")
public class PaymentBatchSaveRequest {

    @Schema(description = "지급 목록")
    private List<PaymentBatchListResponse> headerList;

    @Schema(description = "감사 정보")
    private AuditInfo auditInfo;

    @Getter
    @Setter
    public static class AuditInfo {
        private String userId;
        private String userIp;
    }
}

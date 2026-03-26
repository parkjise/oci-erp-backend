/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmUpdateCreditDateRequest.java (fcm-service)
 * 설명        : 매출 확정 Credit 확정일 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@Schema(description = "매출 확정 Credit 확정일 저장 요청")
public class SalesConfirmUpdateCreditDateRequest {

    @Valid
    @NotEmpty(message = "Credit 확정일 목록은 필수입니다")
    @Schema(description = "Credit 확정일 목록", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<CreditDateItem> creditDateList;

    @Getter
    @Setter
    @ToString
    @Schema(description = "Credit 확정일 항목")
    public static class CreditDateItem {
        
        @Schema(description = "Credit 확정일 (YYYYMMDD)", example = "20260128", requiredMode = Schema.RequiredMode.REQUIRED)
        private String creditDate;
        
        @Schema(description = "매출 마스터 ID", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
        private Long slsMstId;
    }
}

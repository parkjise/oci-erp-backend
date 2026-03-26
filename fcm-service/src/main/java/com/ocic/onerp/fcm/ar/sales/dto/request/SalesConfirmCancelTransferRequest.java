/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmCancelTransferRequest.java (fcm-service)
 * 설명        : 매출 확정 이관 취소 요청 DTO
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출 확정 이관 취소 요청")
public class SalesConfirmCancelTransferRequest {

    @Schema(description = "매출 마스터 ID (AS-IS: AS_SLS_MST_ID)", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "매출 마스터 ID는 필수입니다")
    private Long slsMstId;
    
    @Schema(description = "매출 마스터 Pre ID (AS-IS: AS_SLS_MST_PRE_ID)", example = "123455", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "매출 마스터 Pre ID는 필수입니다")
    private Long slsMstPreId;
}

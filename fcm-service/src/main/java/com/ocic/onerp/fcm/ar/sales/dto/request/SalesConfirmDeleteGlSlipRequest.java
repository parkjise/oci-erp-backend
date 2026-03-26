/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmDeleteGlSlipRequest.java (fcm-service)
 * 설명        : 매출 확정 전표 삭제 요청 DTO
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
@Schema(description = "매출 확정 전표 삭제 요청")
public class SalesConfirmDeleteGlSlipRequest {

    @Schema(description = "전표 헤더 ID (AS-IS: AS_ACC_SLP_ID)", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "전표 헤더 ID는 필수입니다")
    private Long accSlpId;
}

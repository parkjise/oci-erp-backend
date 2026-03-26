/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmMakeSlipRequest.java (fcm-service)
 * 설명        : 매출 확정 전표 생성 요청 DTO
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출 확정 전표 생성 요청")
public class SalesConfirmMakeSlipRequest {

    @Schema(description = "매출 마스터 ID (AS-IS: AS_SLS_MST_ID)", example = "123456", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "매출 마스터 ID는 필수입니다")
    private Long slsMstId;
    
    @Schema(description = "기준통화 (AS-IS: AS_F_CURR)", example = "KRW")
    private String fCurr;

    @Schema(description = "프로그램 ID (AS-IS: AS_PGNM_ID)", example = "W_AR_AB104E0", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "프로그램 ID는 필수입니다")
    private String pgmId;
    
    @Schema(description = "터미널 ID (AS-IS: AS_TERMINAL_ID)", example = "LOCAL", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "터미널 ID는 필수입니다")
    private String terminalId;
}

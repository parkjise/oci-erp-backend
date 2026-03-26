/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnapplyRequest.java (fcm-service)
 * 설명        : 정산취소 요청 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "정산취소 요청")
public class UnapplyRequest {

    @NotNull
    @Schema(description = "수금 ID", example = "1")
    private Long receiptId;

    @NotNull
    @Schema(description = "정산 ID (취소할 행의 APPLY_ID)", example = "100")
    private Long applyId;

    @NotNull
    @Schema(description = "회계일자 (YYYYMMDD)", example = "20260116")
    private String glDate;

    @Schema(description = "사무소 ID", example = "1000")
    private String officeId;
}

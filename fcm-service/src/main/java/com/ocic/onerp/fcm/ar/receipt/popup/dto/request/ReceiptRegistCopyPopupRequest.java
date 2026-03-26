/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistCopyPopupRequest.java (fcm-service)
 * 설명        : 수금등록 복사 팝업 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "수금등록 복사 팝업 요청")
public class ReceiptRegistCopyPopupRequest {

    @Schema(description = "원본 수금 ID")
    @NotNull(message = "수금 ID는 필수입니다.")
    private Long receiptId;

    @Schema(description = "새 회계일자 (YYYYMMDD)", example = "20260119")
    @NotNull(message = "회계일자는 필수입니다.")
    private String glDate;
}

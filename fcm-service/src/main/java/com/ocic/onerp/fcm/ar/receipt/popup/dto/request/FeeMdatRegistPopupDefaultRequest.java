/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupDefaultRequest.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 초기값 조회 요청 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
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
@Schema(description = "수수료/조정 등록 팝업 초기값 조회 요청")
public class FeeMdatRegistPopupDefaultRequest {

    @Schema(description = "매출 마스터 ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "매출 마스터 ID는 필수입니다.")
    private Long slsMstId;

    @Schema(description = "수금 일자", requiredMode = Schema.RequiredMode.REQUIRED, example = "20240101")
    @NotNull(message = "수금 일자는 필수입니다.")
    private String receiptDate;

    // officeId might be needed for currency formatting but typically passed via
    // UserContext or separate argument
    // Let's keep it clean
}

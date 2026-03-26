/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistCopyPopupResponse.java (fcm-service)
 * 설명        : 수금등록 복사 팝업 응답 DTO
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "수금등록 복사 팝업 응답")
public class ReceiptRegistCopyPopupResponse {

    @Schema(description = "새로 생성된 수금 ID")
    private Long newReceiptId;
}

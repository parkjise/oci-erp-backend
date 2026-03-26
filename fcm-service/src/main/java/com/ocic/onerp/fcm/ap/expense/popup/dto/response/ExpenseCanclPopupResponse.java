/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseCanclPopupResponse.java (fcm-service)
 * 설명        : 지출결의 취소 응답 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "지출결의 취소 응답 DTO")
public class ExpenseCanclPopupResponse {

    @Schema(description = "신규 생성된 전표 일련번호")
    private String newMkSer;

    @Schema(description = "신규 생성된 인보이스 ID")
    private String newInvoiceId;

    @Schema(description = "결과 메세지")
    private String result;

    @Schema(description = "에러 버퍼")
    private String errBuff;
}

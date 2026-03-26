/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseSlipResponse.java (fcm-service)
 * 설명        : 지출결의 전표생성 응답 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "지출결의 전표생성 응답 DTO")
public class ExpenseSlipResponse {

    @Schema(description = "처리 결과 (OK! / Error)")
    private String result;

    @Schema(description = "에러 메시지")
    private String errBuff;

    @Schema(description = "생성된 전표 헤더 ID")
    private Long slpHeaderId;
}

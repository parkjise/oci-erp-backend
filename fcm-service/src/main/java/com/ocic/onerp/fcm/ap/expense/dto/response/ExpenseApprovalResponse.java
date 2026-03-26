/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseApprovalResponse.java (fcm-service)
 * 설명        : 지출결의 승인/취소 응답 DTO
 * 변경이력    :
 * - 2026.02.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지출결의 승인/취소 응답 DTO")
public class ExpenseApprovalResponse {
    @Schema(description = "결과")
    private String result;

    @Schema(description = "오류메시지")
    private String errbuff;
}

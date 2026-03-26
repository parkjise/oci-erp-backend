/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseCheckCancelResponse.java (fcm-service)
 * 설명        : 지출결의 취소 체크 결과 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
@Schema(description = "지출결의 취소 체크 결과")
public class ExpenseCheckCancelResponse {
    @Schema(description = "전표 생성 여부")
    private String glSlipYn;

    @Schema(description = "전기 여부")
    private String postedYn;

    @Schema(description = "지급 여부")
    private String paidYn;

    @Schema(description = "취소 여부")
    private String cancelYn;

    @Schema(description = "마감 여부")
    private String firstClosingYn;

}

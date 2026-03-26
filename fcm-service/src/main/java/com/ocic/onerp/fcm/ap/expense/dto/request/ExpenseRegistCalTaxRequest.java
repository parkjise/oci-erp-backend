/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistCalTaxRequest.java (fcm-service)
 * 설명        : 지출결의 세금 계산 요청 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "지출결의 세금 계산 요청")
public class ExpenseRegistCalTaxRequest {
    @Schema(description = "사업장")
    private String mkOfficeId;

    @Schema(description = "지결부서")
    private String mkDept;

    @Schema(description = "지결일자")
    private String mkDate;

    @Schema(description = "지결번호")
    private String mkSer;

    @Schema(description = "통화")
    private String gCurr;

    @Schema(description = "사용자ID")
    private String userId;
}

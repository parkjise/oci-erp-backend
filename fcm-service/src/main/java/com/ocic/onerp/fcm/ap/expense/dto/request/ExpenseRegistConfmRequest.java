/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistConfmRequest.java (fcm-service)
 * 설명        : 지출결의 승인/취소 요청 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "지출결의 승인/취소 요청")
public class ExpenseRegistConfmRequest {
    @Schema(description = "사업장")
    private String officeId;

    @Schema(description = "지결부서")
    private String deptPayCertf;

    @Schema(description = "지결일자")
    private String datePayCertf;

    @Schema(description = "지결번호")
    private String serPayCertf;
}

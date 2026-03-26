/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseApprovalRequest.java (fcm-service)
 * 설명        : 지출결의 승인/취소 요청 DTO
 * 변경이력    :
 * - 2026.02.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지출결의 승인/취소 요청 DTO")
public class ExpenseApprovalRequest {
    @Schema(description = "사업장ID")
    private String officeId;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "지급방법")
    private String cstPayMthd;

    @Schema(description = "지급예정일")
    private String payHopeDate;

    @Schema(description = "작성부서")
    private String mkDept;

    @Schema(description = "작성일자")
    private String mkDate;

    @Schema(description = "일련번호")
    private String mkSer;

    @Schema(description = "비고")
    private String taxRemark;

    @Schema(description = "언어")
    private String lang;

    @Schema(description = "기능통화")
    private String funcCurr;

    @Schema(description = "통화")
    private String currUnit;

    @Schema(description = "사용자 ID")
    private String userId;
}

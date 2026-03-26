/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseSlipRequest.java (fcm-service)
 * 설명        : 지출결의 전표생성 요청 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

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
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "지출결의 전표생성 요청 DTO")
public class ExpenseSlipRequest {

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "지급방법")
    private String cstPayMthd;

    @Schema(description = "지급희망일")
    private String payHopeDate;

    @Schema(description = "작성 부서")
    private String mkDept;

    @Schema(description = "작성 일자")
    private String mkDate;

    @Schema(description = "작성 일련번호")
    private Integer mkSer;

    @Schema(description = "적요")
    private String taxRemark;

    @Schema(description = "언어")
    private String lang;

    @Schema(description = "통화")
    private String currUnit;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "결재 문서 ID")
    private Long docId;
}

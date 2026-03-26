/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetCheckRequest.java (fcm-service)
 * 설명        : 예산 가용 확인 요청 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "예산 가용 확인 요청")
public class ExpenseBudgetCheckRequest {
    @Schema(description = "사업장")
    private String officeId;

    @Schema(description = "부서")
    private String dept;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "프로젝트코드")
    private String projectCode;

    @Schema(description = "전표일자")
    private String glDate;

    @Schema(description = "금액")
    private BigDecimal amount;
}

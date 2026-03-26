/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistCreditDeleteRequest.java (fcm-service)
 * 설명        : 입력매출 Credit 삭제 요청 DTO
 * 변경이력    :
 * - 2026.01.15 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 Credit 삭제 요청")
public class InputSalesRegistCreditDeleteRequest {

    @Schema(description = "정산 APPLY ID", example = "12345", required = true)
    @NotNull(message = "Apply ID는 필수입니다")
    private Long applyId;

    @Schema(description = "통화 소수점 자리수", example = "2", required = true)
    @NotNull(message = "통화 소수점 자리수는 필수입니다")
    private Integer currDeci;

    @Schema(description = "기준통화 소수점 자리수", example = "0", required = true)
    @NotNull(message = "기준통화 소수점 자리수는 필수입니다")
    private Integer gCurrDeci;

    @Schema(description = "복구할 채권금액(통화)", example = "10000.00", required = true)
    @NotNull(message = "복구할 채권금액은 필수입니다")
    private BigDecimal receivableAmt;

    @Schema(description = "복구할 채권금액(원화)", example = "10000", required = true)
    @NotNull(message = "복구할 채권금액(원화)은 필수입니다")
    private BigDecimal receivableAmtKr;
}

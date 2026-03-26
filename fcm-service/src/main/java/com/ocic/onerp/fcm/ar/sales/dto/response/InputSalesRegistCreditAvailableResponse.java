/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistCreditAvailableResponse.java (fcm-service)
 * 설명        : 입력매출 Credit 가능 금액 응답 DTO
 * 변경이력    :
 * - 2026.01.15 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 Credit 가능 금액 응답")
public class InputSalesRegistCreditAvailableResponse {

    @Schema(description = "원본 매출 공급가액", example = "10000")
    private BigDecimal originalRevenueAmt;

    @Schema(description = "원본 매출 부가세액", example = "1000")
    private BigDecimal originalVatAmt;

    @Schema(description = "품목구분")
    private String itemType;

    @Schema(description = "상품권 여부")
    private String pointYn;
}

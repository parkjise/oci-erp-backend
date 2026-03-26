/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistSupVatAmtResponse.java (fcm-service)
 * 설명        : 매출부가세 등록 공급금액/부가세 합계 응답 DTO
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 등록 공급금액/부가세 합계 응답 DTO")
public class SalesVatRegistSupVatAmtResponse {

    @Schema(description = "공급가액 합계")
    private BigDecimal revenueAmtKr;

    @Schema(description = "부가세 합계")
    private BigDecimal vatAmt;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderTaxRateResponse.java
 * 설명        : 구매결의등록 부가세율 응답 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매결의등록 부가세율 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매결의등록 부가세율 응답 DTO")
public class PurchsOrderTaxRateResponse {
    @Schema(description = "부가세율")
    private BigDecimal taxRate;
}

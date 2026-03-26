/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestExpPriceResponse.java
 * 설명        : 구매요청등록 최근구매단가 응답 DTO
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매요청등록 최근구매단가 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매요청등록 최근구매단가 응답 DTO")
public class PurchsRequestExpPriceResponse {
    @Schema(description = "예상단가")
    private BigDecimal expPrice;
}

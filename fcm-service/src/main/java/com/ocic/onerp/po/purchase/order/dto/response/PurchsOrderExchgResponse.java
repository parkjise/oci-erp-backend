/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderExchgResponse.java
 * 설명        : 구매결의등록 환율 응답 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매결의등록 환율 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매결의등록 환율 응답 DTO")
public class PurchsOrderExchgResponse {
    @Schema(description = "환율")
    private BigDecimal exchgRate;
}

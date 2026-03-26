/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatDtiRequest.java (fcm-service)
 * 설명        : 전자발행 요청 DTO (P_ACCT_UNITAX_PKG 대체)
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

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
@Schema(description = "전자발행 요청 DTO")
public class SalesVatDtiRequest {

    @Schema(description = "배치ID (부가세번호)")
    private BigDecimal batchId;

    @Schema(description = "거래명세서 포함여부 (Y/N)", example = "Y")
    private String dttYn;

    @Schema(description = "사용자ID")
    private String userId;
}

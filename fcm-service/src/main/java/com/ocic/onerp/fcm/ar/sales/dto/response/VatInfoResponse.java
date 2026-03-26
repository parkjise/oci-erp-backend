/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatInfoResponse.java (fcm-service)
 * 설명        : 부가세 정보 응답 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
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
@Schema(description = "부가세 정보 응답")
public class VatInfoResponse {

    @Schema(description = "부가세명")
    private String vatName;

    @Schema(description = "부가세율")
    private BigDecimal vatRate;

    @Schema(description = "계정코드")
    private String acctCode;

    @Schema(description = "계정명")
    private String accName;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistTaxCodeRequest.java (fcm-service)
 * 설명        : 매출부가세 등록 세금코드 정보 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 등록 세금코드 정보 조회 요청 DTO")
public class SalesVatRegistTaxCodeRequest {

    @Schema(description = "사무소ID", example = "OSE")
    private String officeId;

    @Schema(description = "세금코드", example = "")
    private String taxCode;
}

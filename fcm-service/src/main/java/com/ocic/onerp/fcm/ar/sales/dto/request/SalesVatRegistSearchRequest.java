/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistSearchRequest.java (fcm-service)
 * 설명        : 매출부가세 등록 헤더 조회 요청 DTO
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
@Schema(description = "매출부가세 등록 헤더 조회 요청 DTO")
public class SalesVatRegistSearchRequest {

    @Schema(description = "회사ID", example = "OSE")
    private String officeId;

    @Schema(description = "사업장ID", example = "OSE")
    private String orgId;

    @Schema(description = "발행일자 (YYYYMM)", example = "202602")
    private String dtiWdate;

    @Schema(description = "거래처코드", example = "")
    private String custNo;

    @Schema(description = "부가세코드", example = "")
    private String vatCode;
}

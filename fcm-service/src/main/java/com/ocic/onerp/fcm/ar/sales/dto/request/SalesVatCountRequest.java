/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatCountRequest.java (fcm-service)
 * 설명        : 매출부가세 건수 조회 요청 DTO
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

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 건수 조회 요청 DTO")
public class SalesVatCountRequest {

    @Schema(description = "회사ID", example = "OSE")
    private String officeId;

    @Schema(description = "사업장ID", example = "OSE")
    private String orgId;

    @Schema(description = "시작일자", example = "20260201")
    private String frDate;

    @Schema(description = "종료일자", example = "20260228")
    private String toDate;

    @Schema(description = "매출일자", example = "")
    private String saleDate;

    @Schema(description = "거래처코드", example = "")
    private String custNo;

    @Schema(description = "부가세코드", example = "")
    private String vatCode;

    @Schema(description = "통화", example = "KRW")
    private String curr;

    @Schema(description = "영수구분", example = "")
    private String taxDemand;

    @Schema(description = "생성유형", example = "I")
    private String createType;

    @Schema(description = "역발행여부", example = "N")
    private String reverseYn;

    @Schema(description = "부서코드", example = "")
    private String deptCode;

    @Schema(description = "영업사원", example = "")
    private String salesPerson;

    @Schema(description = "오더타입", example = "")
    private String ordType;

    @Schema(description = "거래유형", example = "")
    private String transType;

    @Schema(description = "부가세번호 (마이너스/정(+) 조회용)", example = "")
    private String vatNumber;

    @Schema(description = "배치ID (마이너스/정(+) 조회용)", example = "")
    private String batchId;
}

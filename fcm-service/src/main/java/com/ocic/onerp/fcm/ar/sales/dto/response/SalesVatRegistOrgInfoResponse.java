/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistOrgInfoResponse.java (fcm-service)
 * 설명        : 매출부가세 등록 사업장 정보 응답 DTO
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

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 등록 사업장 정보 응답 DTO")
public class SalesVatRegistOrgInfoResponse {

    @Schema(description = "사업자등록번호 (하이픈 제거)")
    private String regtNo;

    @Schema(description = "대표자")
    private String rpsnNme;

    @Schema(description = "업태")
    private String uptae;

    @Schema(description = "업종")
    private String jong;

    @Schema(description = "주소")
    private String addr;

    @Schema(description = "담당부서")
    private String dclDept;

    @Schema(description = "담당자명")
    private String dclPerNme;

    @Schema(description = "담당자전화번호")
    private String dclTelNo;
}

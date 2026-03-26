/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatDetailSearchRequest.java (fcm-service)
 * 설명        : 매출부가세 상세(품목) 조회 요청 DTO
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
@Schema(description = "매출부가세 상세(품목) 조회 요청 DTO")
public class SalesVatDetailSearchRequest {

    @Schema(description = "회사ID", example = "OSE")
    private String officeId;

    @Schema(description = "사업장ID", example = "OSE")
    private String orgId;

    @Schema(description = "부가세번호", example = "")
    private String vatNumber;
}

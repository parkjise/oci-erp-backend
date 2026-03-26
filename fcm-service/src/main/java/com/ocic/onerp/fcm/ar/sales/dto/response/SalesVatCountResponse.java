/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatCountResponse.java (fcm-service)
 * 설명        : 매출부가세 건수 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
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
@Schema(description = "매출부가세 건수 조회 응답 DTO")
public class SalesVatCountResponse {

    @Schema(description = "건수")
    private int count;
}

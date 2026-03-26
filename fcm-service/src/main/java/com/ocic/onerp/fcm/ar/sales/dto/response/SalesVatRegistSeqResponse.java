/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistSeqResponse.java (fcm-service)
 * 설명        : 매출부가세 등록 시퀀스 응답 DTO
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
@Schema(description = "매출부가세 등록 시퀀스 응답 DTO")
public class SalesVatRegistSeqResponse {

    @Schema(description = "시퀀스 번호")
    private String seq;
}

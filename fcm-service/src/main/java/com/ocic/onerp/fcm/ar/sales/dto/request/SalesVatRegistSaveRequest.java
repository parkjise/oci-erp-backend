/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistSaveRequest.java (fcm-service)
 * 설명        : 매출부가세 등록 헤더/상세 저장 요청 DTO (C/U/D 래퍼)
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import com.ocic.onerp.fcm.ar.sales.dto.response.SalesVatRegistDetailResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesVatRegistHeaderResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 등록 헤더/상세 저장 요청 DTO")
public class SalesVatRegistSaveRequest {

    @Schema(description = "헤더 목록")
    private List<SalesVatRegistHeaderResponse> headers;

    @Schema(description = "상세 목록")
    private List<SalesVatRegistDetailResponse> details;
}

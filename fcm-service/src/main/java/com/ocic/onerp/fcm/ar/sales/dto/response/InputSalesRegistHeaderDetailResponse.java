/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistHeaderDetailResponse.java (fcm-service)
 * 설명        : 입력매출 헤더+상세 통합 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.15 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 헤더+상세 통합 조회 응답")
public class InputSalesRegistHeaderDetailResponse {

    @Schema(description = "매출 헤더")
    private InputSalesRegistHeaderResponse header;

    @Schema(description = "매출 상세 목록")
    private List<InputSalesRegistDetailResponse> detailList;
}

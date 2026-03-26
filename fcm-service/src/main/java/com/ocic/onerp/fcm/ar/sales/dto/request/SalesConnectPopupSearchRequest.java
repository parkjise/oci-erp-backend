/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConnectPopupSearchRequest.java (fcm-service)
 * 설명        : 매출연결 팝업 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.27 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Schema(description = "매출연결 팝업 조회 요청 DTO")
public class SalesConnectPopupSearchRequest {

    @Schema(description = "사용자ID (KEYNO)", example = "")
    private String userId;

    @Schema(description = "주문번호 (필터)", example = "")
    private String ordNo;
}

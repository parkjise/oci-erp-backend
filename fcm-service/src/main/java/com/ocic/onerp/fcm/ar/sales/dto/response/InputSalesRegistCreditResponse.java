/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistCreditResponse.java (fcm-service)
 * 설명        : 입력매출 Credit 처리 응답 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 입력매출 Credit 처리 응답 DTO
 */
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "입력매출 Credit 처리 응답")
public class InputSalesRegistCreditResponse {

    @Schema(description = "신규 Credit 매출 마스터 ID", example = "12346")
    private Long newSlsMstId;

    @Schema(description = "신규 Credit 매출번호", example = "0000012346")
    private String newSalesNo;
}

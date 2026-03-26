/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatProcedureResponse.java (fcm-service)
 * 설명        : 프로시저 실행 결과 응답 DTO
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
@Schema(description = "프로시저 실행 결과 응답 DTO")
public class SalesVatProcedureResponse {

    @Schema(description = "결과코드 (S:성공, F:실패)")
    private String result;

    @Schema(description = "에러메시지")
    private String errBuff;

    public static SalesVatProcedureResponse success() {
        return new SalesVatProcedureResponse("S", null);
    }

    public static SalesVatProcedureResponse fail(String errBuff) {
        return new SalesVatProcedureResponse("F", errBuff);
    }
}

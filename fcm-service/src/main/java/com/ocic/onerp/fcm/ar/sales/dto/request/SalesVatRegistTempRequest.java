/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistTempRequest.java (fcm-service)
 * 설명        : 매출부가세 등록 임시 테이블 요청 DTO
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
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
@Schema(description = "매출부가세 등록 임시 테이블 요청 DTO")
public class SalesVatRegistTempRequest {

    @Schema(description = "회사ID", example = "OSE")
    private String officeId;

    @Schema(description = "사원코드 (KEYNO)", example = "")
    private String userId;

    @Schema(description = "시작일자 (YYYYMMDD)", example = "20260201")
    private String frDate;

    @Schema(description = "종료일자 (YYYYMMDD)", example = "20260228")
    private String toDate;

    @Schema(description = "거래처코드", example = "")
    private String custno;

    @Schema(description = "부가세번호 (업데이트용)", example = "")
    private String vatNumber;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptProcessSearchRequest.java (fcm-service)
 * 설명        : 수금처리 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.request;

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
@Schema(description = "수금처리 검색 요청 DTO")
public class ReceiptProcessSearchRequest {

    @Schema(description = "사무소ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "수금일자 시작", example = "20250101")
    private String asReceiptDateFr;

    @Schema(description = "수금일자 종료", example = "20250131")
    private String asReceiptDateTo;

    @Schema(description = "계좌번호코드", example = "")
    private String asAcctNbrCode;

    @Schema(description = "통화", example = "KRW")
    private String asCurr;

    @Schema(description = "수금대상여부", example = "Y")
    private String asReceiptobj;

    @Schema(description = "기준통화단위", example = "KRW")
    private String asGCurrUnit;

    @Schema(description = "기준통화소수점", example = "0")
    private String asGCurrDeci;

    @Schema(description = "기준통화포맷", example = "")
    private String asGCurrFormat;

    @Schema(description = "구분", example = "")
    private String asGu;
}

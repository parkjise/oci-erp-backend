/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistSrchRequest.java (fcm-service)
 * 설명        : 수금 등록 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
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
@Schema(description = "수금 등록 검색 요청 DTO")
public class ReceiptRegistSrchRequest {

    @Schema(description = "사무소", example = "OSE")
    private String officeId;

    @Schema(description = "사업부", example = "")
    private String dvs;

    @Schema(description = "수금일자 시작", example = "20260101")
    private String receiptDateFr;

    @Schema(description = "수금일자 종료", example = "20260107")
    private String receiptDateTo;

    @Schema(description = "수금번호", example = "")
    private String receiptNo;

    @Schema(description = "수금 ID", example = "")
    private Long receiptId;

    @Schema(description = "거래처번호", example = "")
    private String custNo;

    @Schema(description = "화폐", example = "")
    private String currency;

    @Schema(description = "기준화폐", example = "KRW")
    private String asGCurr;

    @Schema(description = "기준화폐 소수점", example = "0")
    private String asGCurrDeci;

    @Schema(description = "기준화폐 포맷", example = "###,###,###")
    private String asGCurrFormat;
}

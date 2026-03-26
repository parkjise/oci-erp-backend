/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnSettleAmountSearchPopupSrchRequest.java (fcm-service)
 * 설명        : 미정산금액찾기 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.dto.request;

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
@Schema(description = "미정산금액찾기 팝업 검색 요청 DTO")
public class UnSettleAmountSearchPopupSrchRequest {

    @Schema(description = "사무소ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "통화", example = "KRW")
    private String asCurrency;

    @Schema(description = "지급예정일 시작", example = "20260101")
    private String asDateFr;

    @Schema(description = "지급예정일 종료", example = "20260223")
    private String asDateTo;

    @Schema(description = "거래처번호", example = "")
    private String asCustNo;

    @Schema(description = "거래처명", example = "")
    private String asCustName;

    @Schema(description = "GL일자 시작", example = "20000101")
    private String asGlDateFr;

    @Schema(description = "GL일자 종료", example = "20260223")
    private String asGlDateTo;

    @Schema(description = "인보이스번호", example = "")
    private String asInvoiceNo;

    @Schema(description = "지급그룹", example = "")
    private String asPayGrp;

    @Schema(description = "계정", example = "")
    private String asCrAcct;

    @Schema(description = "기준통화", example = "KRW")
    private String asGCurr;

    @Schema(description = "기준통화 소수점", example = "0")
    private String asGCurrDeci;

    @Schema(description = "기준통화 포맷", example = "###,###,###")
    private String asGCurrFormat;
}

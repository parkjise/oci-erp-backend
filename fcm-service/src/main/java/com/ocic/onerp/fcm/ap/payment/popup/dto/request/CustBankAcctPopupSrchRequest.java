/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustBankAcctPopupSrchRequest.java (fcm-service)
 * 설명        : 거래처은행계좌 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "거래처은행계좌 팝업 검색 요청 DTO")
public class CustBankAcctPopupSrchRequest {

    @Schema(description = "사업장코드", example = "OSE")
    private String asOfficeId;

    @Schema(description = "거래처코드", example = "CUST01")
    private String asCustNo;

    @Schema(description = "입출금구분", example = "all")
    private String asInoutType;

    @Schema(description = "통화", example = "KRW")
    private String asCurr;
}

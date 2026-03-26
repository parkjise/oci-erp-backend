/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustBankAcctPopupListResponse.java (fcm-service)
 * 설명        : 거래처은행계좌 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "거래처은행계좌 팝업 목록 응답 DTO")
public class CustBankAcctPopupListResponse {

    @Schema(description = "사업장코드")
    private String officeId;

    @Schema(description = "거래처코드")
    private String custNo;

    @Schema(description = "순번")
    private String seq;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "사용자ID")
    private String userId;

    @Schema(description = "작업일자")
    private String wrkDate;

    @Schema(description = "은행코드")
    private String bankCode;

    @Schema(description = "은행명")
    private String bankNm;

    @Schema(description = "기준여부")
    private String defaultYn;

    @Schema(description = "가상계좌여부")
    private String virtualAcctYn;

    @Schema(description = "예금주")
    private String depositor;

    @Schema(description = "SWIFT CODE")
    private String swiftCode;

    @Schema(description = "입출금구분")
    private String inoutType;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "통화")
    private String curr;
}

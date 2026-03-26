package com.ocic.onerp.tr.cashflow.cashflow.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BankTransInqireSrchRequest {
    @Schema(description = "은행명", example = "")
    private String asBankNm;

    @Schema(description = "계좌번호", example = "")
    private String asAcctNo;

    @Schema(description = "조회시작일자", example = "20231001")
    private String asDateFr;

    @Schema(description = "조회종료일자", example = "20231031")
    private String asDateTo;

    @Schema(description = "은행코드", example = "004")
    private String asBankCode;
    
    @Schema(description = "사무소ID", example = "")
    private String asOfficeId;
}

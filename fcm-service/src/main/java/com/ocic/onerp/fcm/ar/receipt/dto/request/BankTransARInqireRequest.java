package com.ocic.onerp.fcm.ar.receipt.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "은행거래내역 조회 검색 조건 DTO")
public class BankTransARInqireRequest {
    @Schema(description = "은행코드", example = "002")
    private String bankCode;

    @Schema(description = "은행명", example = "002")
    private String bankNm;

    @Schema(description = "계좌번호", example = "")
    private String acctNbr;

    @Schema(description = "시작일자", example = "20250601")
    private String dateFr;

    @Schema(description = "종료일자", example = "20251231")
    private String dateTo;
}

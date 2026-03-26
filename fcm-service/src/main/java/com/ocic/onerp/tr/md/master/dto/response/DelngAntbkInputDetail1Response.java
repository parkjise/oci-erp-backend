package com.ocic.onerp.tr.md.master.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "거래처계좌신고서입력 상세1 응답")
public class DelngAntbkInputDetail1Response {

    @Schema(description = "거래처 번호")
    private String custno;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "순번")
    private String seq;

    @Schema(description = "은행코드")
    private String bankCode;

    @Schema(description = "은행명")
    private String bankName;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "예금주")
    private String depositor;

    @Schema(description = "기본여부")
    private String defaultYn;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "SWIFT 코드")
    private String swiftCode;
}

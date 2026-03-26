package com.ocic.onerp.tr.md.master.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "거래처계좌신고서입력 헤더 응답")
public class DelngAntbkInputHeaderResponse {

    @Schema(description = "사무소 ID")
    private String officeId;

    @Schema(description = "거래처 번호")
    private String custno;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "사업자번호")
    private String regtno;
}

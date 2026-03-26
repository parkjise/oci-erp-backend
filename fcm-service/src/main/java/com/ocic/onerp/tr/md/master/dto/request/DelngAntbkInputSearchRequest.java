package com.ocic.onerp.tr.md.master.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "거래처계좌신고서입력 조회 요청")
public class DelngAntbkInputSearchRequest {

    @Schema(description = "사무소 ID")
    private String asOfficeId;

    @Schema(description = "거래처 번호")
    private String asCustno;

    @Schema(description = "서브 거래처 번호")
    private String asSubCustno;

    @Schema(description = "사용여부")
    private String asUseYn;

    @Schema(description = "거래처명")
    private String asCustname;

    @Schema(description = "변경 ID")
    private String asChgId;

    @Schema(description = "사업자번호")
    private String asRegtno;

    @Schema(description = "첨부 키")
    private String asKey;
}

package com.ocic.onerp.tr.md.master.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "거래처계좌신고서입력 상세2 응답")
public class DelngAntbkInputDetail2Response {

    @Schema(description = "사무소 ID")
    private String officeId;

    @Schema(description = "변경 ID")
    private String chgId;

    @Schema(description = "거래처 번호")
    private String custno;

    @Schema(description = "거래처명")
    private String custName;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "은행코드")
    private String bankCode;

    @Schema(description = "은행명")
    private String bankName;

    @Schema(description = "예금주")
    private String depositor;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "SWIFT 코드")
    private String swiftCode;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "결재 문서 ID")
    private String docId;

    @Schema(description = "첨부 키")
    private String eatKey;

    @Schema(description = "결재 상태")
    private String edim200tStatus;

    @Schema(description = "결재 상태명")
    private String statusName;
}

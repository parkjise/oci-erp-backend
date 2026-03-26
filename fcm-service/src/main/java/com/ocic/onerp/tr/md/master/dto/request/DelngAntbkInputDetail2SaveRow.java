package com.ocic.onerp.tr.md.master.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "거래처계좌신고서입력 상세2 저장 행")
public class DelngAntbkInputDetail2SaveRow {

    @Schema(description = "행 상태 (C/U/D)")
    private String rowStatus;

    @Schema(description = "사무소 ID")
    private String officeId;

    @Schema(description = "변경 ID")
    private String chgId;

    @Schema(description = "거래처 번호")
    private String custno;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "은행코드")
    private String bankCode;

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

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "수정자")
    private String lastUpdatedBy;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "터미널 ID")
    private String terminalId;
}

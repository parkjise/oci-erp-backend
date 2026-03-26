package com.ocic.onerp.fcm.ar.receipt.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "수금내역 조회 검색 조건 DTO")

public class ReceiptInqireSearchRequest {
    @Schema(description = "회사코드", example = "OSE")
    private String officeId;

    @Schema(description = "수금일자 시작")
    @NotBlank(message = "수금일자 시작은 필수입니다.")
    private String receiptDateFr;

    @Schema(description = "수금일자 종료")
    @NotBlank(message = "수금일자 종료는 필수입니다.")
    private String receiptDateTo;

    @Schema(description = "전표생성여부", example = "N")
    private String uncreatedSlpYn;

    @Schema(description = "정산여부", example = "N")
    private String unapplyYn;

    @Schema(description = "선수금정산여부", example = "N")
    private String onacctUnapplyYn;

    @Schema(description = "사업장ID", example = "")
    private String orgId;

    @Schema(description = "사용자ID", example = "")
    private String userId;

    @Schema(description = "거래처코드", example = "")
    private String custno;

    @Schema(description = "수금타입", example = "")
    private String receiptType;

    @Schema(description = "은행코드", example = "")
    private String bankCode;

    @Schema(description = "계좌번호", example = "")
    private String acctNbr;

    @Schema(description = "수금번호", example = "")
    private String receiptNo;

    @Schema(description = "어음번호", example = "")
    private String noteNbr;

    @Schema(description = "수금부서", example = "")
    private String receiptDept;
}

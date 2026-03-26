package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "지출결의 복사 요청 DTO")
public class ExpenseCopyPopupRequest {

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "대상 거래처 번호")
    private String custNoTo;

    @Schema(description = "대상 거래처 명")
    private String custNmeTo;

    @Schema(description = "원본 거래처 번호")
    private String custNoFr;

    @Schema(description = "원본 거래처 명")
    private String custNmeFr;

    @Schema(description = "지급희망일")
    private String payHopeDate;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "원본 작성부서")
    private String oriMkDept;

    @Schema(description = "원본 회계일자")
    private String oriGlDate;

    @Schema(description = "원본 일련번호")
    private Integer oriSeq;

    @Schema(description = "복사될 부서")
    private String dept;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "원본 적요")
    private String oriDescription;

    @Schema(description = "신규 적요")
    private String description;
}

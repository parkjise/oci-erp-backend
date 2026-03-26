package com.ocic.onerp.tr.settlement.slip.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "유동성대체전표 검색 요청")
public class LqdtyTrnsferSlipCreatSrchRequest {

    @Schema(description = "사업장 ID", example = "HO")
    private String asOfficeId;

    @Schema(description = "시작 일자", example = "20231001")
    private String asDateFr;

    @Schema(description = "종료 일자", example = "20231031")
    private String asDateTo;

    @Schema(description = "GL Date", example = "20231031")
    private String asDate;

    @NotBlank(message = "대출 종류는 필수입니다.")
    @Schema(description = "대출 종류 (A: 차입금, B: 회사채)", example = "A")
    private String asLoanType;

    @NotBlank(message = "통화 타입은 필수입니다.")
    @Schema(description = "통화 타입 (K: 원화, U: 외화)", example = "K")
    private String asType;

    @NotBlank(message = "전표 생성/취소 타겟은 필수입니다.")
    @Schema(description = "전표 생성 여부 (Y: 전표생성 목록, N: 전표취소 목록)", example = "Y")
    private String asTgt;

    @Schema(description = "사원 ID", example = "admin")
    private String asEmpId;
}

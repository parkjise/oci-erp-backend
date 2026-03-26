/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistCopyCurRequest.java
 * 설명        : 비용예산 등록 연도복사 실행 요청 DTO
 * 변경이력    :
 * - 2026.02.19 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.allocation.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "비용예산 등록 연도복사 실행 요청")
public class ExpenseBudgetRegistCopyCurRequest {

    @NotBlank(message = "복사 From 년도를 입력하세요.")
    @Schema(description = "복사 From 년도", example = "2026")
    private String asCopyFr;

    @NotBlank(message = "복사 To 년도를 입력하세요.")
    @Schema(description = "복사 To 년도", example = "2027")
    private String asCopyTo;

    @NotBlank(message = "통제코드를 입력하세요.")
    @Schema(description = "통제코드", example = "BG001")
    private String asBgCode;

    @Schema(description = "부서코드")
    private String asDeptCode;

    @Schema(description = "계정코드")
    private String asAcctCode;

    @NotBlank(message = "예산통제ID를 입력하세요.")
    @Schema(description = "예산통제ID")
    private String asBgCodeId;

    @Schema(description = "사유(ATTRIBUTE10)")
    private String asAttribute10;

    // ===== 공통 감사 필드 (Service에서 설정) =====
    @Schema(description = "최종수정자", hidden = true)
    private String lastUpdatedBy;

    @Schema(description = "프로그램 ID", hidden = true)
    private String programId;

    @Schema(description = "단말기 ID", hidden = true)
    private String terminalId;
}


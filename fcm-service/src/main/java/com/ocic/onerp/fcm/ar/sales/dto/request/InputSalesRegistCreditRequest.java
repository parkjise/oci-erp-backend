/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistCreditRequest.java (fcm-service)
 * 설명        : 입력매출 Credit 처리 요청 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 입력매출 Credit 처리 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "입력매출 Credit 처리 요청")
public class InputSalesRegistCreditRequest {

    @Schema(description = "원본 매출 마스터 ID", example = "123", required = true)
    @NotNull(message = "원본 매출 마스터 ID는 필수입니다")
    private Long slsMstId;

    @Schema(description = "Credit 회계일자 (YYYYMMDD)", example = "20260114", required = true)
    @NotBlank(message = "회계일자는 필수입니다")
    @Pattern(regexp = "^\\d{8}$", message = "회계일자는 YYYYMMDD 형식이어야 합니다")
    private String glDate;

    @Schema(description = "Credit 공급가 비율 (%)", example = "100.00")
    @NotNull(message = "공급가 비율은 필수입니다")
    private BigDecimal creditLinePer;

    @Schema(description = "Credit 공급가 금액 (마이너스)", example = "-10000.00")
    @NotNull(message = "공급가 금액은 필수입니다")
    private BigDecimal creditLine;

    @Schema(description = "Credit 부가세 비율 (%)", example = "100.00")
    @NotNull(message = "부가세 비율은 필수입니다")
    private BigDecimal creditTaxPer;

    @Schema(description = "Credit 부가세 금액 (마이너스)", example = "-1000.00")
    @NotNull(message = "부가세 금액은 필수입니다")
    private BigDecimal creditTax;

    @Schema(description = "매출 타입 (Manual/OM)", example = "Manual")
    @NotBlank(message = "매출 타입은 필수입니다")
    private String salesType;

    @Schema(description = "매출 구분 코드 (1:일반, 3:상품권정산)", example = "1")
    @NotBlank(message = "매출 구분 코드는 필수입니다")
    @Pattern(regexp = "^[1-4]$", message = "유효하지 않은 매출 구분 코드입니다")
    private String salesRemCode;

    @Schema(description = "매출이관취소 여부 (Y:즉시확정, N:결재후확정)", example = "N")
    @NotBlank(message = "매출이관취소 여부는 필수입니다")
    @Pattern(regexp = "^[YN]$", message = "Y 또는 N만 입력 가능합니다")
    private String aryn;

    @Schema(description = "Credit 결재 승인번호", example = "12345")
    private Long docId;

    @Schema(description = "원본 매출 결재 승인번호", example = "12344")
    private Long oldDocId;

    @Schema(description = "회사 코드", example = "OCI")
    @NotBlank(message = "회사 코드는 필수입니다")
    private String officeId;

    @Schema(description = "사업장 코드", example = "MHD")
    @NotBlank(message = "사업장 코드는 필수입니다")
    private String orgId;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsReceiptHeaderSearchRequest.java
 * 설명        : 구매입고등록 헤더 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매입고등록 헤더 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매입고등록 헤더 조회 요청")
public class PurchsReceiptHeaderSearchRequest {
    @NotBlank
    @Size(max = 3)
    @Schema(description = "회사ID")
    private String officeId;
    @Size(max = 3)
    @Schema(description = "사업장ID")
    private String orgId;
    @Size(max = 8)
    @Schema(description = "입고일자 시작 (YYYYMMDD)")
    private String inputDateFrom;
    @Size(max = 8)
    @Schema(description = "입고일자 종료 (YYYYMMDD)")
    private String inputDateTo;
    @Size(max = 20)
    @Schema(description = "입고번호")
    private String inputNo;
    @Size(max = 30)
    @Schema(description = "거래처코드")
    private String custno;
    @Size(max = 30)
    @Schema(description = "작성자")
    private String createdBy;
}

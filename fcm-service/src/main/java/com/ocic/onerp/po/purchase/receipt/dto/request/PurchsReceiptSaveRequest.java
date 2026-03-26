/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsReceiptSaveRequest.java
 * 설명        : 구매입고등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.request;

import java.util.List;

import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptDetailResponse;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptHeaderResponse;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매입고등록 저장 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매입고등록 저장 요청")
public class PurchsReceiptSaveRequest {
    @Valid
    @Schema(description = "헤더 목록")
    private List<PurchsReceiptHeaderResponse> headers;
    @Valid
    @Schema(description = "상세 목록")
    private List<PurchsReceiptDetailResponse> details;
}

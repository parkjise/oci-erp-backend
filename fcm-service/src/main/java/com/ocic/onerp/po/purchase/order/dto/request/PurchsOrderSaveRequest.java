/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderSaveRequest.java
 * 설명        : 구매결의등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.request;

import java.util.List;

import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderDetailResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderHeaderResponse;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매결의등록 저장 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매결의등록 저장 요청")
public class PurchsOrderSaveRequest {
    @Valid
    @Schema(description = "헤더 목록")
    private List<PurchsOrderHeaderResponse> headers;
    @Valid
    @Schema(description = "상세 목록")
    private List<PurchsOrderDetailResponse> details;
}

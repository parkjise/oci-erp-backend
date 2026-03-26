/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestSaveRequest.java
 * 설명        : 구매요청등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.dto.request;

import java.util.List;

import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestDetailResponse;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestHeaderResponse;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매요청등록 저장 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매요청등록 저장 요청")
public class PurchsRequestSaveRequest {
    @Valid
    @Schema(description = "헤더 목록")
    private List<PurchsRequestHeaderResponse> headers;
    @Valid
    @Schema(description = "상세 목록")
    private List<PurchsRequestDetailResponse> details;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestDetailSearchRequest.java
 * 설명        : 구매요청등록 상세 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매요청등록 상세 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매요청등록 상세 조회 요청")
public class PurchsRequestDetailSearchRequest {
    @NotBlank
    @Schema(description = "구매요청 헤더 ID")
    private String purreqHId;
}

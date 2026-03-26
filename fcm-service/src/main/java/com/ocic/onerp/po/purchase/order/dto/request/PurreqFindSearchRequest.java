/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurreqFindSearchRequest.java
 * 설명        : 구매요청 검색 팝업 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.11 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매요청 검색 팝업 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매요청 검색 팝업 조회 요청")
public class PurreqFindSearchRequest {
    @NotBlank
    @Size(max = 3)
    @Schema(description = "회사ID")
    private String asOfficeId;

    @Size(max = 3)
    @Schema(description = "사업장ID")
    private String asOrgId;

    @Size(max = 8)
    @Schema(description = "요청일자 시작 (YYYYMMDD)")
    private String asFromDate;

    @Size(max = 8)
    @Schema(description = "요청일자 종료 (YYYYMMDD)")
    private String asToDate;

    @Size(max = 20)
    @Schema(description = "요청번호")
    private String asReqNo;
}

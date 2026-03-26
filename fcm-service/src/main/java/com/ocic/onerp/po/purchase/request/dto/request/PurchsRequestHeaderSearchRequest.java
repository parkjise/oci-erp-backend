/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestHeaderSearchRequest.java
 * 설명        : 구매요청등록 헤더 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매요청등록 헤더 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매요청등록 헤더 조회 요청")
public class PurchsRequestHeaderSearchRequest {
    @NotBlank
    @Size(max = 3)
    @Schema(description = "회사ID")
    private String officeId;
    @Size(max = 3)
    @Schema(description = "사업장ID")
    private String orgId;
    @Size(max = 8)
    @Schema(description = "요청일자 시작 (YYYYMMDD)")
    private String reqDateFrom;
    @Size(max = 8)
    @Schema(description = "요청일자 종료 (YYYYMMDD)")
    private String reqDateTo;
    @Size(max = 15)
    @Schema(description = "요청번호")
    private String reqNo;
    @Size(max = 20)
    @Schema(description = "요청부서")
    private String deptCode;
    @Size(max = 30)
    @Schema(description = "작성자")
    private String createdBy;
}

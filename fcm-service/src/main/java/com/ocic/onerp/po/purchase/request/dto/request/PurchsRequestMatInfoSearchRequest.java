/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestMatInfoSearchRequest.java
 * 설명        : 구매요청등록 품목정보 조회 요청 DTO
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
 * 구매요청등록 품목정보 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매요청등록 품목정보 조회 요청")
public class PurchsRequestMatInfoSearchRequest {
    @NotBlank
    @Size(max = 3)
    @Schema(description = "회사 ID")
    private String officeId;
    @NotBlank
    @Size(max = 3)
    @Schema(description = "사업장 ID")
    private String orgId;
    @NotBlank
    @Size(max = 30)
    @Schema(description = "품목코드")
    private String matcode;
}

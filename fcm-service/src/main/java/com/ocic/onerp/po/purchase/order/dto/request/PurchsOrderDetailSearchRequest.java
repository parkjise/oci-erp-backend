/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderDetailSearchRequest.java
 * 설명        : 구매결의등록 상세 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매결의등록 상세 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매결의등록 상세 조회 요청")
public class PurchsOrderDetailSearchRequest {
    @NotBlank
    @Size(max = 3)
    @Schema(description = "회사ID")
    private String officeId;
    @NotBlank
    @Schema(description = "구매결의 헤더ID")
    private String purkpoHId;
}

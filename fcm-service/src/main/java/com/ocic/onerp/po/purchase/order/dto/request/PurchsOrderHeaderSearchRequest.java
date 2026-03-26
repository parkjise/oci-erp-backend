/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderHeaderSearchRequest.java
 * 설명        : 구매결의등록 헤더 조회 요청 DTO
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
 * 구매결의등록 헤더 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매결의등록 헤더 조회 요청")
public class PurchsOrderHeaderSearchRequest {
    @NotBlank
    @Size(max = 3)
    @Schema(description = "회사ID")
    private String officeId;
    @Size(max = 3)
    @Schema(description = "사업장ID")
    private String orgId;
    @Size(max = 8)
    @Schema(description = "결의일자 시작 (YYYYMMDD)")
    private String kpoDateFrom;
    @Size(max = 8)
    @Schema(description = "결의일자 종료 (YYYYMMDD)")
    private String kpoDateTo;
    @Size(max = 15)
    @Schema(description = "PO번호")
    private String kpoNo;
    @Schema(description = "Release No.")
    private String releaseNo;
    @Size(max = 500)
    @Schema(description = "구매결의명")
    private String kpoName;
    @Size(max = 30)
    @Schema(description = "거래처코드")
    private String custno;
    @Size(max = 20)
    @Schema(description = "결의부서코드")
    private String deptCode;
}

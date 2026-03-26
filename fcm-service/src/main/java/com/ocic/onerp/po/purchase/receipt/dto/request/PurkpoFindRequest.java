/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurkpoFindRequest.java
 * 설명        : 구매결의 검색 팝업 요청 DTO
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 구매결의 검색 팝업 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "구매결의 검색 팝업 요청")
public class PurkpoFindRequest {

    @NotBlank
    @Size(max = 3)
    @Schema(description = "회사 ID")
    private String asOfficeId;

    @NotBlank
    @Size(max = 3)
    @Schema(description = "입고사업장 ID")
    private String asOrgId;

    @Size(max = 30)
    @Schema(description = "거래처코드")
    private String asCustno;

    @Size(max = 100)
    @Schema(description = "거래처명")
    private String asCustname;

    @Size(max = 20)
    @Schema(description = "PO번호")
    private String asKpoNo;

    @Size(max = 8)
    @Schema(description = "기준일자 시작 (YYYYMMDD)")
    private String asFromDate;

    @Size(max = 8)
    @Schema(description = "기준일자 종료 (YYYYMMDD)")
    private String asToDate;

    @Size(max = 1)
    @Schema(description = "매칭옵션 (R: 일반, P: 선적연동)")
    private String asMatchOption;

    @Size(max = 1)
    @Schema(description = "검색 구분 (P: 구매결의/내자, S: 선적/외자)")
    private String asSearchType;
}

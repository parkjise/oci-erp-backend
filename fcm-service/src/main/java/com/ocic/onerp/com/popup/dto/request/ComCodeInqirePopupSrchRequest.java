/*
 * 프로젝트 명 : ONERP
 * 파일 명 : ComCodeInqirePopupSrchRequest.java (fcm-service)
 * 설명 : 공통코드 조회 팝업 검색 조건 DTO
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "공통코드 조회 팝업 검색 조건")
public class ComCodeInqirePopupSrchRequest {

    @Schema(description = "회사코드", example = "1000")
    private String asOfficeId;

    @Schema(description = "코드유형", example = "ACCT_TYPE")
    private String asCodeTy;

    @Schema(description = "검색어", example = "급여")
    private String asSrchKwrd;

    @Schema(description = "세그먼트2", example = "Y")
    private String asSgmt2;
}

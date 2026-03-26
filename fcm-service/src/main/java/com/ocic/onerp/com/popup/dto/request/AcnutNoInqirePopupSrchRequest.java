/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcnutNoInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 계좌번호 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "계좌번호 조회 팝업 검색 요청 DTO")
public class AcnutNoInqirePopupSrchRequest {

    @Schema(description = "회사코드", example = "1000")
    private String asOfficeId;

    @Schema(description = "은행코드/계좌번호 검색어", example = "")
    private String asBankCode;

    @Schema(description = "통화", example = "KRW")
    private String asCurrency;

    @Schema(description = "계정코드", example = "")
    private String asAccCode;

    @Schema(description = "계좌번호", example = "")
    private String asAcctNbr;

    @Schema(description = "지급수단", example = "")
    private String asMthd;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankCodeInqirePopupListResponse.java (fcm-service)
 * 설명        : BankCode 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "BankCode 조회 팝업 목록 응답 DTO")
public class BankCodeInqirePopupListResponse {

    @Schema(description = "대표사무소", example = "OSE")
    private String officeId;

    @Schema(description = "BankCode", example = "001")
    private String bankCode;

    @Schema(description = "은행명", example = "한국은행")
    private String bankNm;

    @Schema(description = "지점명", example = "본점")
    private String bankBhfNm;

    @Schema(description = "대표계좌", example = "123-456-789")
    private String reprsntAcnut;
}

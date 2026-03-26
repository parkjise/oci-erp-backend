/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankCodeInqirePopupSrchRequest.java (fcm-service)
 * 설명        : BankCode 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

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
@Schema(description = "BankCode 조회 팝업 검색 요청 DTO")
public class BankCodeInqirePopupSrchRequest {

    @Schema(description = "대표사무소", example = "OSE")
    private String asOfficeId;

    @Schema(description = "BankCode", example = "")
    private String asBankCode;
}

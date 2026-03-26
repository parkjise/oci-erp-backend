/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CredtcardInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 신용카드 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "신용카드 조회 팝업 검색 요청 DTO")
public class CredtcardInqirePopupSrchRequest {

    @Schema(description = "대표사무소", example = "OSE")
    private String asOfficeId;

    @Schema(description = "카드회사", example = "")
    private String asCardCorp;

    @Schema(description = "카드번호", example = "")
    private String asCardNbr;

    @Schema(description = "발급자", example = "")
    private String asDepositer;
}

/*
 * 프로젝트 명 : ONERP
 * 파일 명 : EtcCodeInqirePopupSrchRequest.java (fcm-service)
 * 설명 : 기타코드 조회 팝업 검색 조건 DTO
 * 변경이력 :
 * - 2025.12.23 : 최초 작성
 */
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "기타코드 조회 팝업 검색 조건")
public class EtcCodeInqirePopupSrchRequest {

    @Schema(description = "대표사무소", example = "OSE")
    private String asOfficeId;

    @Schema(description = "모듈", example = "GL")
    private String asModule;

    @Schema(description = "타입", example = "WAGITM")
    private String asType;

    @Schema(description = "유저타입", example = "USER")
    private String asUserType;

    @Schema(description = "검색어 (기타코드)", example = "평일")
    private String asSrchKwrd;
}


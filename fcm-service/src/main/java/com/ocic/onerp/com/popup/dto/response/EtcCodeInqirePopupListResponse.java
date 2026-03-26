/*
 * 프로젝트 명 : ONERP
 * 파일 명 : EtcCodeInqirePopupListResponse.java (fcm-service)
 * 설명 : 기타코드 조회 팝업 목록 응답 DTO
 * 변경이력 :
 * - 2025.12.23 : 최초 작성
 */
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "기타코드 조회 팝업 목록 응답")
public class EtcCodeInqirePopupListResponse {

    @Schema(description = "기타코드")
    private String type;

    @Schema(description = "코드")
    private String code;

    @Schema(description = "기타코드명")
    private String name1;

    @Schema(description = "설명")
    private String nameDesc;

    @Schema(description = "세그먼트5")
    private String segment5;
}


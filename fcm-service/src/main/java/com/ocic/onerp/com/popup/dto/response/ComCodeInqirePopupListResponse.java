/*
 * 프로젝트 명 : ONERP
 * 파일 명 : ComCodeInqirePopupListResponse.java (fcm-service)
 * 설명 : 공통코드 조회 팝업 목록 응답 DTO
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "공통코드 조회 팝업 목록 응답")
public class ComCodeInqirePopupListResponse {

    @Schema(description = "회사코드")
    private String officeId;

    @Schema(description = "코드유형")
    private String codeTy;

    @Schema(description = "코드")
    private String code;

    @Schema(description = "코드명")
    private String codeNme;

    @Schema(description = "코드설명")
    private String codeDesc;

    @Schema(description = "세그먼트5")
    private String sgmt5;

    @Schema(description = "정렬순서")
    private String sortCol;

    @Schema(description = "세그먼트7")
    private String sgmt7;

    @Schema(description = "세그먼트1")
    private String sgmt1;
}

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistManageItemNmRequest.java (fcm-service)
 * 설명        : 관리항목명 조회 요청 DTO
 * 변경이력    :
 * - 2025.12.29 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.request;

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
@Schema(description = "관리항목명 조회 요청 DTO")
public class SlipRegistManageItemNmRequest {

    @Schema(description = "대표사무소", example = "OSE")
    private String asRpsnOffice;

    @Schema(description = "관리항목1 타입", example = "03")
    private String accMgmtNbr1Type;

    @Schema(description = "관리항목2 타입", example = "06")
    private String accMgmtNbr2Type;
}

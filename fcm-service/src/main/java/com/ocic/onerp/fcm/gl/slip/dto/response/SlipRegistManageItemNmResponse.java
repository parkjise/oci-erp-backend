/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistManageItemNmResponse.java (fcm-service)
 * 설명        : 관리항목명 조회 응답 DTO
 * 변경이력    :
 * - 2025.12.29 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.response;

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
@Schema(description = "관리항목명 조회 응답 DTO")
public class SlipRegistManageItemNmResponse {

    @Schema(description = "관리항목1 명", example = "거래처")
    private String accMgmtName1;

    @Schema(description = "관리항목2 명", example = "계좌번호")
    private String accMgmtName2;
}

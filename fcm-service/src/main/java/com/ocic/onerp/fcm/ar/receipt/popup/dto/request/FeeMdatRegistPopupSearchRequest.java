/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupSearchRequest.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "수수료/조정 등록 팝업 검색 요청 DTO")
public class FeeMdatRegistPopupSearchRequest {

    @Schema(description = "수금 ID")
    private Long receiptId;

    @Schema(description = "사업장 ID")
    private String officeId;
}

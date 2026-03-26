/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupSaveRequest.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.dto.request;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "수수료/조정 등록 팝업 저장 요청")
public class FeeMdatRegistPopupSaveRequest {

    @Schema(description = "저장할 수수료/조정 목록")
    @Valid
    private List<FeeMdatRegistPopupItemRequest> items;
}

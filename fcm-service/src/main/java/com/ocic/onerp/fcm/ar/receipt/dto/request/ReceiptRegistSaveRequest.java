/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistSaveRequest.java (fcm-service)
 * 설명        : 수금 등록 저장 요청 DTO (헤더 + 상세)
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.request;

import java.util.List;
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
@Schema(description = "수금 등록 저장 요청 DTO")
public class ReceiptRegistSaveRequest {

    @Schema(description = "수금 헤더 정보")
    private ReceiptRegistHeaderRequest header;

    @Schema(description = "수금 상세 목록")
    private List<ReceiptRegistDetailRequest> detailList;
}

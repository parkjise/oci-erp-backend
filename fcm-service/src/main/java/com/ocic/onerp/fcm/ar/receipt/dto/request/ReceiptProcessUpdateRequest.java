/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptProcessUpdateRequest.java (fcm-service)
 * 설명        : 수금처리 수정 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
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
@Schema(description = "수금처리 수정 요청 DTO")
public class ReceiptProcessUpdateRequest {

    @Schema(description = "수금처리 수정 데이터 목록")
    private List<ReceiptProcessUpdateItem> data;

    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "수금처리 수정 항목")
    public static class ReceiptProcessUpdateItem {
        @Schema(description = "통화")
        private String acctTonghwa;
        @Schema(description = "예외구분")
        private String exgu;
        @Schema(description = "내용")
        private String naeyong;
        @Schema(description = "은행계좌")
        private String bankAcct;
        @Schema(description = "입금일자")
        private String transDate;
        @Schema(description = "거래시간")
        private String trscTm;
        @Schema(description = "거래일자순번")
        private String trDateSeq;
        @Schema(description = "입금금액")
        private String inAmt;
    }
}
